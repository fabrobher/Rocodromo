# Rocódromo

[Español](README.md) · [English](README.en.md)

Rocódromo est l’adaptation web du jeu de société d’escalade. De 2 à 4 joueurs s’affrontent pour grimper le plus haut possible sur un mur modulaire de trois niveaux. À chaque tour, ils peuvent préparer leur équipement ou escalader, en gérant les cordes et les mousquetons pour atteindre de nouvelles prises.

Projet universitaire du groupe 1 de Diseño y Pruebas I (DP1), Université de Séville, année universitaire 2024–2025.

## Fonctionnalités

| Domaine | Ce que vous pouvez faire |
| --- | --- |
| Compte et profil | Vous inscrire, vous connecter ou vous déconnecter, et modifier les informations de votre profil. |
| Parties multijoueur | Consulter la liste des parties, en créer une publique ou privée, et rejoindre une partie existante. Les parties privées nécessitent un code d’accès. |
| Salle d’attente | Voir les participants, copier le code de la partie et vous déclarer prêt. La partie commence après un compte à rebours lorsque tout le monde est prêt et qu’il y a au moins deux joueurs. |
| Plateau interactif | Sélectionner une prise pour déplacer votre grimpeur et consulter le tour actuel, la position des participants et leur équipement. L’application valide les mouvements et gère le changement de tour. |
| Cordes et mousquetons | Consulter la réserve par couleur, gérer votre inventaire et utiliser des mousquetons pour obtenir des cordes plus longues. |
| Fin de partie | Atteindre le troisième niveau pour ouvrir la manche finale. Lorsque tout le monde a joué le même nombre de tours, l’application indique qui est arrivé le plus haut et gère les égalités. |
| Administration | Créer, modifier et supprimer des utilisateurs depuis **Users**, et modifier ou supprimer des parties depuis **Matches**. |

## Comment jouer

1. Créez un compte depuis **Register** ou connectez-vous depuis **Login**.
2. Ouvrez **Matches** et sélectionnez **Create match** pour créer une partie ou **Join** pour rejoindre une partie existante. Si elle est privée, partagez ou saisissez le code d’accès demandé par l’application.
3. Dans la salle d’attente, appuyez sur **Ready** lorsque vous êtes prêts. Le plateau s’ouvre à la fin du compte à rebours.
4. À votre tour, choisissez entre préparer votre équipement et escalader. Vous pouvez effectuer jusqu’à trois déplacements valides. Le premier déplacement depuis la ligne de départ vers une prise libre située à une hauteur de 15 mètres ou moins ne nécessite pas de corde. Pour les déplacements suivants, vous devez utiliser une corde de la couleur de la prise et d’une longueur suffisante. La corde retourne à la réserve après utilisation. Après un déplacement valide, appuyez sur **End turn** pour terminer votre tour plus tôt. Le tour se termine automatiquement après le troisième déplacement valide ou quand vous n’avez plus de corde.
5. Si vous atteignez une prise du troisième niveau, vous pouvez appuyer sur **To stick** pour commencer la manche finale.

## Installation locale

Vous avez besoin de **JDK 17** et de **Node.js avec npm**. Le projet utilise Node.js 18 comme version de référence.

1. Depuis la racine du dépôt, démarrez le backend dans un terminal PowerShell.

   ```powershell
   .\mvnw.cmd spring-boot:run
   ```

   Sous Windows, `JAVA_HOME` doit pointer vers JDK 17. Sous macOS ou Linux, exécutez `sh ./mvnw spring-boot:run`.

2. Ouvrez un autre terminal à la racine et démarrez le frontend.

   ```powershell
   cd frontend
   npm.cmd install
   npm.cmd start
   ```

   Sous macOS ou Linux, utilisez `npm install` et `npm start` depuis `frontend/`.

3. Ouvrez l’[application web](http://localhost:3000). Pendant le développement, React redirige les requêtes de l’API vers le backend sur le port `8080`. La configuration locale utilise une base H2 en mémoire : les comptes et les parties créés pendant la session sont donc perdus au redémarrage du backend.

## Technologies et documentation

- **Frontend.** React 18 avec React Router et Bootstrap. [Code du frontend](frontend/src/)
- **Backend.** Java 17 et Spring Boot 3.3 avec une API REST, une authentification JWT et une persistance avec Spring Data JPA. [Code du backend](src/main/java/)
- **API.** Documentation interactive dans [Swagger UI](http://localhost:8080/swagger-ui/index.html) lorsque le backend est en fonctionnement.
- **Documentation du projet.** [Analyse des exigences](docs/deliverables/An%C3%A1lisis%20de%20requisitos%20del%20sistema.md) · [Conception du système](docs/deliverables/Dise%C3%B1o%20del%20Sistema.md) · [Plan de tests](docs/deliverables/Plan%20de%20Pruebas.md)
