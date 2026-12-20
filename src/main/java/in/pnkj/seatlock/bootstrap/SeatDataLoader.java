package in.pnkj.seatlock.bootstrap;

import in.pnkj.seatlock.Repository.EventRepository;
import in.pnkj.seatlock.Repository.SeatRepository;
import in.pnkj.seatlock.entity.Event;
import in.pnkj.seatlock.entity.Seat;
import in.pnkj.seatlock.entity.SeatStatus;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Component
@RequiredArgsConstructor
@Order(3)
public class SeatDataLoader implements CommandLineRunner {

    private final SeatRepository seatRepository;
    private final EventRepository eventRepository;

    @Override
    public void run(String... args){
        if(seatRepository.count() == 0){
            Event event = eventRepository.findByTitle("DoomsDay")
                    .orElseThrow();

            Map<String, Integer> capacityBySection = new LinkedHashMap<>();
            capacityBySection.put("A", 90);
            capacityBySection.put("B", 90);
            capacityBySection.put("C", 80);
            capacityBySection.put("D", 80);
            capacityBySection.put("E", 80);
            capacityBySection.put("F", 80);


            List<Seat> seats = new ArrayList<>(500);

            for(Map.Entry<String,Integer> entry: capacityBySection.entrySet()){
                String section = entry.getKey();
                int count = entry.getValue();


                for(int i = 1; i <= count; i++){
                    seats.add(Seat.builder()
                            .event(event)
                            .section(section)
                            .seatNumber(section + i)
                            .price(new BigDecimal("499.00"))
                            .status(SeatStatus.AVAILABLE)
                            .holdExpireAt(Instant.now().plusSeconds(900))
<<<<<<< HEAD
                            .build());
=======
                            .build());  
>>>>>>> 3021931 (lock is working)
                }
            }
            seatRepository.saveAll(seats);
        }
    }


}
