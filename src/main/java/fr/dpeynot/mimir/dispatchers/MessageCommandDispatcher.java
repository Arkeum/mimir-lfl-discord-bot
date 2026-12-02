package fr.dpeynot.mimir.dispatchers;

import fr.dpeynot.mimir.annotations.TextCommand;
import fr.dpeynot.mimir.interfaces.ITextCommand;
import jakarta.annotation.PostConstruct;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import net.dv8tion.jda.api.events.message.MessageReceivedEvent;
import net.dv8tion.jda.api.hooks.ListenerAdapter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Component;

import java.util.*;

@Component
@RequiredArgsConstructor
public class MessageCommandDispatcher extends ListenerAdapter {
    private final ApplicationContext context;

    @Value("${discord.command.prefix}")
    private String prefix;

    @Getter
    private Map<String, ITextCommand> commandRegistry = new HashMap<>();

    @PostConstruct
    public void initCommandRegistry() {
        for (Map.Entry<String,Object> entry : context.getBeansWithAnnotation(TextCommand.class).entrySet()) {
            if (!(entry.getValue() instanceof ITextCommand)) continue;
            TextCommand cmd = ((ITextCommand) entry.getValue()).getClass().getAnnotation(TextCommand.class);

            if (cmd.command().isEmpty()) continue;
            commandRegistry.put(cmd.command(), (ITextCommand) entry.getValue());

        }
    }

    @Override
    public void onMessageReceived(MessageReceivedEvent event) {
        if (event.getAuthor().isBot()) return;

        String message = event.getMessage().getContentRaw();
        findCommand(message).ifPresent(iCommand -> iCommand.execute(event));

    }

    private Optional<ITextCommand> findCommand(String message) {
        if (!message.startsWith(prefix)) return Optional.empty();
        String command = message.substring(prefix.length());

        if (commandRegistry.containsKey(command)) return Optional.of(commandRegistry.get(command));
        return Optional.empty();
    }


}
