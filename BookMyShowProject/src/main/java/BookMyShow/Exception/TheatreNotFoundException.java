package BookMyShow.Exception;

public class TheatreNotFoundException extends RuntimeException{

    public TheatreNotFoundException(){}

    public TheatreNotFoundException(String message){
        super(message);
    }

    public TheatreNotFoundException(String message, Throwable cause){
        super(message, cause);
    }
}
