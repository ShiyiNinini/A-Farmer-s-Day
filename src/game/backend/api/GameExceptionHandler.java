package game.backend.api;

import game.backend.domain.GameActionException;
import game.backend.dto.ErrorResponseDto;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.Instant;

@RestControllerAdvice
public class GameExceptionHandler {
    @ExceptionHandler(GameActionException.class)
    public ResponseEntity<ErrorResponseDto> handleGameAction(GameActionException exception) {
        return ResponseEntity.status(exception.getStatus())
                .body(new ErrorResponseDto(exception.getMessage(), exception.getStatus().value(), Instant.now()));
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponseDto> handleValidation(MethodArgumentNotValidException exception) {
        return ResponseEntity.badRequest()
                .body(new ErrorResponseDto("Request validation failed.", 400, Instant.now()));
    }
}
