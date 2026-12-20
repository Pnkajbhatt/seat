package in.pnkj.seatlock.Repository;

import in.pnkj.seatlock.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

<<<<<<< HEAD
public interface UserRepository extends JpaRepository<User,Long> {
=======
import java.util.Optional;

public interface UserRepository extends JpaRepository<User,Long> {
    Optional<User> findByEmail(String email);
>>>>>>> 3021931 (lock is working)
}
