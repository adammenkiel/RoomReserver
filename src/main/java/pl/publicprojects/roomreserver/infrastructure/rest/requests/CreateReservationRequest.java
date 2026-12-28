package pl.publicprojects.roomreserver.infrastructure.rest.requests;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.LocalDateTime;

@Getter
@AllArgsConstructor
public class CreateReservationRequest {
    @NotBlank
    private String roomName;
    @NotBlank
    private String reserverName;
    @NotBlank
    private String reserverSurname;
    @NotNull
    private String startTime;
    @NotNull
    private String endTime;
}
