package in.pnkj.seatlock.exception;

public class SeatNotFoundException extends RuntimeException{
    
    public SeatNotFoundException(String message){
        super(message);
    }
}
