package fr.dpeynot.mimir;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.EnableAspectJAutoProxy;

@SpringBootApplication
@EnableAspectJAutoProxy
public class MimirLflDiscordBotApplication {

	public static void main(String[] args) {
		SpringApplication.run(MimirLflDiscordBotApplication.class, args);
	}

}
