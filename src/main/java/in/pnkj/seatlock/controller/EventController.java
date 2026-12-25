package in.pnkj.seatlock.controller;

import in.pnkj.seatlock.dto.EventResponse;
import in.pnkj.seatlock.entity.Category;
import in.pnkj.seatlock.service.EventService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/events")
public class EventController {
    private final EventService eventService;

    @GetMapping()
    public List<EventResponse> findAllEvents(){
        return eventService.getEvents();
    }

    @GetMapping("search")
    public List<EventResponse> getByCategory(@RequestParam Category category){
        return eventService.getByCategory(category);
    }
}
