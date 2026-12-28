package pl.publicprojects.roomreserver.infrastructure.repositories;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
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
}
