# Ateliers Keywords et JPQL

Base URL : `http://localhost:8081` (Swagger : `/swagger-ui.html`).
Toutes les réponses sont des DTO (MapStruct, atelier 8). Les dates sont au format `yyyy-MM-dd`.

## Atelier Keywords (méthodes dérivées Spring Data JPA, aucune requête écrite)

| N° | Entité | Attribut(s) | Keyword(s) | Méthode du Repository | Endpoint (GET) |
|---|---|---|---|---|---|
| 1 | Vehicule | marque | (égalité) | `findByMarque(String)` | `/api/vehicules/recherche/marque?marque=Kia` |
| 2 | Vehicule | categorie | (égalité) | `findByCategorie(CategorieVehicule)` | `/api/vehicules/recherche/categorie?categorie=SUV` |
| 3 | Vehicule | statut | (égalité) | `findByStatut(StatutVehicule)` | `/api/vehicules/recherche/statut?statut=DISPONIBLE` |
| 4 | Agence | ville | IgnoreCase | `findByVilleIgnoreCase(String)` | `/api/agences/recherche/ville?ville=Tunis` |
| 5 | Vehicule | marque | Containing, IgnoreCase | `findByMarqueContainingIgnoreCase(String)` | `/api/vehicules/recherche/marque-contient?chaine=yo` |
| 6 | Vehicule | modele | StartingWith, IgnoreCase | `findByModeleStartingWithIgnoreCase(String)` | `/api/vehicules/recherche/modele-commence?prefixe=Cl` |
| 7 | Agence | nom | EndingWith, IgnoreCase | `findByNomEndingWithIgnoreCase(String)` | `/api/agences/recherche/nom-termine?suffixe=Centre` |
| 8 | Vehicule | tarifJournalier | GreaterThan | `findByTarifJournalierGreaterThan(BigDecimal)` | `/api/vehicules/recherche/tarif-superieur?seuil=100` |
| 9 | Vehicule | tarifJournalier | LessThan | `findByTarifJournalierLessThan(BigDecimal)` | `/api/vehicules/recherche/tarif-inferieur?seuil=50` |
| 10 | Vehicule | tarifJournalier | GreaterThanEqual | `findByTarifJournalierGreaterThanEqual(BigDecimal)` | `/api/vehicules/recherche/tarif-minimum?seuil=80` |
| 11 | Vehicule | marque, statut | And | `findByMarqueAndStatut(String, StatutVehicule)` | `/api/vehicules/recherche/marque-disponible?marque=Kia` |
| 12 | Vehicule | categorie | Or | `findByCategorieOrCategorie(CategorieVehicule, CategorieVehicule)` | `/api/vehicules/recherche/deux-categories` (SUV et BERLINE par défaut) |
| 13 | Vehicule | marque, tarifJournalier | And, LessThan | `findByMarqueAndTarifJournalierLessThan(String, BigDecimal)` | `/api/vehicules/recherche/marque-tarif-inferieur?marque=Kia&seuil=100` |
| 14 | Reservation | dateDebut | After | `findByDateDebutAfter(LocalDate)` | `/api/reservations/recherche/debut-apres?date=2026-01-01` |
| 15 | Reservation | dateFin | Before | `findByDateFinBefore(LocalDate)` | `/api/reservations/recherche/fin-avant?date=2026-12-31` |
| 16 | Maintenance | dateFin | Between | `findByDateFinBetween(LocalDate, LocalDate)` | `/api/maintenances/recherche/fin-entre?debut=2026-01-01&fin=2026-12-31` |
| 17 | Vehicule | statut, tarifJournalier | OrderBy…Asc | `findByStatutOrderByTarifJournalierAsc(StatutVehicule)` | `/api/vehicules/tri/disponibles-tarif-croissant` |
| 18 | Vehicule | tarifJournalier | OrderBy…Desc | `findAllByOrderByTarifJournalierDesc()` | `/api/vehicules/tri/tarif-decroissant` |

Les seuils 100, 50 et 80 DT sont les valeurs par défaut des paramètres : on peut les changer dans l'URL.

## Atelier JPQL

| Besoin | Méthode du Repository | Endpoint (GET) |
|---|---|---|
| Véhicules d'une agence | `VehiculeRepository.getVehiculesByAgence(Long)` | `/api/vehicules/agence/{idAgence}` |
| Réservations d'un client | `ReservationRepository.getReservationsByClient(Long)` | `/api/reservations/client/{idClient}` |
| Nombre de véhicules par agence | `VehiculeRepository.countVehiculesByAgence()` | `/api/vehicules/statistiques/par-agence` |
| Nombre de réservations par client | `ReservationRepository.countReservationsByClient()` | `/api/reservations/statistiques/par-client` |

Requêtes :

```sql
SELECT v FROM Vehicule v WHERE v.agence.idAgence = :idAgence

SELECT r FROM Reservation r WHERE r.client.idClient = :idClient

SELECT a.idAgence, a.nom, COUNT(v) FROM Agence a LEFT JOIN a.vehicules v
GROUP BY a.idAgence, a.nom ORDER BY COUNT(v) DESC

SELECT c.idClient, c.nom, c.prenom, COUNT(r) FROM Client c LEFT JOIN c.reservations r
GROUP BY c.idClient, c.nom, c.prenom ORDER BY COUNT(r) DESC
```

Remarques :
- Les comptages utilisent `LEFT JOIN` pour qu'une agence sans véhicule, ou un client sans réservation, apparaisse avec 0.
- Le repository renvoie `List<Object[]>` comme demandé. Le service convertit chaque ligne en `StatistiqueDTO { id, libelle, nombre }` pour obtenir un JSON lisible.
- Les deux recherches par identifiant renvoient 404 si l'agence ou le client n'existe pas, plutôt qu'une liste vide.

Exemple de réponse de `/api/vehicules/statistiques/par-agence` :

```json
[
  { "id": 1, "libelle": "AutoLoc Tunis Centre", "nombre": 3 },
  { "id": 2, "libelle": "AutoLoc Sousse", "nombre": 0 }
]
```
