package BookMyShow.Exception;

public class ShowNotFoundException extends RuntimeException{

    public ShowNotFoundException(){}

    public ShowNotFoundException(String message){
        super(message);
    }

    public ShowNotFoundException(String message, Throwable cause){
        super(message, cause);
    }
}
