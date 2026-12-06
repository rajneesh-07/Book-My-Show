package BookMyShow.Exception;

public class SelectedSeatNotAvailableException extends RuntimeException{

    public SelectedSeatNotAvailableException(){}

    public SelectedSeatNotAvailableException(String message){
        super(message);
    }

    public SelectedSeatNotAvailableException(String message, Throwable cause){
        super(message, cause);
    }
}
