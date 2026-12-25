package in.pnkj.seatlock.service;

import in.pnkj.seatlock.Repository.EventRepository;
import in.pnkj.seatlock.dto.EventResponse;
import in.pnkj.seatlock.dto.VenueResponse;
import in.pnkj.seatlock.entity.Category;
import in.pnkj.seatlock.entity.Event;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@RequiredArgsConstructor
@Service
public class EventService {
    private final EventRepository eventRepository;

    public List<EventResponse> getEvents(){
        List<Event> responses =  eventRepository.findAll();

        return responses.stream()
                .map(response -> new EventResponse(
                        response.getId(),response.getTitle(),
                        new VenueResponse(response.getVenue().getId(),response.getVenue().getName()),response.getCategory()
                )).toList();
    }

    public List<EventResponse> getByCategory(Category category){
        List<Event> responses =  eventRepository.findByCategory(category);

        return responses.stream()
                .map(response -> new EventResponse(
                        response.getId(),response.getTitle(),
                        new VenueResponse(response.getVenue().getId(),response.getVenue().getName()),response.getCategory()
                )).toList();
    }

}
