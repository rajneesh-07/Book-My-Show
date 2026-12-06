package BookMyShow.Exception;

public class SeatLimitExceedsException extends RuntimeException{

    public SeatLimitExceedsException(){}

    public SeatLimitExceedsException(String message){
        super(message);
    }

    public SeatLimitExceedsException(String message, Throwable cause){
        super(message, cause);
    }
}
