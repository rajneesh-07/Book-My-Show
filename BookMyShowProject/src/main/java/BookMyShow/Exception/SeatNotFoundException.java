package BookMyShow.Exception;

public class SeatNotFoundException extends RuntimeException{

    public SeatNotFoundException(){}

    public SeatNotFoundException(String message){
        super(message);
    }

    public SeatNotFoundException(String message, Throwable cause){
        super(message, cause);
    }
}
