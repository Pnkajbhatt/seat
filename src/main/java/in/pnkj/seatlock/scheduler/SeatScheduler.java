package in.pnkj.seatlock.scheduler;

import in.pnkj.seatlock.entity.Seat;
import in.pnkj.seatlock.entity.SeatStatus;
import in.pnkj.seatlock.service.SeatService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.concurrent.TimeUnit;

@Component
@RequiredArgsConstructor
@Slf4j
public class SeatScheduler {
    
    private final SeatService seatService;
    
    @Scheduled(fixedDelay = 60,timeUnit = TimeUnit.SECONDS)
    public void setSeatSchedule(){
        try{
            List<Seat> seats = seatService.getSeats();
            if(seats.isEmpty()){
                log.info("All Tasks are Expired!!");
                return;
            }
            seats.forEach(seat -> {
                seat.setStatus(SeatStatus.AVAILABLE);
                seat.setHoldExpireAt(null);
            });

            seatService.updateSeats(seats);
            seats.forEach(seat -> log.info("{}has been expired!!", seat.getSeatNumber()));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }
}
