package fr.dpeynot.mimir.interfaces;

import net.dv8tion.jda.api.events.interaction.command.SlashCommandInteractionEvent;
import net.dv8tion.jda.api.events.message.MessageReceivedEvent;

public interface ISlashCommand {
    void execute(SlashCommandInteractionEvent event);

}
