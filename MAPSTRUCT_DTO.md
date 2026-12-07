# Mise en pratique MapStruct : DTO et mappers

## Ce qui a changé

L'API n'expose plus aucune entité JPA : les contrôleurs reçoivent des **DTO d'entrée** et renvoient des **DTO de sortie**.

```
tn.esprit.autoloc
├── domain        entités JPA (inchangées)
├── dto           18 DTO : XxxDTO (sortie) + XxxRequestDTO (entrée POST/PUT)
├── mapper        MapStructConfig, EntityMapper<E, D, C>, 9 mappers MapStruct
├── repository    inchangé
├── service       CrudService<D, C>, AbstractCrudService<E, D, C>, services par entité
└── web           AbstractCrudController<D, C>, contrôleurs par entité
```

## Principes appliqués

| Technique MapStruct | Où |
|---|---|
| Mapping automatique des champs de même nom | tous les mappers |
| Aplatir une relation (`source = "agence.nom"`) | Employe, Vehicule, Maintenance, Paiement, Reservation |
| Relation imbriquée (`reservation.vehicule.immatriculation`) | ContratMapper |
| Reformater une date (`dateFormat = "dd/MM/yyyy"`) | ClientMapper (`dateInscription`) |
| Expression Java (`nomClient` = prénom + nom) | ContratMapper, ReservationMapper |
| Réutiliser un autre mapper (`uses`) | VehiculeMapper utilise EquipementMapper |
| Ignorer des champs (`ignore = true`) | id et relations dans `toEntity` / `updateEntity` |
| Mise à jour d'une entité existante (`@MappingTarget`) | `updateEntity` de chaque mapper |
| Configuration commune (`@MapperConfig`) | MapStructConfig |

Champs volontairement **non exposés** : le numéro de permis du client, les collections (employés d'une agence, réservations d'un client, etc.), ce qui évite aussi les boucles JSON infinies.

## Rôle de chaque couche

- **Mapper** : conversion pure entité <-> DTO, sans accès à la base.
- **Service** : transforme les identifiants reçus (`idAgence`, `idVehicule`, `idClient`...) en entités via les repositories (`completerEntite`), applique les règles métier (`avantEnregistrement`), et fait le mapping **dans une transaction** (`@Transactional`), nécessaire car `open-in-view=false` et les relations sont en LAZY.
- **Contrôleur** : ne manipule que des DTO.

## Vérifier

1. `mvn clean compile`
2. Ouvrir `target/generated-sources/annotations/tn/esprit/autoloc/mapper/` : les classes `XxxMapperImpl` y sont générées.
3. Tester dans Swagger : `http://localhost:8081/swagger-ui.html`.

Exemple de POST `/api/reservations` :

```json
{
  "dateDebut": "2026-12-10",
  "dateFin": "2026-12-15",
  "statut": "EN_ATTENTE",
  "idVehicule": 1,
  "idClient": 1
}
```

Réponse :

```json
{
  "idReservation": 1,
  "dateDebut": "2026-12-10",
  "dateFin": "2026-12-15",
  "statut": "EN_ATTENTE",
  "idVehicule": 1,
  "immatriculationVehicule": "123 TU 4567",
  "idClient": 1,
  "nomClient": "Ali Ben Salah"
}
```

Note : un PUT ne remplace pas un champ envoyé à `null` (stratégie `IGNORE` dans MapStructConfig).
