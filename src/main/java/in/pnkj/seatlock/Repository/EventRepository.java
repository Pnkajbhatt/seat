package in.pnkj.seatlock.Repository;

import in.pnkj.seatlock.entity.Category;
import in.pnkj.seatlock.entity.Event;
import in.pnkj.seatlock.entity.Venue;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface EventRepository extends JpaRepository<Event,Long> {
    Optional<Event> findByTitle(String Name);

    List<Event> findByCategory(Category category);

}
