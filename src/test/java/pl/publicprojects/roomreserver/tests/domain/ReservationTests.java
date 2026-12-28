package pl.publicprojects.roomreserver.tests.domain;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import pl.publicprojects.roomreserver.domain.exception.exceptions.IncorrectReservationException;
import pl.publicprojects.roomreserver.domain.reservation.Reservation;

import java.time.LocalDateTime;

public class ReservationTests {

    @Test
    public void createReservation() {
        Reservation.createReservation(
                "correctRoom",
                "Adam",
                "Mickiewicz",
                LocalDateTime.now(),
                LocalDateTime.now().plusHours(1)
        );
    }

    @Test
    public void createInvalidDateIntervalReservation() {
        Assertions.assertThrows(
                IncorrectReservationException.class,
                () -> Reservation.createReservation(
                    "correctRoom",
                    "Adam",
                    "Mickiewicz",
                    LocalDateTime.now(),
                    LocalDateTime.now().minusDays(1)
                )
        );
    }
}