package BookMyShow.Exception;

public class AuditoriumNotFoundException extends RuntimeException{

    public AuditoriumNotFoundException(){}

    public AuditoriumNotFoundException(String message){
        super(message);
    }

    public AuditoriumNotFoundException(String message, Throwable cause){
        super(message, cause);
    }
}
