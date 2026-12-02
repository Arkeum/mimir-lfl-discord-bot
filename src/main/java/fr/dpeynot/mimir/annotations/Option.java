package fr.dpeynot.mimir.annotations;

import net.dv8tion.jda.api.interactions.commands.OptionType;
import net.dv8tion.jda.api.interactions.commands.build.OptionData;

import java.lang.annotation.*;

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
@Repeatable(Options.class)
public @interface Option {
    OptionType type() default OptionType.UNKNOWN;
    String name();
    String description();
    boolean required() default false;
}
