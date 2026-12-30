# Collection Postman AutoLoc - Atelier 6

## Import

1. Dans Postman, choisis Import.
2. Importe le fichier AutoLoc API - Atelier 6.postman_collection.json.
3. Importe le fichier AutoLoc Local (8080).postman_environment.json.
4. Sélectionne l'environnement AutoLoc Local (8080) en haut à droite.

## Démarrage

Avec MySQL démarré et la configuration locale fournie, lance depuis la racine du projet :

    .\mvnw.cmd -DskipTests spring-boot:run

L'API écoute sur http://localhost:8080. La configuration phpMyAdmin fournie utilise root, un mot de passe vide et 127.0.0.1.

## Parcours conseillé

1. Commence par les requêtes GET pour consulter les IDs présents.
2. Crée un client avant une réservation.
3. Vérifie agenceId et vehiculeId avant de créer un véhicule ou un employé.
4. Crée une réservation avant son contrat. Les paiements sont créés avec le contrat (« Créer un contrat avec ses paiements ») ; l'API des paiements est en lecture seule.
5. Si un ID diffère de 1, remplace la variable correspondante dans l'environnement avec l'ID reçu.

Les valeurs {{$timestamp}} rendent uniques les e-mails, numéros de permis et immatriculations lors des créations répétées.

## Captures conseillées

- GET /api/agences ou GET /api/vehicules : réponse DTO avec 200 OK.
- Validation - e-mail invalide (400) : erreur détaillée dans fieldErrors.
- Agence inexistante (404) : réponse du gestionnaire centralisé.

## Requêtes métier

Importe aussi `Requêtes métier AutoLoc.postman_collection.json` pour lancer les trois recherches Spring Data et les quatre requêtes JPQL sous `/api/requetes`. Ajuste les variables de collection aux IDs et aux dates présents dans ta base. Les captures Swagger et le détail des paramètres sont dans `docs/requetes-metier.md`.
