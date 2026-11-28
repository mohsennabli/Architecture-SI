# Atelier Spring Data JPA – Keywords

Note : l'annotation JPQL existante dans `ReservationRepository` provient de l'atelier précédent et ne fait pas partie de ces scénarios.

| Scenario | Repository method | Keyword(s) | Service method | Endpoint |
|---|---|---|---|---|
| 1 | `findByMarqueIgnoreCase(String marque)` | By, IgnoreCase | `findByMarqueIgnoreCase(String marque)` | `GET /Vehicules/search/byMarque?marque=Renault` |
| 2 | `findByCategorie(CategorieVehicule categorie)` | By | `findByCategorie(CategorieVehicule categorie)` | `GET /Vehicules/search/byCategorie?categorie=SUV` |
| 3 | `findByStatut(StatutVehicule statut)` | By | `findByStatut(StatutVehicule statut)` | `GET /Vehicules/search/disponibles` |
| 4 | `findByVilleIgnoreCase(String ville)` | By, IgnoreCase | `findByVilleIgnoreCase(String ville)` | `GET /Agences/search/byVille?ville=Tunis` |
| 5 | `findByMarqueContainingIgnoreCase(String fragment)` | Containing, IgnoreCase | `findByMarqueContainingIgnoreCase(String fragment)` | `GET /Vehicules/search/byMarqueContains?fragment=Ren` |
| 6 | `findByModeleStartingWithIgnoreCase(String prefix)` | StartingWith, IgnoreCase | `findByModeleStartingWithIgnoreCase(String prefix)` | `GET /Vehicules/search/byModeleStartsWith?prefix=Cl` |
| 7 | `findByNomEndingWithIgnoreCase(String suffix)` | EndingWith, IgnoreCase | `findByNomEndingWithIgnoreCase(String suffix)` | `GET /Agences/search/byNomEndsWith?suffix=Tunis` |
| 8 | `findByTarifJournalierGreaterThan(BigDecimal seuil)` | GreaterThan | `findByTarifJournalierGreaterThan(BigDecimal seuil)` | `GET /Vehicules/search/tarifGreaterThan100` |
| 9 | `findByTarifJournalierLessThan(BigDecimal seuil)` | LessThan | `findByTarifJournalierLessThan(BigDecimal seuil)` | `GET /Vehicules/search/tarifLessThan50` |
| 10 | `findByTarifJournalierGreaterThanEqual(BigDecimal seuil)` | GreaterThanEqual | `findByTarifJournalierGreaterThanEqual(BigDecimal seuil)` | `GET /Vehicules/search/tarifGreaterThanEqual80` |
| 11 | `findByMarqueIgnoreCaseAndStatut(String marque, StatutVehicule statut)` | And, IgnoreCase | `findByMarqueIgnoreCaseAndStatut(String marque, StatutVehicule statut)` | `GET /Vehicules/search/byMarqueAndDisponible?marque=Renault` |
| 12 | `findByCategorieOrCategorie(CategorieVehicule c1, CategorieVehicule c2)` | Or | `findByCategorieOrCategorie(CategorieVehicule c1, CategorieVehicule c2)` | `GET /Vehicules/search/suvOrBerline` |
| 13 | `findByMarqueIgnoreCaseAndTarifJournalierLessThan(String marque, BigDecimal seuil)` | And, LessThan, IgnoreCase | `findByMarqueIgnoreCaseAndTarifJournalierLessThan(String marque, BigDecimal seuil)` | `GET /Vehicules/search/byMarqueAndTarifLessThan100?marque=Renault` |
| 14 | `findByDateDebutAfter(LocalDate date)` | After | `findByDateDebutAfter(LocalDate date)` | `GET /Reservations/search/dateDebutAfter?date=2026-01-01` |
| 15 | `findByDateFinBefore(LocalDate date)` | Before | `findByDateFinBefore(LocalDate date)` | `GET /Reservations/search/dateFinBefore?date=2026-03-01` |
| 16 | `findByDateFinBetween(LocalDate debut, LocalDate fin)` | Between | `findByDateFinBetween(LocalDate debut, LocalDate fin)` | `GET /Maintenances/search/dateFinBetween?debut=2026-01-01&fin=2026-03-31` |
| 17 | `findByStatutOrderByTarifJournalierAsc(StatutVehicule statut)` | OrderBy, Asc | `findByStatutOrderByTarifJournalierAsc(StatutVehicule statut)` | `GET /Vehicules/search/disponiblesByTarifAsc` |
| 18 | `findAllByOrderByTarifJournalierDesc()` | OrderBy, Desc | `findAllByOrderByTarifJournalierDesc()` | `GET /Vehicules/search/allByTarifDesc` |
