package in.pnkj.seatlock.Repository;

import in.pnkj.seatlock.entity.Category;
import in.pnkj.seatlock.entity.Event;
import in.pnkj.seatlock.entity.Venue;
<<<<<<< HEAD
=======
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
>>>>>>> 3021931 (lock is working)
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface EventRepository extends JpaRepository<Event,Long> {
    Optional<Event> findByTitle(String Name);
<<<<<<< HEAD

=======
    Page<Event> findAll(Pageable pageable);
>>>>>>> 3021931 (lock is working)
    List<Event> findByCategory(Category category);

}
