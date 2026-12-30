# Note sur la couche Contrôleur : Atelier 5

## A. Endpoints

| Contrôleur | Verbe et route | Service appelé | Succès | Erreurs |
|---|---|---|---|---|
| AgenceController | POST `/api/agences` | `IAgenceService.create` | 201 | 400 |
| AgenceController | GET `/api/agences` | `IAgenceService.findAll` | 200 | - |
| AgenceController | GET `/api/agences/{id}` | `IAgenceService.findById` | 200 | 400, 404 |
| AgenceController | PUT `/api/agences/{id}` | `IAgenceService.update` | 200 | 400, 404 |
| AgenceController | DELETE `/api/agences/{id}` | `IAgenceService.deleteById` | 204 | 400, 404, 409 |
| ClientController | POST `/api/clients` | `IClientService.create` | 201 | 400, 409 |
| ClientController | GET `/api/clients` | `IClientService.findAll` | 200 | - |
| ClientController | GET `/api/clients/{id}` | `IClientService.findById` | 200 | 400, 404 |
| ClientController | PUT `/api/clients/{id}` | `IClientService.update` | 200 | 400, 404, 409 |
| ClientController | DELETE `/api/clients/{id}` | `IClientService.deleteById` | 204 | 400, 404, 409 |
| ContratController | POST `/api/contrats` | `IContratService.create` | 201 | 400, 404, 409 |
| ContratController | GET `/api/contrats` | `IContratService.findAll` | 200 | - |
| ContratController | GET `/api/contrats/{id}` | `IContratService.findById` | 200 | 400, 404 |
| ContratController | PUT `/api/contrats/{id}` | `IContratService.update` | 200 | 400, 404, 409 |
| ContratController | POST `/api/contrats/affecter-reservation` | `IContratService.affecterContratAReservation` | 200 | 400, 404 |
| ContratController | DELETE `/api/contrats/{id}` | `IContratService.deleteById` | 204 | 400, 404 |
| EmployeController | POST `/api/employes` | `IEmployeService.create` | 201 | 400, 404, 409 |
| EmployeController | GET `/api/employes` | `IEmployeService.findAll` | 200 | - |
| EmployeController | GET `/api/employes/{id}` | `IEmployeService.findById` | 200 | 400, 404 |
| EmployeController | PUT `/api/employes/{id}` | `IEmployeService.update` | 200 | 400, 404, 409 |
| EmployeController | DELETE `/api/employes/{id}` | `IEmployeService.deleteById` | 204 | 400, 404 |
| EquipementController | POST `/api/equipements` | `IEquipementService.create` | 201 | 400 |
| EquipementController | GET `/api/equipements` | `IEquipementService.findAll` | 200 | - |
| EquipementController | GET `/api/equipements/{id}` | `IEquipementService.findById` | 200 | 400, 404 |
| EquipementController | PUT `/api/equipements/{id}` | `IEquipementService.update` | 200 | 400, 404 |
| EquipementController | DELETE `/api/equipements/{id}` | `IEquipementService.deleteById` | 204 | 400, 404 |
| MaintenanceController | POST `/api/maintenances` | `IMaintenanceService.create` | 201 | 400, 404 |
| MaintenanceController | GET `/api/maintenances` | `IMaintenanceService.findAll` | 200 | - |
| MaintenanceController | GET `/api/maintenances/{id}` | `IMaintenanceService.findById` | 200 | 400, 404 |
| MaintenanceController | PUT `/api/maintenances/{id}` | `IMaintenanceService.update` | 200 | 400, 404 |
| MaintenanceController | DELETE `/api/maintenances/{id}` | `IMaintenanceService.deleteById` | 204 | 400, 404 |
| PaiementController | GET `/api/paiements` | `IPaiementService.findAll` | 200 | - |
| PaiementController | GET `/api/paiements/{id}` | `IPaiementService.findById` | 200 | 400, 404 |
| RequeteController | GET `/api/requetes/contrats/client` | `IRequeteService.contratsParClient` | 200 | 400 |
| RequeteController | GET `/api/requetes/reservations/client-vehicule` | `IRequeteService.reservationsParClientVehiculeEtPeriode` | 200 | 400 |
| RequeteController | GET `/api/requetes/agences/contrat-superieur` | `IRequeteService.agencesAvecContratSuperieurA` | 200 | 400 |
| RequeteController | GET `/api/requetes/vehicules/disponibles` | `IRequeteService.vehiculesDisponibles` | 200 | 400 |
| RequeteController | GET `/api/requetes/agences/chiffre-affaires` | `IRequeteService.chiffreAffairesParAgence` | 200 | - |
| RequeteController | GET `/api/requetes/contrats/echeance` | `IRequeteService.contratsEcheanceSousHeures` | 200 | 400 |
| RequeteController | GET `/api/requetes/clients/top-reservations` | `IRequeteService.topCinqClientsParReservations` | 200 | - |
| ReservationController | POST `/api/reservations` | `IReservationService.create` | 201 | 400, 404 |
| ReservationController | GET `/api/reservations` | `IReservationService.findAll` | 200 | - |
| ReservationController | GET `/api/reservations/{id}` | `IReservationService.findById` | 200 | 400, 404 |
| ReservationController | PUT `/api/reservations/{id}` | `IReservationService.update` | 200 | 400, 404 |
| ReservationController | PUT `/api/reservations/{idReservation}/client` | `IReservationService.affecterReservationAClient` | 200 | 400, 404 |
| ReservationController | POST `/api/reservations/avec-contrat` | `IReservationService.creerReservationEtContratAssocie` | 201 | 400, 404 |
| ReservationController | DELETE `/api/reservations/{id}` | `IReservationService.deleteById` | 204 | 400, 404 |
| VehiculeController | POST `/api/vehicules` | `IVehiculeService.create` | 201 | 400, 404, 409 |
| VehiculeController | GET `/api/vehicules` | `IVehiculeService.findAll` | 200 | - |
| VehiculeController | GET `/api/vehicules/{id}` | `IVehiculeService.findById` | 200 | 400, 404 |
| VehiculeController | PUT `/api/vehicules/{id}` | `IVehiculeService.update` | 200 | 400, 404, 409 |
| VehiculeController | PUT `/api/vehicules/{idVehicule}/equipements/{idEquipement}` | `IVehiculeService.affecterVehiculeAEquipement` | 200 | 400, 404 |
| VehiculeController | POST `/api/vehicules/maintenance` | `IVehiculeService.affecterMaintenanceAvehicule` | 200 | 400, 404 |
| VehiculeController | DELETE `/api/vehicules/{id}` | `IVehiculeService.deleteById` | 204 | 400, 404, 409 |

## B. Annotations Jackson

- `Contrat.paiements` porte `@JsonManagedReference` et `Paiement.contrat` porte `@JsonBackReference`, car les paiements sont créés à l'intérieur de leur contrat.
- Les listes inverses (par exemple `Agence.vehicules` ou `Equipement.vehicules`) portent `@JsonIgnore`. Sans cela, Jackson passerait de l'agence au véhicule, puis du véhicule à l'agence, dans une boucle infinie.
- `@JsonBackReference` fonctionne en paire avec `@JsonManagedReference` : le champ n'est pas écrit dans le JSON, mais Jackson le remplit à la lecture avec l'objet parent. `@JsonIgnore` s'utilise seul : le champ est ignoré à l'écriture et à la lecture.
- Depuis l'Atelier 6, l'API reçoit et renvoie des DTO. Ces annotations restent sur les entités, mais les entités ne sont plus envoyées directement au client.

## C. Postman et Swagger

- **Postman** garde des requêtes prêtes à rejouer. On peut tester les cas de succès et d'erreur, par exemple `POST /api/paiements` qui donne 405.
- **Swagger** génère la documentation à partir du code (`@Tag`, `@Operation`, `@ApiResponse`). Elle est disponible sur http://localhost:8080/swagger-ui.html.

## D. Anomalies SonarQube for IDE

| Fichier et règle | Anomalie | Correction |
|---|---|---|
| `GlobalExceptionHandler.java`, ligne 34 : `java:S1612` | Une lambda qui appelle seulement `getField()` peut s'écrire plus simplement. | Remplacée par `FieldError::getField`. |
| `GlobalExceptionHandler.java`, ligne 46 : `java:S1612` | Une lambda qui appelle seulement `getMessage()` peut s'écrire plus simplement. | Remplacée par `ConstraintViolation::getMessage`. |

## E. Questions de compréhension

1. **Quel est le rôle du `DispatcherServlet` ?** Il reçoit toutes les requêtes HTTP. Il cherche la méthode du contrôleur qui correspond au verbe et à l'URL (`@RequestMapping`, `@GetMapping`...), l'appelle, puis le résultat est converti en JSON.
2. **Pourquoi `ContratController` dépend-il de `IContratService` ?** Le contrôleur connaît seulement l'interface, pas `ContratServiceImpl`. On peut changer l'implémentation ou la remplacer dans un test sans modifier le contrôleur.
3. **Pourquoi 201, 204, et 404 au lieu de 500 ?** 201 indique qu'une ressource a été créée. 204 indique que la suppression a réussi et qu'il n'y a rien à renvoyer. 404 indique que l'identifiant demandé n'existe pas : l'erreur vient de la requête, alors que 500 signale une panne du serveur.
4. **Pourquoi `PaiementController` a-t-il seulement des GET ?** Un paiement est créé avec son contrat, grâce à la cascade. L'API permet donc seulement de le consulter. `POST /api/paiements` reçoit 405 (méthode non autorisée).
5. **Quels sont les risques si on expose les entités ?** On peut avoir des boucles JSON, des erreurs de chargement LAZY, des données internes visibles, et un client peut modifier des champs non prévus. `Contrat.paiements` utilise `@JsonManagedReference` car les paiements font partie du contrat et doivent apparaître avec lui. `Agence.vehicules` utilise `@JsonIgnore` car on ne veut pas charger tous les véhicules quand on lit une agence.
