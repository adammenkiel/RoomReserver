package pl.publicprojects.roomreserver.application.services;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pl.publicprojects.roomreserver.domain.exception.exceptions.IncorrectReservationException;
import pl.publicprojects.roomreserver.domain.exception.exceptions.ReservationConflictException;
import pl.publicprojects.roomreserver.domain.exception.exceptions.ReservationNotExistsExpression;
import pl.publicprojects.roomreserver.domain.reservation.Reservation;
import pl.publicprojects.roomreserver.domain.reservation.ReservationStatus;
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

    public Reservation createReservation(
            String roomName,
            String reserverName,
            String reserverSurname,
            LocalDateTime startTime,
            LocalDateTime endTime
    ) {
        if(LocalDateTime.now().isAfter(startTime))
            throw new IncorrectReservationException("You can't reserve a room for the past");

        Reservation reservation = Reservation.createReservation(
                roomName,
                reserverName,
                reserverSurname,
                startTime,
                endTime
        );
        if(this.reservationRepository.saveReservation(reservation) == 0) {
            throw new ReservationConflictException("A conflict occurred!");
        }
        return reservation;
    }
    public Reservation getReservationById(UUID uuid) {
        return this.reservationRepository.findById(uuid)
                .orElseThrow(() -> new ReservationNotExistsExpression("Reservation with uuid=" + uuid + " does not exist!"));
    }

    public void cancelReservation(Reservation reservation) {
        this.cancelReservation(reservation.getUuid());
    }


    @Transactional
    public void cancelReservation(UUID uuid) {
        Reservation reservation = this.getReservationById(uuid); // We don't need to prevent against race condition here
        reservation.setReservationStatus(ReservationStatus.CANCELLED);
        this.reservationRepository.save(reservation);
    }

    public List<Reservation> getReservationsList(String className, LocalDateTime time) {
        return this.reservationRepository.getReservationsListByRoomName(className, time);
    }

    public List<Reservation> getReservationsList(String className) {
        if(className == null) return this.reservationRepository.findAll();
        return this.reservationRepository.getReservationsListByRoomName(className, LocalDateTime.now());
    }

}
