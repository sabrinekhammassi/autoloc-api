# Note sur la couche Service — Atelier 4

## A. Modes d’injection comparés

| Mode | Champ final | Dépendance visible | Utilisable avec `new` sans dépendance nulle | SonarQube |
|---|---|---|---|---|
| Constructeur (`@RequiredArgsConstructor`) | Oui | Oui, dans le constructeur généré | Oui, si le repository est fourni | Recommandé |
| Attribut (`@Autowired`) | Non | Non | Non, champ nul hors conteneur | S6813 |

Les services utilisent des champs `final` et une injection par constructeur générée par Lombok. Ils n’ont aucun état propre à une requête.

## B. Services

| Service | Dépendance | Mode | Justification |
|---|---|---|---|
| AgenceServiceImpl | IAgenceRepository | Constructeur | Dépendance obligatoire typée par interface |
| ClientServiceImpl | IClientRepository | Constructeur | Dépendance obligatoire typée par interface |
| EmployeServiceImpl | IEmployeRepository | Constructeur | Dépendance obligatoire typée par interface |
| VehiculeServiceImpl | IVehiculeRepository, IEquipementRepository, IMaintenanceRepository, VehiculeMapper | Constructeur | Dépendance obligatoire typée par interface |
| EquipementServiceImpl | IEquipementRepository | Constructeur | Dépendance obligatoire typée par interface |
| ReservationServiceImpl | IReservationRepository, IClientRepository, IVehiculeRepository, IContratRepository, ContratMapper, ReservationMapper | Constructeur | Dépendance obligatoire typée par interface |
| ContratServiceImpl | IContratRepository, IReservationRepository, ContratMapper | Constructeur | Dépendance obligatoire typée par interface |
| PaiementServiceImpl | IPaiementRepository | Constructeur | Lecture seule ; les paiements sont gérés par le contrat |
| MaintenanceServiceImpl | IMaintenanceRepository | Constructeur | Dépendance obligatoire typée par interface |

## C. Messages d’erreur Spring

1. `NoSuchBeanDefinitionException` pour `IContratService` : `ContratServiceImpl` peut ne pas porter `@Service`, ou se trouver hors du package scanné. Ajouter l’annotation et conserver la classe sous `tn.esprit.autoloc`.
2. `NoUniqueBeanDefinitionException` : ajouter `@Primary` sur l’implémentation par défaut, ou `@Qualifier("emailNotificateur")` sur le paramètre concerné du constructeur.
3. Cycle entre `ClientServiceImpl` et `ReservationServiceImpl` : chaque constructeur exige l’autre bean avant de pouvoir créer le premier. Extraire le traitement partagé dans un troisième service, puis faire dépendre les deux services de cette abstraction.

## D. Anomalies SonarQube for IDE

### Anomalies relevées par l'analyse du 30/12/2026

| Règle | Explication | Correction apportée |
|---|---|---|
| `java:S1192` | « Reservation » est répété 4 fois dans `ReservationServiceImpl`. Si le texte change, il faut le modifier partout et on peut en oublier un. | Ajout de la constante `RESERVATION`. |
| `java:S1192` | « Vehicule » est répété 4 fois dans `VehiculeServiceImpl`. Si le texte change, il faut le modifier partout et on peut en oublier un. | Ajout de la constante `VEHICULE`. |
| `java:S1192` | « Equipement » est répété 3 fois dans `EquipementServiceImpl`. Si le texte change, il faut le modifier partout et on peut en oublier un. | Ajout de la constante `EQUIPEMENT`. |

### Expériences dans ContratServiceImpl (30/12/2026)

| Règle | Explication | Correction apportée |
|---|---|---|
| `java:S6813` | Avec `@Autowired` directement sur le champ, SonarQube demande une injection par constructeur. La dépendance est cachée et le champ ne peut pas être `final`. | Code d'origine remis, avec `@RequiredArgsConstructor` et un champ `final`. |
| `java:S112` | Avec `throw new RuntimeException(...)` dans `findById`, SonarQube demande une exception précise. Une exception générique ne dit pas ce qui manque. | Code d'origine remis, avec `ResourceNotFoundException`. |

S112 apparaît avec un `throw` direct, mais pas quand l'exception est créée dans `orElseThrow(...)`.

### Cas étudiés dans l'atelier (non relevés par cette analyse)

| Règle/anomalie | Explication | Correction apportée |
|---|---|---|
| S4684 | Les endpoints de création/mise à jour recevaient directement des entités persistantes. | Ajout de DTO de requête et conversion explicite avec `toEntity()` dans la couche web. |
| Garde métier | `save` avec un identifiant préexistant peut faire un merge au lieu d’une création. | Chaque méthode `create` refuse un identifiant non nul. |

L'analyse de `src/main/java` du 30/12/2026 a relevé 13 anomalies. Les 3 anomalies S1192 et les 2 anomalies S1612 sont corrigées. Les anomalies S2629 (logs) et S8688 (fuseau horaire) ne le sont pas.

## E. Questions de compréhension

1. Spring crée `ContratServiceImpl` pendant l’initialisation du contexte à partir du constructeur Lombok généré et lui fournit le proxy de `IContratRepository`.
2. Le contrôleur dépend de `IContratService` pour rester découplé de l’implémentation et faciliter son remplacement ou son test.
3. Un singleton sert plusieurs threads. Un attribut modifiable tel qu’un « contrat courant » pourrait être écrasé entre deux requêtes et retourner le contrat d’un autre utilisateur.
4. `update` charge l’entité gérée puis recopie les champs autorisés. Cela évite l’écrasement de champs omis, de l’identifiant et de collections avec `orphanRemoval`.
5. `@Component` marque une classe détectable par scan ; `@Bean` déclare explicitement le résultat d’une méthode de configuration. `@Primary` choisit le bean par défaut ; `@Qualifier` sélectionne un bean à un point d’injection précis. `IPaiementService` est en lecture seule car création, modification et suppression passent par le contrat et sa cascade de paiements.
