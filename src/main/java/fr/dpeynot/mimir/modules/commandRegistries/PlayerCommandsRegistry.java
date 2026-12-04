package fr.dpeynot.mimir.modules.commandRegistries;

import fr.dpeynot.mimir.definitions.slashCommand.Option;
import fr.dpeynot.mimir.definitions.slashCommand.SlashCommand;
import fr.dpeynot.mimir.exceptions.IncorrectOptionTypeException;
import fr.dpeynot.mimir.exceptions.MissingOptionException;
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
import java.util.List;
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
                            type = OptionType.CHANNEL,
                            required = true
                    )
            }
    )
    public void listPlayersConnectedToVoiceChannel(@NonNull SlashCommandInteractionEvent event) {
        OptionMapping channelOption = event.getOption("channel");
        if (channelOption == null)
            event.reply("Channel option is needed").setEphemeral(true).queue();

        if (!channelOption.getAsChannel().getType().isAudio())
            event.reply("The channel should be a voice channel").setEphemeral(true).queue();

        event.deferReply().queue( hook -> {
            AudioChannel channel = channelOption.getAsChannel().asAudioChannel();
            LocalDate date = LocalDate.now();
            List<Member> members = channel.getMembers();

            if (members.isEmpty()) {
                String response = String.format("**Aucun joueur connecté au salon %s**", channel.getAsMention());
                hook.sendMessage(response).queue();
                return;
            }

            String formattedPlayers = members.stream()
                    .map(Member::getEffectiveName)
                    .collect(Collectors.joining("\n"));
            String response = String.format("**Intendance du %1$td/%1$tm/%1$tY:**\n\n%2$s", date,formattedPlayers);
            hook.sendMessage(response).queue();
        });
    }

}
