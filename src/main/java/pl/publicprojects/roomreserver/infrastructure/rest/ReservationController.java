package pl.publicprojects.roomreserver.infrastructure.rest;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pl.publicprojects.roomreserver.application.services.ReservationService;
import pl.publicprojects.roomreserver.domain.reservation.Reservation;
import pl.publicprojects.roomreserver.infrastructure.rest.requests.CreateReservationRequest;

import java.time.LocalDateTime;
import java.util.UUID;

@RestController
@RequestMapping("/app/reservation")
public class ReservationController {

    private final ReservationService reservationService;

    public ReservationController(
            ReservationService reservationService
    ) {
        this.reservationService = reservationService;
    }

    @PostMapping("/create")
    public ResponseEntity<?> createReservation(@Valid @RequestBody CreateReservationRequest request) {
        Reservation r = this.reservationService.createReservation(
            request.getRoomName(),
            request.getReserverName(),
            request.getReserverSurname(),
            LocalDateTime.parse(request.getStartTime()),
            LocalDateTime.parse(request.getEndTime())
        );
        return ResponseEntity.ok(r);
    }

    @GetMapping("/get/{uuid}")
    public ResponseEntity<?> getReservation(@PathVariable UUID uuid) {
        return ResponseEntity.ok(
                this.reservationService.getReservationById(uuid)
        );
    }
    @PatchMapping("/cancel/{uuid}")
    public ResponseEntity<?> cancelReservation(@PathVariable UUID uuid) {
        this.reservationService.cancelReservation(uuid);
        return ResponseEntity.ok("Reservation cancelled");
    }
    @GetMapping("/list")
    public ResponseEntity<?> getReservationList(@RequestParam(required = false) String roomName) {
        return ResponseEntity.ok(
                this.reservationService.getReservationsList(roomName)
        );
    }
}
