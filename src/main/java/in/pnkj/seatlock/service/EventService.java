package in.pnkj.seatlock.service;

import in.pnkj.seatlock.Repository.EventRepository;
import in.pnkj.seatlock.dto.EventResponse;
import in.pnkj.seatlock.dto.VenueResponse;
import in.pnkj.seatlock.entity.Category;
import in.pnkj.seatlock.entity.Event;
import lombok.RequiredArgsConstructor;
<<<<<<< HEAD
=======
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
>>>>>>> 3021931 (lock is working)
import org.springframework.stereotype.Service;

import java.util.List;

<<<<<<< HEAD
=======
import static java.util.stream.Collectors.toList;

>>>>>>> 3021931 (lock is working)
@RequiredArgsConstructor
@Service
public class EventService {
    private final EventRepository eventRepository;

<<<<<<< HEAD
    public List<EventResponse> getEvents(){
        List<Event> responses =  eventRepository.findAll();

        return responses.stream()
                .map(response -> new EventResponse(
                        response.getId(),response.getTitle(),
                        new VenueResponse(response.getVenue().getId(),response.getVenue().getName()),response.getCategory()
                )).toList();
    }
=======
    
    public Page<EventResponse> getEvent(int page){
        Pageable pageable = PageRequest.of(page,5 );
        Page<Event> events = eventRepository.findAll(pageable);

        return events.map(EventResponse::from);
    }
    
>>>>>>> 3021931 (lock is working)

    public List<EventResponse> getByCategory(Category category){
        List<Event> responses =  eventRepository.findByCategory(category);

        return responses.stream()
<<<<<<< HEAD
                .map(response -> new EventResponse(
                        response.getId(),response.getTitle(),
                        new VenueResponse(response.getVenue().getId(),response.getVenue().getName()),response.getCategory()
                )).toList();
=======
                .map(EventResponse::from).toList();
>>>>>>> 3021931 (lock is working)
    }

}
