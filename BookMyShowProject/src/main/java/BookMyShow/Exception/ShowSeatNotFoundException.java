package BookMyShow.Exception;

public class ShowSeatNotFoundException extends RuntimeException{

    public ShowSeatNotFoundException(){}

    public ShowSeatNotFoundException(String message){
        super(message);
    }

    public ShowSeatNotFoundException(String message, Throwable cause){
        super(message, cause);
    }
}
