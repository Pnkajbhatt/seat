package in.pnkj.seatlock.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Setter
@Getter
@Table(name = "users", indexes = @Index(columnList = "email"))
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Long id;

    @Column(name = "name",nullable = false)
    private String name;

    @Column(name = "mobile",unique = true,nullable = false)
    private String phoneNumber;

    @Column(name = "email",unique = true,nullable = false)
    private String email;

    @ManyToMany(mappedBy = "users")
    private List<Booking> bookings = new ArrayList<>();

    @CreationTimestamp
    @Column(nullable = false)
    private LocalDateTime createdAt;
}
