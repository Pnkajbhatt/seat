package in.pnkj.seatlock.Repository;

import in.pnkj.seatlock.entity.Seat;
<<<<<<< HEAD
import org.springframework.data.jpa.repository.JpaRepository;

public interface SeatRepository extends JpaRepository<Seat, Long> {
=======
import in.pnkj.seatlock.entity.SeatStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.Instant;
import java.util.List;

public interface SeatRepository extends JpaRepository<Seat, Long> {
    List<Seat> findByStatus(SeatStatus status);
    List<Seat> findAllByEventIdAndSeatNumberIn(Long eventId, List<String> seatNumbers);
    
    List<Seat> findSeatByStatusAndHoldExpireAtBefore(
            SeatStatus status,
            Instant time
    );
>>>>>>> 3021931 (lock is working)
}
