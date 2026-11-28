# Atelier JPQL – Relations et comptages

Les quatre méthodes ci-dessous utilisent toutes JPQL via `@Query` (cours JPQL). Les deux méthodes de comptage renvoient `List<Object[]>` au niveau repository ; le service convertit chaque ligne en DTO avant renvoi par le contrôleur.

| Requirement | JPQL query | Repository method | Service method | Endpoint |
|---|---|---|---|---|
| 1 | `SELECT v FROM Vehicule v WHERE v.agence.idAgence = :idAgence` | `List<Vehicule> getVehiculesByAgence(@Param("idAgence") Long idAgence)` | `List<VehiculeDTO> getVehiculesByAgence(Long idAgence)` | `GET /Vehicules/byAgence/{idAgence}` |
| 2 | `SELECT r FROM Reservation r WHERE r.client.idClient = :idClient` | `List<Reservation> getReservationsByClient(@Param("idClient") Long idClient)` | `List<ReservationDTO> getReservationsByClient(Long idClient)` | `GET /Reservations/byClient/{idClient}` |
| 3 | `SELECT a.idAgence, a.nom, COUNT(v) FROM Agence a LEFT JOIN a.vehicules v GROUP BY a.idAgence, a.nom ORDER BY a.idAgence` | `List<Object[]> countVehiculesByAgence()` | `List<AgenceVehiculeCountDTO> countVehiculesByAgence()` | `GET /Agences/countVehicules` |
| 4 | `SELECT c.idClient, c.nom, c.prenom, COUNT(r) FROM Client c LEFT JOIN c.reservations r GROUP BY c.idClient, c.nom, c.prenom ORDER BY c.idClient` | `List<Object[]> countReservationsByClient()` | `List<ClientReservationCountDTO> countReservationsByClient()` | `GET /Clients/countReservations` |

DTO de comptage : `AgenceVehiculeCountDTO(idAgence, nomAgence, nbVehicules)` et `ClientReservationCountDTO(idClient, nom, prenom, nbReservations)`. Les comptages `COUNT(...)` sont convertis avec `((Number) row[n]).longValue()`.
