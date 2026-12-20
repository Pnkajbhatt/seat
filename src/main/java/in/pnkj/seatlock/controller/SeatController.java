package in.pnkj.seatlock.controller;

import in.pnkj.seatlock.dto.SeatResponse;
import in.pnkj.seatlock.entity.Seat;
import in.pnkj.seatlock.service.SeatService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/seats")
public class SeatController {

    private final SeatService seatService;

    @GetMapping("/all")
    public ResponseEntity<List<SeatResponse>> getAllSeats() {
        List<SeatResponse> responses = seatService.getAllSeat().stream()
                .map(SeatResponse::from)
                .toList();

        return ResponseEntity.ok(responses);
    }

    @GetMapping("/available")
    public ResponseEntity<List<SeatResponse>> getSeats() {
        List<SeatResponse> responses = seatService.getSeats().stream()
                .map(SeatResponse::from)
                .toList();

        return ResponseEntity.ok(responses);
    }

    @PostMapping("/{seatId}/hold")
    public ResponseEntity<SeatResponse> holdSeat(@PathVariable Long seatId) {
        Seat seat = seatService.BookSeat(seatId);
        return ResponseEntity.ok(SeatResponse.from(seat));
    }
}