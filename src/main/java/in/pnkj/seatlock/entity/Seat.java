package in.pnkj.seatlock.entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.Instant;

@Entity
@Getter
@Setter
@Table(name = "seats" , indexes = @Index(name = "idx_seat_event_status", columnList = "event_id,status")
        ,uniqueConstraints = @UniqueConstraint(
                name = "seat_event_number",
                columnNames = {"event_id","seat_number"}
))
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Seat {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "event_id", nullable = false)
    private Event event;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn( name = "booking_id")
    private Booking booking;


    @Column(nullable = false)
    private String section;

    @Column(name = "seat_number", nullable = false)
    private String seatNumber;


    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal price;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private SeatStatus status;

    @Column(nullable = false)
    private Instant holdExpireAt;
}
