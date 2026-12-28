package pl.publicprojects.roomreserver.tests.services;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.test.context.TestConstructor;
import pl.publicprojects.roomreserver.application.services.ReservationService;
import pl.publicprojects.roomreserver.domain.exception.exceptions.ReservationConflictException;
import pl.publicprojects.roomreserver.domain.reservation.ReservationStatus;
import pl.publicprojects.roomreserver.infrastructure.repositories.ReservationRepository;

import java.time.LocalDateTime;
import java.util.UUID;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureMockMvc
@TestConstructor(autowireMode = TestConstructor.AutowireMode.ALL)
public class ReservationServiceTests {
    @LocalServerPort
    private int port;

    private final ReservationRepository reservationRepository;
    private final ReservationService reservationService;

    public ReservationServiceTests( ReservationRepository reservationRepository, ReservationService reservationService) {
        this.reservationRepository = reservationRepository;
        this.reservationService = reservationService;
    }

    @BeforeEach
    void setUp() {
        reservationRepository.deleteAll();
    }

    @Test
    public void reserveTest() {
        this.reservationService.createReservation("TEST ROOM", "name", "surname", LocalDateTime.now().plusMinutes(1), LocalDateTime.now().plusMinutes(2));
    }
    @Test
    public void doubleReserveTest() {
        this.reservationService.createReservation("TEST ROOM", "name", "surname", LocalDateTime.now().plusMinutes(1), LocalDateTime.now().plusMinutes(2));
        Assertions.assertThrows(ReservationConflictException.class,
                () -> this.reservationService.createReservation("TEST ROOM", "name", "surname", LocalDateTime.now().plusMinutes(1), LocalDateTime.now().plusMinutes(2)));
    }
}

