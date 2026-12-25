package in.pnkj.seatlock.Repository;

import in.pnkj.seatlock.entity.Seat;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SeatRepository extends JpaRepository<Seat, Long> {
}
