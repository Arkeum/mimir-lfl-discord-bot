package fr.dpeynot.mimir.clients.configs;

import fr.dpeynot.mimir.annotations.Command;
import fr.dpeynot.mimir.annotations.Option;
import fr.dpeynot.mimir.annotations.Options;
import fr.dpeynot.mimir.interfaces.ICommand;
import fr.dpeynot.mimir.modules.CommandDispatcher;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import net.dv8tion.jda.api.JDA;
import net.dv8tion.jda.api.JDABuilder;
import net.dv8tion.jda.api.entities.Activity;
import net.dv8tion.jda.api.interactions.commands.build.Commands;
import net.dv8tion.jda.api.interactions.commands.build.OptionData;
import net.dv8tion.jda.api.interactions.commands.build.SlashCommandData;
import net.dv8tion.jda.api.requests.GatewayIntent;
import net.dv8tion.jda.api.requests.restaction.CommandListUpdateAction;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@RequiredArgsConstructor
public class JDAClientConfiguration {

    @Value("${mimir.discord.bot.token}")
    private String token;

    @Value("${discord.guild.id}")
    private String guildId;

    @Value("${discord.status}")
    private String status;

    private final CommandDispatcher commandDispatcher;

    @Bean
    public JDA jdaClient() throws InterruptedException{

        JDA discordApplication = JDABuilder.createDefault(token)
                .enableIntents(GatewayIntent.MESSAGE_CONTENT)
                .setActivity(Activity.playing(status))
                .addEventListeners(commandDispatcher)
                .build();
        discordApplication.awaitReady();

        registerCommands(discordApplication);

        return discordApplication;

    }

    public void registerCommands(JDA jdaClient) {
        CommandListUpdateAction commands = jdaClient.getGuildById(guildId).updateCommands();

        for (ICommand cmd : commandDispatcher.getCommandRegistry().values()) {
            Command command = cmd.getClass().getAnnotation(Command.class);
            SlashCommandData slashCommand = Commands.slash(command.command(), command.description());

            for (Option option : cmd.getClass().getAnnotationsByType(Option.class)) {
                slashCommand.addOption(option.type(), option.name(), option.description(), option.required());
            }

            commands.addCommands(slashCommand);
        }
        commands.queue();
    }
}
