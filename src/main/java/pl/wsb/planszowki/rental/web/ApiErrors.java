package pl.wsb.planszowki.rental.web;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import pl.wsb.planszowki.rental.application.GameNotAvailableException;

import java.util.NoSuchElementException;

/**
 * Błędy wszystkich endpointów w jednym miejscu.
 */
@RestControllerAdvice
public class ApiErrors {

    // reguła biznesowa złamana: brak wolnego egzemplarza
    @ExceptionHandler(GameNotAvailableException.class)
    public ProblemDetail notAvailable(GameNotAvailableException e) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.CONFLICT, e.getMessage());
    }

    // brak klienta, gry albo wypożyczenia o podanym id
    @ExceptionHandler(NoSuchElementException.class)
    public ProblemDetail notFound(NoSuchElementException e) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, e.getMessage());
    }
}
