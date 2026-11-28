package tn.esprit.autoloccce17.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import tn.esprit.autoloccce17.DTO.ReservationDetailDTO;
import tn.esprit.autoloccce17.Entities.Reservation;

import java.time.LocalDate;
import java.util.List;
@Repository
public interface ReservationRepository extends JpaRepository<Reservation,Long> {

    // DTO construit directement en JPQL : Réservation + Client + Véhicule en une seule requête
    @Query("SELECT new tn.esprit.autoloccce17.DTO.ReservationDetailDTO(r.idReservation, r.dateDebut, r.dateFin, c.nom, c.prenom, v.immatriculation, r.statut) "
            + "FROM Reservation r JOIN r.client c JOIN r.vehicule v")
    List<ReservationDetailDTO> findReservationDetails();

    // Scénario 14 : After
    List<Reservation> findByDateDebutAfter(LocalDate date);

    // Scénario 15 : Before
    List<Reservation> findByDateFinBefore(LocalDate date);

    // Exigence 2 : réservations effectuées par un client donné (JPQL, paramètre nommé)
    @Query("SELECT r FROM Reservation r WHERE r.client.idClient = :idClient")
    List<Reservation> getReservationsByClient(@Param("idClient") Long idClient);
}
