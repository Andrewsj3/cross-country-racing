package seng201.team032.models;

/**
 * Exception thrown when the player's name does not meet requirements, e.g.,
 * it contains special characters, or it is not within the expected length.
 *
 * @author jan169
 */
public class NameException extends Exception {
    public NameException(String message) {
        super(message);
    }
}
