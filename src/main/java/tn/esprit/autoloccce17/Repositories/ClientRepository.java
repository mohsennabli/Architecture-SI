package tn.esprit.autoloccce17.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import tn.esprit.autoloccce17.Entities.Client;

import java.util.List;
@Repository
public interface ClientRepository  extends JpaRepository<Client, Long> {

    // Exigence 4 : nombre de réservations par client, y compris ceux sans réservation
    @Query("SELECT c.idClient, c.nom, c.prenom, COUNT(r) FROM Client c LEFT JOIN c.reservations r "
            + "GROUP BY c.idClient, c.nom, c.prenom ORDER BY c.idClient")
    List<Object[]> countReservationsByClient();

}
