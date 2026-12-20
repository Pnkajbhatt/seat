package in.pnkj.seatlock.bootstrap;

import in.pnkj.seatlock.Repository.BookingRepository;
import in.pnkj.seatlock.Repository.EventRepository;
import in.pnkj.seatlock.Repository.SeatRepository;
import in.pnkj.seatlock.Repository.UserRepository;
import in.pnkj.seatlock.entity.Booking;
import in.pnkj.seatlock.entity.BookingStatus;
import in.pnkj.seatlock.entity.Event;
import in.pnkj.seatlock.entity.Seat;
import in.pnkj.seatlock.entity.SeatStatus;
import in.pnkj.seatlock.entity.User;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Component
@RequiredArgsConstructor
@Order(5)
public class BookingDataLoader implements CommandLineRunner {

    private final BookingRepository bookingRepository;
    private final EventRepository eventRepository;
    private final SeatRepository seatRepository;
    private final UserRepository userRepository;

    @Override
    @Transactional
    public void run(String... args) {
        if (bookingRepository.count() > 0) {
            return;
        }

        Event event = eventRepository.findByTitle("DoomsDay").orElseThrow();
        User user = userRepository.findByEmail("211@gamil.com").orElseThrow();

        List<Seat> seatsToBook = seatRepository.findAllByEventIdAndSeatNumberIn(
                event.getId(),
                List.of("A1", "A2")
        );

        if (seatsToBook.size() < 2) {
            return;
        }

        BigDecimal totalAmount = seatsToBook.stream()
                .map(Seat::getPrice)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        Booking booking = new Booking();
        booking.setEvent(event);
        booking.getUsers().add(user);
        booking.setIdempotencyKey("seed-booking-doomsday-a1-a2");
        booking.setTotalAmount(totalAmount);
        booking.setStatus(BookingStatus.CONFIRMED);
        booking.setCreatedAt(LocalDateTime.now());

        Booking savedBooking = bookingRepository.save(booking);

        for (Seat seat : seatsToBook) {
            seat.setBooking(savedBooking);
            seat.setStatus(SeatStatus.BOOKED);
            savedBooking.getSeats().add(seat);
        }

        seatRepository.saveAll(seatsToBook);
    }
}