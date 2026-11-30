package app;
public class NotABoxException extends RuntimeException
 {
    public NotABoxException(String message)
    {
        super(message);
    }
}