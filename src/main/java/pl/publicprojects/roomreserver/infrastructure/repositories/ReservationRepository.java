package pl.publicprojects.roomreserver.infrastructure.repositories;

import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import pl.publicprojects.roomreserver.domain.reservation.Reservation;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface ReservationRepository extends JpaRepository<Reservation, UUID> {
    @Query("SELECT reservation FROM Reservation reservation " +
            "WHERE reservation.roomName = :roomName AND reservation.endTime > :time AND reservation.reservationStatus = 'ACTIVE'")
    List<Reservation> getReservationsListByRoomName(
            @Param("roomName") String roomName,
            @Param("time") LocalDateTime time
    );


    /**
        That's temporary solution to partially prevent a race condition.
     */
    @Modifying
    @Transactional
    @Query(value = "INSERT INTO reservations(uuid, room_name, reserver_name, reserver_surname, start_time, end_time, reservation_status) " +
            "SELECT :#{#reservation.uuid}, :#{#reservation.roomName}, :#{#reservation.reserverName}, :#{#reservation.reserverSurname}, :#{#reservation.startTime}, :#{#reservation.endTime}, :#{#reservation.reservationStatus.name()} " +
            "WHERE NOT EXISTS ( " +
            "SELECT 1 FROM reservations WHERE :#{#reservation.startTime} < end_time AND :#{#reservation.endTime} > start_time " +
            "AND room_name = :#{#reservation.roomName} AND reservation_status = 'ACTIVE')", nativeQuery = true)
    int saveReservation(@Param("reservation") Reservation reservation);
}
