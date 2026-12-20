package in.pnkj.seatlock.bootstrap;

import in.pnkj.seatlock.Repository.UserRepository;
import in.pnkj.seatlock.entity.User;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Order(4)
public class UserDataLoader  implements CommandLineRunner {
    private final UserRepository userRepository;

    @Override
    public void run(String... args){
        if(userRepository.count() == 0){
            User user = User.builder()
                    .name("superHero")
                    .email("211@gamil.com")
                    .phoneNumber("8448335711")
                    .build();

            userRepository.save(user);
        }
    }
}
