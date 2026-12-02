package fr.dpeynot.mimir.modules.commandRegistries;

import fr.dpeynot.mimir.definitions.slashCommand.Option;
import fr.dpeynot.mimir.definitions.slashCommand.SlashCommand;
import fr.dpeynot.mimir.exceptions.IncorrectOptionTypeException;
import fr.dpeynot.mimir.exceptions.NullCommandOptionException;
import lombok.AllArgsConstructor;
import lombok.NonNull;
import net.dv8tion.jda.api.entities.Member;
import net.dv8tion.jda.api.entities.channel.middleman.AudioChannel;
import net.dv8tion.jda.api.events.interaction.command.SlashCommandInteractionEvent;
import net.dv8tion.jda.api.interactions.InteractionHook;
import net.dv8tion.jda.api.interactions.commands.OptionMapping;
import net.dv8tion.jda.api.interactions.commands.OptionType;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.stream.Collectors;

@AllArgsConstructor
@Component
public class PlayerCommandsRegistry implements RegistryInterface {

    @SlashCommand(
            command = "list-players",
            description = "List all players from a voice channel",
            options = {
                    @Option(
                            name = "channel",
                            description = "The voice channel to list players from",
                            type = OptionType.CHANNEL
                    )
            }
    )
    public void ListPlayersConnectedToVoiceChannel(@NonNull SlashCommandInteractionEvent event) {
        OptionMapping channelOption = event.getOption("channel");
        if (channelOption == null)
            throw new NullCommandOptionException("Channel option is null");

        if (!channelOption.getAsChannel().getType().isAudio())
            throw new IncorrectOptionTypeException("The channel option must be a voice channel");

        event.deferReply().queue();
        InteractionHook hook = event.getHook();

        AudioChannel channel = channelOption.getAsChannel().asAudioChannel();

        LocalDate date = LocalDate.now();

        String formattedPlayers = channel.getMembers().stream()
                .map(Member::getEffectiveName)
                .collect(Collectors.joining("\n"));
        String response = String.format("**Intendance du %1$td/%1$tm/%1$tY:**\n\n%2$s", date,formattedPlayers);


        hook.sendMessage(response).queue();
    }

}
