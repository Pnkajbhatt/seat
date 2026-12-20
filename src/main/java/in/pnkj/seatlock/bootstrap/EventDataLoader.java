package in.pnkj.seatlock.bootstrap;

import in.pnkj.seatlock.Repository.EventRepository;
import in.pnkj.seatlock.Repository.VenueRepository;
import in.pnkj.seatlock.entity.Category;
import in.pnkj.seatlock.entity.Event;
import in.pnkj.seatlock.entity.EventStatus;
import in.pnkj.seatlock.entity.Venue;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.List;

import static in.pnkj.seatlock.entity.EventStatus.ON_SALE;


@Component
@RequiredArgsConstructor
@Order(2)
public class EventDataLoader implements CommandLineRunner {
    private final EventRepository eventRepository;
    private final VenueRepository venueRepository;


    @Override
    public void run(String... args){
        if(eventRepository.count() == 0){

            Venue abc = venueRepository.findByName("ABC")
                    .orElseThrow();

            Venue sky_arena = venueRepository.findByName("Sky Arena")
                    .orElseThrow();

            Venue grandPalace = venueRepository.findByName("Grand Palace")
                    .orElseThrow();

            Venue musicHouse = venueRepository.findByName("Music House")
                    .orElseThrow();


            List<Event> events = List.of(
                    Event.builder()
                            .category(Category.Movie)
                            .title("DoomsDay")
                            .venue(abc)
                            .status(ON_SALE)
                            .basePrice(BigDecimal.valueOf(300.00))
                            .build(),
                    Event.builder()
                            .category(Category.Movie)
                            .title("DUNE 3")
                            .venue(abc)
                            .status(ON_SALE)
                            .basePrice(BigDecimal.valueOf(500.00))
                            .build()
                    ,
                    Event.builder()
                            .category(Category.Stand_up_Comedy)
                            .title("SameyIsAlive")
                            .venue(sky_arena)
                            .status(ON_SALE)
                            .basePrice(BigDecimal.valueOf(1000.00))
                            .build(),
                    Event.builder()
                            .category(Category.Music_Festival)
                            .title("DJPJ")
                            .venue(musicHouse)
                            .status(ON_SALE)
                            .basePrice(BigDecimal.valueOf(200.00))
                            .build(),
                    Event.builder()
                            .category(Category.Food_Festival)
                            .title("khana khazana")
                            .venue(grandPalace)
                            .status(ON_SALE)
                            .basePrice(BigDecimal.valueOf(00.00))
                            .build(),Event.builder()
                            .category(Category.Movie)
                            .title("Interstellar Rewind")
                            .venue(grandPalace)
                            .status(ON_SALE)
                            .basePrice(BigDecimal.valueOf(350.00))
                            .build(),
                    Event.builder()
                            .category(Category.Stand_up_Comedy)
                            .title("Laugh Riot")
                            .venue(abc)
                            .status(ON_SALE)
                            .basePrice(BigDecimal.valueOf(700.00))
                            .build(),
                    Event.builder()
                            .category(Category.Music_Festival)
                            .title("Rock Night 2026")
                            .venue(sky_arena)
                            .status(ON_SALE)
                            .basePrice(BigDecimal.valueOf(800.00))
                            .build(),
                    Event.builder()
                            .category(Category.Food_Festival)
                            .title("Biryani Mela")
                            .venue(musicHouse)
                            .status(ON_SALE)
                            .basePrice(BigDecimal.valueOf(150.00))
                            .build(),
                    Event.builder()
                            .category(Category.Movie)
                            .title("Mission Mumbai")
                            .venue(sky_arena)
                            .status(ON_SALE)
                            .basePrice(BigDecimal.valueOf(250.00))
                            .build(),
                    Event.builder()
                            .category(Category.Movie)
                            .title("Avatar Fire Bound")
                            .venue(sky_arena)
                            .status(ON_SALE)
                            .basePrice(BigDecimal.valueOf(400.00))
                            .build(),
                    Event.builder()
                            .category(Category.Stand_up_Comedy)
                            .title("Open Mic Nights")
                            .venue(grandPalace)
                            .status(ON_SALE)
                            .basePrice(BigDecimal.valueOf(600.00))
                            .build(),
                    Event.builder()
                            .category(Category.Music_Festival)
                            .title("Sufi Sunday")
                            .venue(abc)
                            .status(ON_SALE)
                            .basePrice(BigDecimal.valueOf(450.00))
                            .build(),
                    Event.builder()
                            .category(Category.Food_Festival)
                            .title("Street Food Fiesta")
                            .venue(sky_arena)
                            .status(ON_SALE)
                            .basePrice(BigDecimal.valueOf(100.00))
                            .build(),
                    Event.builder()
                            .category(Category.Movie)
                            .title("Space Odyssey Re-run")
                            .venue(musicHouse)
                            .status(ON_SALE)
                            .basePrice(BigDecimal.valueOf(275.00))
                            .build()
            );

            eventRepository.saveAll(events);
        }
    }

}
