package in.pnkj.seatlock.Repository;

import in.pnkj.seatlock.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User,Long> {
}
