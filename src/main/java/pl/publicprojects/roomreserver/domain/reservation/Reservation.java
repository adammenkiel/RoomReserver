package pl.publicprojects.roomreserver.domain.reservation;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import pl.publicprojects.roomreserver.domain.exception.exceptions.IncorrectReservationException;

import java.time.LocalDateTime;
import java.util.UUID;

@Table(
        name = "reservations"
)
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Getter
public class Reservation {
    @Id
    private UUID uuid;

    @NotBlank
    private String roomName;

    @NotBlank
    private String reserverName;

    @NotBlank
    private String reserverSurname;

    @NotNull
    private LocalDateTime startTime;

    @NotNull
    private LocalDateTime endTime;

    @Setter
    @NotNull
    @Enumerated(EnumType.STRING)
    private ReservationStatus reservationStatus;

    private Reservation(
            UUID uuid,
            String roomName,
            String reserverName,
            String reserverSurname,
            LocalDateTime startTime,
            LocalDateTime endTime
    ) {
        this.uuid = uuid;
        this.roomName = roomName;
        this.reserverName = reserverName;
        this.reserverSurname = reserverSurname;
        this.startTime = startTime;
        this.endTime = endTime;
        this.reservationStatus = ReservationStatus.ACTIVE;
    }

    public static Reservation createReservation(
            String roomName,
            String reserverName,
            String reserverSurname,
            LocalDateTime startTime,
            LocalDateTime endTime
    ) {
        if(!startTime.isBefore(endTime)) {
            throw new IncorrectReservationException("Reservation end time can't be before start time");
        }
        return new Reservation(
                UUID.randomUUID(),
                roomName,
                reserverName,
                reserverSurname,
                startTime,
                endTime
        );
    }
}
