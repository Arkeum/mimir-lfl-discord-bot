package fr.dpeynot.mimir.definitions.slashCommand;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.METHOD})
public @interface SlashCommand {
    String command();
    String description() default "";
    Option[] options() default {};
}
