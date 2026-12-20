package in.pnkj.seatlock.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@Table(name = "event" , indexes = @Index(columnList = "venue_id,category"))
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Event {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
<<<<<<< HEAD
    @JoinColumn(name = "venue_id")
=======
    @JoinColumn(name = "venue_id", nullable = false)
>>>>>>> 3021931 (lock is working)
    private Venue venue;

    @Column(nullable = false)
    private String title;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING )
    private Category category;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING )
    private EventStatus status;

    @Column(nullable = false , precision = 10, scale = 2)
    private BigDecimal basePrice;


    @Column(nullable = false)
    @CreationTimestamp
    private LocalDateTime startAt;
}
