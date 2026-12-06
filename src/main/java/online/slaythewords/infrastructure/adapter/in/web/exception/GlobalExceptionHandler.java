package online.slaythewords.infrastructure.adapter.in.web.exception;

import lombok.RequiredArgsConstructor;
import online.slaythewords.domain.exception.DomainException;
import online.slaythewords.domain.exception.PlayerNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
@RequiredArgsConstructor
public class GlobalExceptionHandler {

    private final MessageUtils messageUtils;

    @ExceptionHandler(PlayerNotFoundException.class)

    public ProblemDetail handlerPlayerNotFound(PlayerNotFoundException ex) {
        return buildProblemDetail(HttpStatus.NOT_FOUND, ex);
    }

    private ProblemDetail buildProblemDetail(HttpStatus status, DomainException ex) {
        String localizedMessage = messageUtils.getMessage(ex.getErrorCode(), ex.getArgs());
        ProblemDetail problemDetail = ProblemDetail.forStatusAndDetail(status, localizedMessage);
        problemDetail.setProperty("errorCode", ex.getErrorCode());
        return problemDetail;
    }
}
