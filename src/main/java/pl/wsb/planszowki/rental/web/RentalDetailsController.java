package pl.wsb.planszowki.rental.web;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import pl.wsb.planszowki.rental.application.RentalDetailsService;
import pl.wsb.planszowki.rental.dto.GameRentalDetailsDTO;
import pl.wsb.planszowki.rental.dto.GameRevenueDTO;

import java.util.List;

@RestController
@RequestMapping("/api/rentals")
public class RentalDetailsController {

    private final RentalDetailsService service;

    public RentalDetailsController(RentalDetailsService service) {
        this.service = service;
    }

    // GET /api/rentals/7: jedno wypożyczenie
    @GetMapping("/{id}")
    public GameRentalDetailsDTO byId(@PathVariable Long id) {
        return service.byId(id);
    }

    // GET /api/rentals/revenue: raport z P3
    @GetMapping("/revenue")
    public List<GameRevenueDTO> revenue() {
        return service.revenueByGame();
    }
}
