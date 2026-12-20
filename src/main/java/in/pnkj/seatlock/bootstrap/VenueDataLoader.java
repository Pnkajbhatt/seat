package in.pnkj.seatlock.bootstrap;

import in.pnkj.seatlock.Repository.VenueRepository;
import in.pnkj.seatlock.entity.Venue;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
@Order(1)
public class VenueDataLoader implements CommandLineRunner {

    private final VenueRepository venueRepository;

    @Override
    public void run(String... args){
        if(venueRepository.count() == 0){
            List<Venue> venues = List.of(
                    Venue.builder().name("ABC").city("ghaziabad").address("F8 patel marg").totalCapacity(500).build(),
                    Venue.builder().name("Sky Arena").city("delhi").address("Connaught Place").totalCapacity(1200).build(),
                    Venue.builder().name("Rock Hall").city("noida").address("Sector 18 Market").totalCapacity(300).build(),
                    Venue.builder().name("Grand Palace").city("gurgaon").address("MG Road").totalCapacity(800).build(),
                    Venue.builder().name("Music House").city("faridabad").address("NIT Main Road").totalCapacity(450).build()
            );

           venueRepository.saveAll(venues);
        }
    }
}
