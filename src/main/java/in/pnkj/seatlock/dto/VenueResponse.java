package in.pnkj.seatlock.dto;

<<<<<<< HEAD
public record VenueResponse(Long id, String name) {}
=======
import in.pnkj.seatlock.entity.Event;
import in.pnkj.seatlock.entity.Venue;

public record VenueResponse(Long id, String name) {
    public static VenueResponse from(Venue venue){
        return new VenueResponse(
                venue.getId(),
                venue.getName()
        );
    }



}
>>>>>>> 3021931 (lock is working)
