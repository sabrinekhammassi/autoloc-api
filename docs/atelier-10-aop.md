# Atelier 10 — Spring AOP

L'aspect `ServiceLoggingAspect` intercepte les méthodes publiques des classes `*ServiceImpl` dans le package `tn.esprit.autoloc.service` et écrit les événements dans les logs Spring Boot. Il ne journalise pas les arguments ni les données retournées.

Les conseils appliqués sont :

- `@Before` : début de l'appel au service.
- `@Around` : mesure et journalise la durée d'exécution, même si la méthode échoue.
- `@AfterReturning` : confirme le retour normal de la méthode.
- `@AfterThrowing` : signale une exception levée par la méthode.
- `@After` : journalise la fin de l'appel, quel que soit son résultat.

La configuration d'activation est dans [AopConfiguration.java](../src/main/java/tn/esprit/autoloc/config/AopConfiguration.java). L'aspect et son pointcut sont dans [ServiceLoggingAspect.java](../src/main/java/tn/esprit/autoloc/aspect/ServiceLoggingAspect.java).

Un extrait observé des logs, avec un appel réussi et un appel en erreur, est joint dans [aop-logs.txt](captures/atelier-10-aop/aop-logs.txt).

La [capture illustrée des logs](captures/atelier-10-aop/aop-logs.png) reprend ces messages observés pendant la vérification locale sur H2 mémoire; le fichier texte conserve l'extrait brut.

## Vérification dans les logs

1. Démarrer l'application avec `.\mvnw.cmd spring-boot:run` après avoir configuré la connexion MySQL.
2. Appeler `GET /api/vehicules` depuis Swagger ou Postman : les logs affichent `@Before`, `@Around`, `@AfterReturning` et `@After`.
3. Appeler `GET /api/vehicules/-1` : le service lève une exception de ressource introuvable; les logs affichent aussi `@AfterThrowing`.

Les messages utilisent le niveau `INFO` pour le déroulement normal et `WARN` pour les exceptions. Exemple :

```text
[AOP @Before] Début de VehiculeServiceImpl.findAll()
[AOP @Around] Durée de VehiculeServiceImpl.findAll() : 14 ms
[AOP @AfterReturning] VehiculeServiceImpl.findAll() terminé avec succès
[AOP @After] Fin de l'appel à VehiculeServiceImpl.findAll()
```
