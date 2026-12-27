package pl.wsb.planszowki.rental.application;

import java.util.NoSuchElementException;

public class BoardGameNotFoundException extends NoSuchElementException {

    public BoardGameNotFoundException(Long id) {
        super("Nie ma gry o id " + id);
    }
}
