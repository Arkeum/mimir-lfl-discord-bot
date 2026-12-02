package fr.dpeynot.mimir.modules.ordnance.commands;

import fr.dpeynot.mimir.annotations.SlashCommand;
import fr.dpeynot.mimir.annotations.TextCommand;
import fr.dpeynot.mimir.annotations.Option;
import fr.dpeynot.mimir.interfaces.ISlashCommand;
import fr.dpeynot.mimir.interfaces.ITextCommand;
import lombok.AllArgsConstructor;
import net.dv8tion.jda.api.entities.channel.middleman.MessageChannel;
import net.dv8tion.jda.api.events.interaction.command.SlashCommandInteractionEvent;
import net.dv8tion.jda.api.events.message.MessageReceivedEvent;
import net.dv8tion.jda.api.interactions.commands.OptionType;
import org.springframework.stereotype.Component;

@AllArgsConstructor
@Component
@TextCommand(
        command = "list-players",
        description = "List players connected to a specific voice channel"
)
@SlashCommand(
        command = "list-players",
        description = "List players connected to a specific voice channel"
)
@Option(
        type = OptionType.CHANNEL,
        name = "channel",
        description = "The voice channel to list players from",
        required = true
)
public class ListPlayersCommand implements ITextCommand, ISlashCommand {

    public void execute(MessageReceivedEvent event) {
        String response = String.format("[%s - Text] Request from: %s; Request parameter: %s",
                event.getChannel(),
                event.getAuthor(),
                event.getMessage()
        );

        MessageChannel channel = event.getChannel();
        channel.sendMessage(response).queue();
    }

    public void execute(SlashCommandInteractionEvent event) {
        String response = String.format("[%s - Slash] Request from: %s; Request parameter: %s",
                event.getChannel(),
                event.getMember(),
                event.getOption("channel")
        );
        event.getInteraction().reply(response).queue();
    }

}
