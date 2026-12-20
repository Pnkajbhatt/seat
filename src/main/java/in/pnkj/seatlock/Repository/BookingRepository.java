package in.pnkj.seatlock.Repository;

import in.pnkj.seatlock.entity.Booking;
import in.pnkj.seatlock.entity.BookingStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface BookingRepository extends JpaRepository<Booking, Long> {

    Optional<Booking> findByIdempotencyKey(String idempotencyKey);

    List<Booking> findAllByEventId(Long eventId);

    List<Booking> findAllByStatus(BookingStatus status);
}