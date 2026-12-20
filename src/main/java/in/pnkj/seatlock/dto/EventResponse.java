package in.pnkj.seatlock.dto;

import in.pnkj.seatlock.Repository.VenueRepository;
import in.pnkj.seatlock.entity.Category;
<<<<<<< HEAD
=======
import in.pnkj.seatlock.entity.Event;
>>>>>>> 3021931 (lock is working)
import in.pnkj.seatlock.entity.Venue;

import java.math.BigDecimal;

<<<<<<< HEAD
public record EventResponse (Long id , String title , VenueResponse venue , Category category ){
=======
public record EventResponse (Long id , String title 
        , VenueResponse venue , Category category 
){
    public static  EventResponse from(Event event){
       return new EventResponse(
               event.getId(),
               event.getTitle(),
               VenueResponse.from(event.getVenue()),
               event.getCategory()

       );
    }
>>>>>>> 3021931 (lock is working)
}
