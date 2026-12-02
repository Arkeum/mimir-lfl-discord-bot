package fr.dpeynot.mimir.dispatchers;

import fr.dpeynot.mimir.annotations.SlashCommand;
import fr.dpeynot.mimir.interfaces.ISlashCommand;
import fr.dpeynot.mimir.interfaces.ITextCommand;
import jakarta.annotation.PostConstruct;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import net.dv8tion.jda.api.events.interaction.command.SlashCommandInteractionEvent;
import net.dv8tion.jda.api.hooks.ListenerAdapter;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

@Component
@RequiredArgsConstructor
public class SlashCommandDispatcher extends ListenerAdapter {
    private final ApplicationContext context;

    @Getter
    private Map<String, ISlashCommand> commandRegistry = new HashMap<>();

    @PostConstruct
    public void initCommandRegistry() {
        for (Map.Entry<String,Object> entry : context.getBeansWithAnnotation(SlashCommand.class).entrySet()) {
            if (!(entry.getValue() instanceof ISlashCommand)) continue;
            SlashCommand cmd = ((ISlashCommand) entry.getValue()).getClass().getAnnotation(SlashCommand.class);

            if (cmd.command().isEmpty()) continue;
            commandRegistry.put(cmd.command(), (ISlashCommand) entry.getValue());

        }
    }

    @Override
    public void onSlashCommandInteraction(SlashCommandInteractionEvent event) {
        commandRegistry.computeIfPresent(event.getName(),
                        (name, command) -> {return command;})
                .execute(event);
    }


}
