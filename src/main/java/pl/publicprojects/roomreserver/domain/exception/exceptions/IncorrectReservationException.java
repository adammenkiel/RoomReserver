package pl.publicprojects.roomreserver.domain.exception.exceptions;

import pl.publicprojects.roomreserver.domain.exception.GeneralException;

public class IncorrectReservationException extends GeneralException {
    public IncorrectReservationException() {
        super(400);
    }
    public IncorrectReservationException(String message, Throwable throwable) {
        super(400, message, throwable);
    }

    public IncorrectReservationException(String message) {
        super(400, message);
    }

    public IncorrectReservationException(Throwable throwable) {
        super(400, throwable);
    }
}
