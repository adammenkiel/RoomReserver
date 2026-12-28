package pl.publicprojects.roomreserver.application.services;

import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;
import pl.publicprojects.roomreserver.domain.reservation.Reservation;
import pl.publicprojects.roomreserver.infrastructure.repositories.ReservationRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
public class ReservationService {

    private final ReservationRepository reservationRepository;

    public ReservationService(
            ReservationRepository reservationRepository
    ) {
        this.reservationRepository = reservationRepository;
    }

    public void createReservation(
            String roomName,
            String reserverName,
            String reserverSurname,
            LocalDateTime startTime,
            LocalDateTime endTime
    ) {
        Reservation reservation = Reservation.createReservation(
                roomName,
                reserverName,
                reserverSurname,
                startTime,
                endTime
        );
        this.reservationRepository.save(reservation);
    }
    public Reservation getReservationById(UUID uuid) {
        if(!this.reservationRepository.existsById(uuid))
            throw new RuntimeException("Reservation with uuid=" + uuid + " does not exist!");
        return this.reservationRepository.getReferenceById(uuid);
    }

    public void cancelReservation(Reservation reservation) {
        this.cancelReservation(reservation.getUuid());
    }

    public void cancelReservation(UUID uuid) {}

    public List<Reservation> getReservations(String className) {
        return null;
    }
}
