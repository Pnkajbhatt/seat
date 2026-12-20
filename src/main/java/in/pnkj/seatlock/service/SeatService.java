package in.pnkj.seatlock.service;

import in.pnkj.seatlock.Repository.SeatRepository;
import in.pnkj.seatlock.entity.Seat;
import in.pnkj.seatlock.entity.SeatStatus;
import in.pnkj.seatlock.exception.SeatAlreadyBookedException;
import in.pnkj.seatlock.exception.SeatNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.orm.ObjectOptimisticLockingFailureException;
import org.springframework.resilience.annotation.Retryable;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.List;

import static java.time.temporal.ChronoUnit.MINUTES;
import static java.time.temporal.ChronoUnit.SECONDS;

@Service
@RequiredArgsConstructor
public class SeatService {

    private final SeatRepository seatRepository;
    
    public List<Seat> getAvailableSeat(){
        return seatRepository.findByStatus(SeatStatus.AVAILABLE);
    }

    public List<Seat> getAllSeat(){
        return seatRepository.findAll();
    }

    public List<Seat> getSeats(){
        return seatRepository.findSeatByStatusAndHoldExpireAtBefore(SeatStatus.HELD,Instant.now());
    }
    
    public void updateSeats(List<Seat> seats){
        seatRepository.saveAll(seats);
        return;
    }
    
    @Transactional
    @Retryable(
            value = ObjectOptimisticLockingFailureException.class,
            maxRetries = 4
    )
    public Seat BookSeat(Long seatId) {
        Seat seat  = seatRepository.findById(seatId)
                .orElseThrow(()-> new SeatNotFoundException("Seat not found"));

        if(seat.getStatus() == SeatStatus.BOOKED){
            throw new SeatAlreadyBookedException("This Seat is already Booked "  + seat.getSeatNumber());
        }
        
        if(seat.getStatus() == SeatStatus.HELD){
            throw new SeatAlreadyBookedException("This seat is under hold.Please any other seat "  + seat.getSeatNumber());
        }
        
        seat.setStatus(SeatStatus.HELD);
        seat.setHoldExpireAt(Instant.now().plus(10, MINUTES));
        
        return seatRepository.save(seat);
    }
}
