package pl.wsb.planszowki.rental.application;

public class GameNotAvailableException extends RuntimeException {

    public GameNotAvailableException(String gameName) {
        super("Gra " + gameName + " nie ma teraz wolnych egzemplarzy");
    }
}
