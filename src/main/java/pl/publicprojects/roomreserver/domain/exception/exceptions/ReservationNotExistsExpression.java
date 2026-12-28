package pl.publicprojects.roomreserver.domain.exception.exceptions;

import pl.publicprojects.roomreserver.domain.exception.GeneralException;

public class ReservationNotExistsExpression extends GeneralException {
    public ReservationNotExistsExpression() {
        super(404);
    }
    public ReservationNotExistsExpression(String message, Throwable throwable) {
        super(404, message, throwable);
    }

    public ReservationNotExistsExpression(String message) {
        super(404, message);
    }

    public ReservationNotExistsExpression(Throwable throwable) {
        super(404, throwable);
    }
}
