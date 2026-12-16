# Requêtes métier AutoLoc

Les sept opérations sont regroupées sous `/api/requetes` et documentées dans Swagger (`/swagger-ui/index.html`). Les trois premières sont des requêtes dérivées Spring Data JPA; les quatre suivantes utilisent `@Query` en JPQL.

## Requêtes dérivées

| Besoin | Méthode du dépôt | Endpoint |
| --- | --- | --- |
| Contrats par nom et prénom du client (sans tenir compte de la casse) | `findAllByReservation_Client_NomIgnoreCaseAndReservation_Client_PrenomIgnoreCase` | `GET /api/requetes/contrats/client?nom=Ben%20Ali&prenom=Sami` |
| Réservations d'un client et d'un véhicule, date de fin dans l'intervalle, tri décroissant | `findAllByClient_IdClientAndVehicule_IdVehiculeAndDateFinBetweenOrderByDateFinDesc` | `GET /api/requetes/reservations/client-vehicule?clientId=1&vehiculeId=1&dateDebut=2026-12-01&dateFin=2026-12-31` |
| Agences avec au moins un contrat strictement supérieur au montant | `findDistinctByVehicules_Reservations_Contrat_MontantTotalGreaterThan` | `GET /api/requetes/agences/contrat-superieur?montant=500` |

## Requêtes JPQL

| Besoin | Endpoint |
| --- | --- |
| Véhicules disponibles d'une ville et d'une catégorie, sans réservation non annulée chevauchante | `GET /api/requetes/vehicules/disponibles?ville=Tunis&categorie=CITADINE&dateDebut=2026-12-20&dateFin=2026-12-23` |
| Chiffre d'affaires (somme des contrats) par agence | `GET /api/requetes/agences/chiffre-affaires` |
| Contrats arrivant à échéance sous N heures | `GET /api/requetes/contrats/echeance?heures=24` |
| Top 5 des clients par nombre de réservations | `GET /api/requetes/clients/top-reservations` |

Les dates de réservation du modèle sont des `LocalDate`. Pour l'échéance, `dateFin` désigne le dernier jour de location; le contrat arrive donc à échéance à minuit au début du jour suivant. La fenêtre en heures est calculée à partir de l'heure courante, puis comparée aux dates d'échéance à cette précision journalière.

Pour les véhicules disponibles, une réservation `ANNULEE` ne bloque pas le véhicule. Les autres statuts bloquent une période si les intervalles de dates se touchent ou se chevauchent.

## Postman et captures

Importer `postman/Requêtes métier AutoLoc.postman_collection.json`. Ajuster les variables de collection (`clientId`, `vehiculeId`, période, ville et nom/prénom) selon les données disponibles, puis envoyer les sept requêtes. La collection CRUD existante peut servir à créer le client, les réservations et les contrats de démonstration avant l'exécution.

Les captures d'exécution Swagger sont enregistrées dans `docs/captures/requetes-metier/` :

- [Contrats par client](captures/requetes-metier/01-contrats-client.png)
- [Réservations triées par date de fin décroissante](captures/requetes-metier/02-reservations-ordre-decroissant.png)
- [Agences avec contrat supérieur au seuil](captures/requetes-metier/03-agences-contrat-superieur.png)
- [Véhicule disponible](captures/requetes-metier/04-vehicule-disponible.png)
- [Véhicule exclu pour chevauchement](captures/requetes-metier/04b-chevauchement-exclu.png)
- [Chiffre d'affaires par agence](captures/requetes-metier/05-chiffre-affaires.png)
- [Contrats à échéance sous 48 heures](captures/requetes-metier/06-echeance-48h.png)
- [Top 5 des clients](captures/requetes-metier/07-top-5-clients.png)
