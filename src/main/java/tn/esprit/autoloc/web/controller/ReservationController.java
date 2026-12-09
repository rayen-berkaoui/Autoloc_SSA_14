package tn.esprit.autoloc.web.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.domain.Reservation;
import tn.esprit.autoloc.service.IReservationService;
import tn.esprit.autoloc.web.dto.ReservationResponseDto;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/reservations")
@RequiredArgsConstructor
public class ReservationController {

    private final IReservationService reservationService;

    @PostMapping
    public ResponseEntity<Reservation> create(@RequestBody Reservation reservation) {
        return ResponseEntity.status(HttpStatus.CREATED).body(reservationService.create(reservation));
    }

    // GET /api/reservations : toutes les réservations (DTO)
    @GetMapping
    public List<ReservationResponseDto> findAll() {
        return reservationService.getAllReservationsDto();
    }

    @GetMapping("/{id}")
    public Reservation findById(@PathVariable Long id) {
        return reservationService.findById(id);
    }

    @PutMapping("/{id}")
    public Reservation update(@PathVariable Long id, @RequestBody Reservation reservation) {
        return reservationService.update(id, reservation);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        reservationService.delete(id);
        return ResponseEntity.noContent().build();
    }

    // 14. GET /api/reservations/date-debut-apres?date=2026-01-01
    @GetMapping("/date-debut-apres")
    public List<Reservation> findByDateDebutApres(@RequestParam LocalDate date) {
        return reservationService.findByDateDebutApres(date);
    }

    // 15. GET /api/reservations/date-fin-avant?date=2026-01-01
    @GetMapping("/date-fin-avant")
    public List<Reservation> findByDateFinAvant(@RequestParam LocalDate date) {
        return reservationService.findByDateFinAvant(date);
    }

    // GET /api/reservations/client/{idClient} : réservations d'un client (DTO)
    @GetMapping("/client/{idClient}")
    public List<ReservationResponseDto> getReservationsByClient(@PathVariable Long idClient) {
        return reservationService.getReservationsDtoByClient(idClient);
    }

    // JPQL : GET /api/reservations/count-par-client  ->  [[idClient, nom, nombre], ...]
    @GetMapping("/count-par-client")
    public List<Object[]> countReservationsByClient() {
        return reservationService.countReservationsByClient();
    }
}
