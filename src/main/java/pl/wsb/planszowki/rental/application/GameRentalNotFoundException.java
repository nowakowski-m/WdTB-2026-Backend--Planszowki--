package pl.wsb.planszowki.rental.application;

import java.util.NoSuchElementException;

public class GameRentalNotFoundException extends NoSuchElementException {

    public GameRentalNotFoundException(Long id) {
        super("Nie ma wypożyczenia o id " + id);
    }
}
