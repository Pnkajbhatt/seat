package in.pnkj.seatlock.dto;

import in.pnkj.seatlock.entity.Booking;
import in.pnkj.seatlock.entity.BookingStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public record BookingResponse(
        Long id,
        Long eventId,
        BookingStatus status,
        BigDecimal totalAmount,
        LocalDateTime createdAt,
        List<SeatSummaryDto> seats
) {
    public record SeatSummaryDto(Long id, String section, String seatNumber, BigDecimal price) {
        
    }
    
    public static BookingResponse from(Booking booking){
        List<SeatSummaryDto>  seat = booking.getSeats().stream()
                .map(s -> new SeatSummaryDto(s.getId(),s.getSection(),s.getSeatNumber(),s.getPrice()))
                .toList();
        return new BookingResponse(
                booking.getId(),
                booking.getEvent().getId(),
                booking.getStatus(),
                booking.getTotalAmount(),
                booking.getCreatedAt(),
                seat
        );
    }
}
