package pl.wsb.planszowki.rental.application;

import java.util.NoSuchElementException;

public class CustomerNotFoundException extends NoSuchElementException {

    public CustomerNotFoundException(Long id) {
        super("Nie ma klienta o id " + id);
    }
}
