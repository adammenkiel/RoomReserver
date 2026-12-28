package pl.publicprojects.roomreserver.domain.exception;

import lombok.Getter;

@Getter
public abstract class GeneralException extends RuntimeException {

    private final int errorCode;

    public GeneralException(int errorCode) {
        this.errorCode = errorCode;
    }

    public GeneralException(int errorCode, String message) {
        super(message);
        this.errorCode = errorCode;
    }
    public GeneralException(int errorCode, String message, Throwable err) {
        super(message, err);
        this.errorCode = errorCode;
    }
    public GeneralException(int errorCode, Throwable err) {
        super(err);
        this.errorCode = errorCode;
    }
}
