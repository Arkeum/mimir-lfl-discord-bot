package fr.dpeynot.mimir.exceptions;

public class NullCommandOptionException extends RuntimeException {
    public NullCommandOptionException(String message) {
        super(message);
    }
}
