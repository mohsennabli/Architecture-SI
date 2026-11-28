package tn.esprit.autoloccce17.Controllers;

import lombok.AllArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloccce17.DTO.ReservationDetailDTO;
import tn.esprit.autoloccce17.DTO.ReservationDTO;
import tn.esprit.autoloccce17.Entities.Reservation;
import tn.esprit.autoloccce17.Services.IReservationService;

import java.time.LocalDate;
import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/Reservations")
public class ReservationController {

    private IReservationService reservationService;

    @PostMapping("/createReservation")
    public ReservationDTO createReservation(@RequestBody Reservation reservation) {
        return reservationService.CreateReservation(reservation);
    }

    @PutMapping("/updateReservation")
    public ReservationDTO updateReservation(@RequestBody Reservation reservation) {
        return reservationService.UpdateReservation(reservation);
    }

    @DeleteMapping("/deleteReservation")
    public void deleteReservation(@RequestBody Reservation reservation) {
        reservationService.DeleteReservation(reservation);
    }

    @GetMapping("/allReservations")
    public List<ReservationDTO> findAllReservations() {
        return reservationService.findAllReservations();
    }

    // Nouvel endpoint : projection JPQL construisant le DTO directement en requête
    @GetMapping("/detailReservations")
    public List<ReservationDetailDTO> findReservationDetails() {
        return reservationService.findReservationDetails();
    }

    // Scénario 14 : After
    @GetMapping("/search/dateDebutAfter")
    public List<ReservationDTO> findByDateDebutAfter(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return reservationService.findByDateDebutAfter(date);
    }

    // Scénario 15 : Before
    @GetMapping("/search/dateFinBefore")
    public List<ReservationDTO> findByDateFinBefore(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return reservationService.findByDateFinBefore(date);
    }

    // Exigence 2 : réservations effectuées par un client donné
    @GetMapping("/byClient/{idClient}")
    public List<ReservationDTO> getReservationsByClient(@PathVariable Long idClient) {
        return reservationService.getReservationsByClient(idClient);
    }
}
