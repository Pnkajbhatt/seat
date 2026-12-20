package in.pnkj.seatlock.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
@Table(name = "venue" , indexes = @Index(columnList = "city"))
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Venue {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Long id;

    private String name;

    private String city;

    @Column(nullable = false)
    private String address;

    private long totalCapacity;

    @OneToMany(mappedBy = "venue")
    private List<Event> events = new ArrayList<>();;


}
