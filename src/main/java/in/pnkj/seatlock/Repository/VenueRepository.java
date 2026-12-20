package in.pnkj.seatlock.Repository;

import in.pnkj.seatlock.entity.Venue;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface VenueRepository  extends JpaRepository<Venue,Long> {
    Optional<Venue> findByName(String Name);
}
