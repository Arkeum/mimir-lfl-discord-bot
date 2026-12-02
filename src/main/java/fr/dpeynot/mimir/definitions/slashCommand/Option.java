package fr.dpeynot.mimir.definitions.slashCommand;

import net.dv8tion.jda.api.interactions.commands.OptionType;

import java.lang.annotation.*;

@Retention(RetentionPolicy.RUNTIME)
public @interface Option {
    OptionType type() default OptionType.UNKNOWN;
    String name();
    String description();
    boolean required() default false;
}
