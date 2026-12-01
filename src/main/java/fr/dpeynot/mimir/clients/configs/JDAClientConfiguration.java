package fr.dpeynot.mimir.clients.configs;

import net.dv8tion.jda.api.JDA;
import net.dv8tion.jda.api.JDABuilder;
import net.dv8tion.jda.api.requests.GatewayIntent;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class JDAClientConfiguration {

    @Value("${mimir.discord.bot.token}")
    private String token;

    @Bean
    public JDA javaDiscordApplication() throws InterruptedException{
        JDA discordApplication = JDABuilder.createDefault(token)
                .enableIntents(GatewayIntent.MESSAGE_CONTENT)
                .build();

        discordApplication.awaitReady();
        return discordApplication;

    }
}
