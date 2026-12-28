package pl.publicprojects.roomreserver.infrastructure.exception;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import pl.publicprojects.roomreserver.domain.exception.GeneralException;

@RestControllerAdvice
public class AppExceptionHandler {
    @ExceptionHandler(GeneralException.class)
    public ResponseEntity<?> handleAppError(GeneralException appException) {
        return ResponseEntity.status(appException.getErrorCode())
                .body(appException.getMessage());
    }
    @ExceptionHandler(Exception.class)
    public ResponseEntity<?> handleAppError(Exception appException) {
        return ResponseEntity.status(500)
                .body("System unknown error");
    }
}
