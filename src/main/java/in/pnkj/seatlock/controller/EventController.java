package in.pnkj.seatlock.controller;

import in.pnkj.seatlock.dto.EventResponse;
import in.pnkj.seatlock.entity.Category;
<<<<<<< HEAD
import in.pnkj.seatlock.service.EventService;
import lombok.RequiredArgsConstructor;
=======
import in.pnkj.seatlock.entity.Event;
import in.pnkj.seatlock.service.EventService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
>>>>>>> 3021931 (lock is working)
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

<<<<<<< HEAD
=======
import java.awt.print.Pageable;
>>>>>>> 3021931 (lock is working)
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/events")
public class EventController {
    private final EventService eventService;

    @GetMapping()
<<<<<<< HEAD
    public List<EventResponse> findAllEvents(){
        return eventService.getEvents();
    }

    @GetMapping("search")
=======
    public ResponseEntity<Page<EventResponse>> getEvents(
            @RequestParam(defaultValue = "0") int page
    ){
        return ResponseEntity.ok(eventService.getEvent(page));
    }
    

    @GetMapping("/search")
>>>>>>> 3021931 (lock is working)
    public List<EventResponse> getByCategory(@RequestParam Category category){
        return eventService.getByCategory(category);
    }
}
