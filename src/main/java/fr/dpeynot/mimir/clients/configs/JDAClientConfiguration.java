package fr.dpeynot.mimir.clients.configs;

import fr.dpeynot.mimir.annotations.SlashCommand;
import fr.dpeynot.mimir.annotations.Option;
import fr.dpeynot.mimir.dispatchers.SlashCommandDispatcher;
import fr.dpeynot.mimir.interfaces.ISlashCommand;
import fr.dpeynot.mimir.interfaces.ITextCommand;
import fr.dpeynot.mimir.dispatchers.MessageCommandDispatcher;
import lombok.RequiredArgsConstructor;
import net.dv8tion.jda.api.JDA;
import net.dv8tion.jda.api.JDABuilder;
import net.dv8tion.jda.api.entities.Activity;
import net.dv8tion.jda.api.interactions.commands.build.Commands;
import net.dv8tion.jda.api.interactions.commands.build.SlashCommandData;
import net.dv8tion.jda.api.requests.GatewayIntent;
import net.dv8tion.jda.api.requests.restaction.CommandListUpdateAction;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@RequiredArgsConstructor
public class JDAClientConfiguration {

    @Value("${discord.bot.token}")
    private String token;

    @Value("${discord.guild.id}")
    private String guildId;

    @Value("${discord.status}")
    private String status;

    private final MessageCommandDispatcher messageEventDispatcher;

    private final SlashCommandDispatcher slashCommandDispatcher;

    @Bean
    public JDA jdaClient() throws InterruptedException{

        JDA discordApplication = JDABuilder.createDefault(token)
                .enableIntents(GatewayIntent.MESSAGE_CONTENT)
                .setActivity(Activity.playing(status))
                .addEventListeners(messageEventDispatcher)
                .addEventListeners(slashCommandDispatcher)
                .build();
        discordApplication.awaitReady();

        registerSlashCommands(discordApplication);

        return discordApplication;

    }

    public void registerSlashCommands(JDA jdaClient) {
        CommandListUpdateAction commands = jdaClient.getGuildById(guildId).updateCommands();

        for (ISlashCommand cmd : slashCommandDispatcher.getCommandRegistry().values()) {
            SlashCommand slashCommand = cmd.getClass().getAnnotation(SlashCommand.class);
            SlashCommandData slashCommandData = Commands.slash(slashCommand.command(), slashCommand.description());

            for (Option option : cmd.getClass().getAnnotationsByType(Option.class)) {
                slashCommandData.addOption(option.type(), option.name(), option.description(), option.required());
            }

            commands.addCommands(slashCommandData);
        }
        commands.queue();
    }
}
