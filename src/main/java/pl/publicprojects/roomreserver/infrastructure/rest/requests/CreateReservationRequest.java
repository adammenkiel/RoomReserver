package pl.publicprojects.roomreserver.infrastructure.rest.requests;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.LocalDateTime;

@Getter
@AllArgsConstructor
public class CreateReservationRequest {
    private String roomName;
    private String reserverName;
    private String reserverSurname;
    private String startTime;
    private String endTime;
}
