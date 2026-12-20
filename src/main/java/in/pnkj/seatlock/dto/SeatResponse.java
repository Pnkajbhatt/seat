package in.pnkj.seatlock.dto;


import in.pnkj.seatlock.entity.Seat;
import in.pnkj.seatlock.entity.SeatStatus;

import java.math.BigDecimal;

public record SeatResponse(
        Long id,
        EventResponse event,
        BookingResponse booking,
        String seatNumber,
        BigDecimal price,
        SeatStatus status
) {
    public static SeatResponse from(Seat seat) {
        EventResponse eventResponse = seat.getEvent() == null
                ? null
                : EventResponse.from(seat.getEvent());

        BookingResponse bookingResponse = seat.getBooking() == null
                ? null
                : BookingResponse.from(seat.getBooking());

        return new SeatResponse(
                seat.getId(),
                eventResponse,
                bookingResponse,
                seat.getSeatNumber(),
                seat.getPrice(),
                seat.getStatus()
        );
    }
}