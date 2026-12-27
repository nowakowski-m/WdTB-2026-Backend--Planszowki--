package pl.wsb.planszowki.rental.web;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import pl.wsb.planszowki.rental.application.GameRentalService;
import pl.wsb.planszowki.rental.dto.GameRentalSummaryDTO;
import pl.wsb.planszowki.rental.dto.NewGameRentalRequestDTO;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/rentals")
public class GameRentalController {

    private final GameRentalService service;

    public GameRentalController(GameRentalService service) {
        this.service = service;
    }

    // GET /api/rentals: lista wypożyczeń
    @GetMapping
    public List<GameRentalSummaryDTO> all() {
        return service.all();
    }

    // POST /api/rentals: nowe wypożyczenie, odpowiedź 201 z adresem w Location
    @PostMapping
    public ResponseEntity<GameRentalSummaryDTO> add(@Valid @RequestBody NewGameRentalRequestDTO request) {
        GameRentalSummaryDTO saved = service.add(request);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}").buildAndExpand(saved.getId()).toUri();
        return ResponseEntity.created(location).body(saved);
    }
}
