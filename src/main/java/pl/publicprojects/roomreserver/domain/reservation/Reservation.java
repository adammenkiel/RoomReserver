package pl.publicprojects.roomreserver.domain.reservation;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import pl.publicprojects.roomreserver.domain.exception.exceptions.IncorrectReservationException;

import java.time.LocalDateTime;
import java.util.UUID;

@Table(
        name = "reservations"
)
@Entity
@Getter

public class Reservation {
    @Id
    private UUID uuid;

    @NotBlank
    private final String roomName;

    @NotBlank
    private final String reserverName;

    @NotBlank
    private final String reserverSurname;

    @NotNull
    private final LocalDateTime startTime;

    @Setter
    @NotNull
    private ReservationStatus reservationStatus;

    @NotNull
    private final LocalDateTime endTime;

    private Reservation(
            String roomName,
            String reserverName,
            String reserverSurname,
            LocalDateTime startTime,
            LocalDateTime endTime
    ) {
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
                roomName,
                reserverName,
                reserverSurname,
                startTime,
                endTime
        );
    }
}
