package in.pnkj.seatlock.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(SeatNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleNotFound(SeatNotFoundException ex){
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(new ErrorResponse("NOT_FOUND", ex.getMessage()));
    }

    @ExceptionHandler(SeatAlreadyBookedException.class)
    public ResponseEntity<ErrorResponse> handleAlreadyBooked(SeatAlreadyBookedException ex){
        return ResponseEntity.status(HttpStatus.CONFLICT)
                .body(new ErrorResponse("SeatAlreadyBooked", ex.getMessage()));
    }

    @ExceptionHandler(SeatUnderProcess.class)
    public ResponseEntity<ErrorResponse> handSeatUnderProcess(SeatUnderProcess ex){
        return ResponseEntity.status(HttpStatus.CONFLICT)
                .body(new ErrorResponse("Seat is under process", ex.getMessage())); 
    }
}
