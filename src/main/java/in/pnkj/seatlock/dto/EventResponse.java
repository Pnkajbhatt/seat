package in.pnkj.seatlock.dto;

import in.pnkj.seatlock.Repository.VenueRepository;
import in.pnkj.seatlock.entity.Category;
import in.pnkj.seatlock.entity.Venue;

import java.math.BigDecimal;

public record EventResponse (Long id , String title , VenueResponse venue , Category category ){
}
