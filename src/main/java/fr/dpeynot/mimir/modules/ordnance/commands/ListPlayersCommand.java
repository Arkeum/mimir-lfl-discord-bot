package fr.dpeynot.mimir.modules.ordnance.commands;

import fr.dpeynot.mimir.annotations.Command;
import fr.dpeynot.mimir.annotations.Option;
import fr.dpeynot.mimir.interfaces.ICommand;
import lombok.AllArgsConstructor;
import net.dv8tion.jda.api.JDA;
import net.dv8tion.jda.api.entities.Activity;
import net.dv8tion.jda.api.entities.Message;
import net.dv8tion.jda.api.entities.channel.Channel;
import net.dv8tion.jda.api.entities.channel.middleman.MessageChannel;
import net.dv8tion.jda.api.events.message.MessageReceivedEvent;
import net.dv8tion.jda.api.hooks.ListenerAdapter;
import net.dv8tion.jda.api.interactions.commands.OptionType;
import org.springframework.stereotype.Component;

@AllArgsConstructor
@Component
@Command(
        command = "list-players",
        description = "List players connected to a specific voice channel"
)
@Option(
        type = OptionType.CHANNEL,
        name = "channel",
        description = "The voice channel to list players from",
        required = true
)
public class ListPlayersCommand implements ICommand {

    public void execute(MessageReceivedEvent event) {
        MessageChannel channel = event.getChannel();
        channel.sendMessage("Hello").queue();
    }

}
