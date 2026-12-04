package fr.dpeynot.mimir.listeners;

import fr.dpeynot.mimir.definitions.listeners.Listener;
import fr.dpeynot.mimir.definitions.slashCommand.SlashCommand;
import fr.dpeynot.mimir.definitions.slashCommand.SlashCommandDefinition;
import fr.dpeynot.mimir.modules.commandRegistries.RegistryInterface;
import jakarta.annotation.PostConstruct;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import net.dv8tion.jda.api.events.interaction.command.SlashCommandInteractionEvent;
import net.dv8tion.jda.api.hooks.ListenerAdapter;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Component;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Consumer;

@Component
@RequiredArgsConstructor
@Listener
public class SlashCommandListener extends ListenerAdapter {
    private final ApplicationContext context;

    private final Map<String, SlashCommandDefinition> commandRegistry = new HashMap<>();

    @PostConstruct
    public void initCommandRegistry() {
        context.getBeansOfType(RegistryInterface.class).forEach( (name, registry) -> {
                Arrays.stream(registry.getClass().getMethods())
                        .filter(method -> method.isAnnotationPresent(SlashCommand.class))
                        .forEach(method -> {
                            if (method.getReturnType() != void.class) return;
                            if (method.getParameterCount() != 1) return;
                            if (!method.getParameterTypes()[0].equals(SlashCommandInteractionEvent.class)) return;

                            SlashCommand methodMetaData = method.getAnnotation(SlashCommand.class);
                            if (methodMetaData.command().isEmpty()) return;

                            SlashCommandDefinition definition = new SlashCommandDefinition(
                                    methodMetaData,
                                    methodToConsumer(registry, method)
                            );


                            commandRegistry.put(methodMetaData.command(), definition);
                        });
            }
        );
    }

    public Consumer<SlashCommandInteractionEvent> methodToConsumer(Object bean, Method method) {
        method.setAccessible(true);

        return event -> {
            try {
                method.invoke(bean, event);
            } catch (ReflectiveOperationException exception) {
                throw new RuntimeException("Failed to invoke command method: " + method.getName(), exception);
            }
        };
    }

    @Override
    public void onSlashCommandInteraction(@NonNull SlashCommandInteractionEvent event) {
        Consumer<SlashCommandInteractionEvent> command = commandRegistry.get(event.getName()).consumer();
        if (command != null) command.accept(event);
    }

    public Map<String, SlashCommandDefinition> getCommandMetaDataRegistry() {
        return Collections.unmodifiableMap(commandRegistry);
    }


}
