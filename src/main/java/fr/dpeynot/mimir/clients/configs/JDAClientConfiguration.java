package fr.dpeynot.mimir.clients.configs;

import fr.dpeynot.mimir.definitions.slashCommand.SlashCommand;
import fr.dpeynot.mimir.definitions.slashCommand.Option;
import fr.dpeynot.mimir.definitions.slashCommand.SlashCommandDefinition;
import fr.dpeynot.mimir.listeners.SlashCommandListener;
import lombok.RequiredArgsConstructor;
import net.dv8tion.jda.api.JDA;
import net.dv8tion.jda.api.JDABuilder;
import net.dv8tion.jda.api.entities.Activity;
import net.dv8tion.jda.api.events.interaction.command.SlashCommandInteractionEvent;
import net.dv8tion.jda.api.interactions.commands.build.Commands;
import net.dv8tion.jda.api.interactions.commands.build.SlashCommandData;
import net.dv8tion.jda.api.requests.GatewayIntent;
import net.dv8tion.jda.api.requests.restaction.CommandListUpdateAction;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.function.Consumer;

@Configuration
@RequiredArgsConstructor
public class JDAClientConfiguration {

    @Value("${discord.bot.token}")
    private String token;

    @Value("${discord.guild.id}")
    private String guildId;

    @Value("${discord.status}")
    private String status;

    private final SlashCommandListener slashCommandDispatcher;

    @Bean
    public JDA jdaClient() throws InterruptedException{

        JDA discordApplication = JDABuilder.createDefault(token)
                .enableIntents(
                        GatewayIntent.MESSAGE_CONTENT,
                        GatewayIntent.GUILD_VOICE_STATES
                )
                .setActivity(Activity.playing(status))
                .addEventListeners(slashCommandDispatcher)
                .build();
        discordApplication.awaitReady();

        registerSlashCommands(discordApplication);

        return discordApplication;

    }

    public void registerSlashCommands(JDA jdaClient) {
        CommandListUpdateAction commands = jdaClient.getGuildById(guildId).updateCommands();

        for (SlashCommandDefinition commandDefinition : slashCommandDispatcher.getCommandMetaDataRegistry().values()) {
            SlashCommand commandMetaData = commandDefinition.slashCommand();
            SlashCommandData slashCommandData = Commands.slash(commandMetaData.command(), commandMetaData.description());

            for (Option optionMetaData : commandMetaData.options()) {
                slashCommandData.addOption(optionMetaData.type(), optionMetaData.name(), optionMetaData.description(), optionMetaData.required());
            }

            commands.addCommands(slashCommandData);
        }
        commands.queue();
    }
}
