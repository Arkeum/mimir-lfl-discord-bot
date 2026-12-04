package fr.dpeynot.mimir.exceptions;

public class MissingOptionException extends RuntimeException {
    public MissingOptionException(String message) {
        super(message);
    }
}
