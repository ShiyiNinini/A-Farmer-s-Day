package game.backend.domain;

import org.springframework.http.HttpStatus;

public class GameActionException extends RuntimeException {
    private final HttpStatus status;

    public GameActionException(HttpStatus status, String message) {
        super(message);
        this.status = status;
    }

    public HttpStatus getStatus() {
        return status;
    }

    public static GameActionException notFound(String message) {
        return new GameActionException(HttpStatus.NOT_FOUND, message);
    }

    public static GameActionException badRequest(String message) {
        return new GameActionException(HttpStatus.BAD_REQUEST, message);
    }
}
