package fr.dpeynot.mimir.definitions.slashCommand;

import net.dv8tion.jda.api.events.interaction.command.SlashCommandInteractionEvent;

import java.util.function.Consumer;

public record SlashCommandDefinition(
        SlashCommand slashCommand,
        Consumer<SlashCommandInteractionEvent> consumer
) {
}
