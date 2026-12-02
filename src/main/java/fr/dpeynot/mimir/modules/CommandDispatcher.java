package fr.dpeynot.mimir.modules;

import fr.dpeynot.mimir.annotations.Command;
import fr.dpeynot.mimir.interfaces.ICommand;
import jakarta.annotation.PostConstruct;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import net.dv8tion.jda.api.events.message.MessageReceivedEvent;
import net.dv8tion.jda.api.hooks.ListenerAdapter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Component;

import java.util.*;

@Component
@RequiredArgsConstructor
public class CommandDispatcher extends ListenerAdapter {
    @Value("${discord.command.prefix}")
    private String prefix;

    private final ApplicationContext context;

    @Getter
    private Map<String, ICommand> commandRegistry = new HashMap<>();

    @PostConstruct
    public void initCommandRegistry() {
        for (Map.Entry<String,Object> entry : context.getBeansWithAnnotation(Command.class).entrySet()) {

            if (entry.getValue() instanceof ICommand){
                Command cmd = ((ICommand) entry.getValue()).getClass().getAnnotation(Command.class);

                if (!cmd.command().isEmpty()) {
                    commandRegistry.put(cmd.command(), (ICommand) entry.getValue());
                };
            }

        }
    }

    @Override
    public void onMessageReceived(MessageReceivedEvent event) {
        if (event.getAuthor().isBot()) return;

        String message = event.getMessage().getContentRaw();
        isCommand(message).ifPresent(iCommand -> iCommand.execute(event));

    }

    private Optional<ICommand> isCommand(String message) {
        if (!message.startsWith(prefix)) return Optional.empty();
        String command = message.substring(prefix.length());

        if (commandRegistry.containsKey(command)) return Optional.of(commandRegistry.get(command));
        return Optional.empty();
    }


}
