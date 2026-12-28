package pl.publicprojects.roomreserver.infrastructure.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import pl.publicprojects.roomreserver.domain.reservation.Reservation;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Repository
public interface ReservationRepository extends JpaRepository<Reservation, UUID> {
    @Query("SELECT reservation from Reservation reservation " +
            "WHERE reservation.roomName = :roomName AND reservation.endTime > :time")
    List<Reservation> getReservationsListByRoomName(
            @Param("roomName") String roomName,
            @Param("time") LocalDateTime time
    );

    @Modifying
    @Transactional
    @Query(value = "INSERT INTO reservations(room_name, reserver_name, reserver_surname, start_time, end_time, reservation_status)" +
            "SELECT :#{#reservation.roomName}, :#{#reservation.reserverName}, :#{#reservation.reserverSurname}, :#{#reservation.startTime}, :#{#reservation.endTime}, :#{#reservation.reservationStatus}" +
            "WHERE NOT EXISTS (" +
            "SELECT 1 FROM reservations WHERE :#{#reservation.startTime} < end_time AND :#{#reservation.endTime} > start_time" +
            "AND room_name = :#{#reservation.roomName} AND reservation_status = 'ACTIVE')", nativeQuery = true)
    void saveReservation(@Param("reservation") Reservation reservation);
}
