package pl.publicprojects.roomreserver.domain.exception.exceptions;

import pl.publicprojects.roomreserver.domain.exception.GeneralException;

public class ReservationConflictException extends GeneralException {
    public ReservationConflictException() {
        super(409);
    }
    public ReservationConflictException(String message, Throwable throwable) {
        super(409, message, throwable);
    }

    public ReservationConflictException(String message) {
        super(409, message);
    }

    public ReservationConflictException(Throwable throwable) {
        super(409, throwable);
    }
}
