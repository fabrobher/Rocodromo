# Rocódromo

<p align="center">
  <a href="#fonctionnalités"><img src="https://img.shields.io/badge/Joueurs-2--4-blue" alt="Joueurs 2-4"></a>
  <a href="#fonctionnalités"><img src="https://img.shields.io/badge/Parties-Publiques%20et%20priv%C3%A9es-0f766e" alt="Parties Publiques et privées"></a>
  <a href="#fonctionnalités"><img src="https://img.shields.io/badge/Plateau%20interactif-6d28d9" alt="Plateau interactif"></a>
  <a href="#comment-jouer"><img src="https://img.shields.io/badge/Manuel-3%20langues-475569" alt="Manuel 3 langues"></a>
</p>

<p align="center">
  <a href="#technologies-et-documentation"><img src="https://img.shields.io/badge/Java-17-b45309" alt="Java 17"></a>
  <a href="#technologies-et-documentation"><img src="https://img.shields.io/badge/Spring%20Boot-3.3-3f6212?logo=springboot&amp;logoColor=white" alt="Spring Boot 3.3"></a>
  <a href="#technologies-et-documentation"><img src="https://img.shields.io/badge/React-18-087ea4?logo=react&amp;logoColor=white" alt="React 18"></a>
  <a href="#technologies-et-documentation"><img src="https://img.shields.io/badge/Bootstrap-5-6610f2?logo=bootstrap&amp;logoColor=white" alt="Bootstrap 5"></a>
  <a href="LICENSE"><img src="https://img.shields.io/badge/License-MIT-green?style=flat" alt="Licence MIT"></a>
</p>

[Español](README.md) · [English](README.en.md)

Rocódromo est l’adaptation web du jeu de société d’escalade. De 2 à 4 joueurs s’affrontent pour grimper le plus haut possible sur un mur modulaire de trois niveaux. À chaque tour, ils peuvent préparer leur équipement ou escalader, en gérant les cordes et les mousquetons pour atteindre de nouvelles prises.

Projet universitaire réalisé dans le cadre du cours Diseño y Pruebas I (DP1) à l’Université de Séville en 2024–2025. J’ai développé l’intégralité de l’adaptation web de Rocódromo à partir du projet de base fourni dans le cours.

## Comment jouer

Suivez les étapes d’[installation locale](#installation-locale) pour lancer le jeu sur votre ordinateur. L’onglet **Manual** de l’application présente aussi ces règles en espagnol, en anglais et en français.

### 1. Créer ou rejoindre une partie

1. Créez un compte avec **Register** ou connectez-vous avec **Login**.
2. Sur la page d’accueil, sélectionnez **View matches**. Dans **Matches**, utilisez **Create match** pour créer une partie publique ou privée, ou **Join** pour rejoindre une partie existante. Pour rejoindre une partie privée, utilisez le code que l’on peut copier depuis sa salle d’attente.
3. Appuyez sur **Ready**. Quand la partie réunit entre 2 et 4 joueurs et que tout le monde est prêt, le plateau s’ouvre après un compte à rebours de cinq secondes.

La personne qui a créé la partie joue en premier. Chaque joueur commence à **START** avec deux mousquetons et aucune corde.

### 2. Choisir une action à son tour

Quand le bandeau affiche **Your turn**, choisissez **Preparing** pour gérer votre matériel ou **Climbing** pour escalader. Vous pouvez faire défiler le plateau avant de choisir et consulter le matériel de chaque participant dans **Players**.

### 3. Préparer les cordes et les mousquetons

Sous le plateau, **Rope supply** regroupe les cordes par couleur, de la plus courte à la plus longue. Vous pouvez porter **jusqu’à trois cordes**.

| Bouton | Effet |
| --- | --- |
| **Take shortest** | Prenez la corde disponible la plus courte de la couleur choisie. Les mousquetons déjà fixés à cette corde rejoignent votre équipement. |
| **Add carabiner** | Fixez un de vos mousquetons à la corde disponible la plus courte de cette couleur. Chaque mousqueton présent sur cette corde permet de sauter une position. Utilisez le bouton qui affiche la longueur et **Skip** pour prendre la corde plus longue indiquée. Les mousquetons restent sur les cordes laissées dans la réserve. |
| **Return rope** | Remettez dans la réserve la corde la plus courte de cette couleur parmi celles que vous portez. Si vous avez déjà trois cordes, rendez-en une pour libérer une place. Les boutons des couleurs que vous portez sont alors mis en évidence. |

Par exemple, si les deux cordes rouges disponibles les plus courtes mesurent 28,65 m et 38,65 m, un seul mousqueton sur la première rend l’option **Take 38.65 m · Skip 1** disponible. Prendre une corde termine votre tour. Vous pouvez aussi appuyer sur **End turn** sans prendre de corde.

### 4. Escalader

1. Votre premier déplacement depuis **START** est gratuit. Choisissez une prise libre située à **15 m de hauteur ou moins**.
2. Pour chaque déplacement suivant, vous avez besoin d’une corde de la couleur de la prise visée. Survolez une prise pour connaître sa couleur et la distance depuis votre position. Le jeu sélectionne automatiquement la plus longue corde de cette couleur dans votre équipement. Si elle atteint la prise, vous vous y déplacez et la corde retourne à la réserve.
3. Vous pouvez enchaîner **jusqu’à trois déplacements valides** par tour, départ gratuit compris. Consultez le compteur **Climbs**. Le tour se termine au troisième déplacement valide ou si vous n’avez plus de corde après un déplacement. Après un déplacement valide, vous pouvez appuyer sur **End turn** si votre tour est toujours en cours.

| Lors d’une tentative… | Résultat |
| --- | --- |
| La prise est occupée | Le déplacement est bloqué et vous pouvez choisir une autre prise. |
| Vous n’avez aucune corde de cette couleur | Le tour se termine après trois tentatives consécutives de ce type. Un déplacement valide remet le compteur à zéro. |
| La corde est trop courte | Vous restez sur votre prise et la corde retourne à la réserve. Si vous êtes le plus haut, même à égalité, votre tour se termine. Si quelqu’un est au-dessus de vous, vous passez en **Preparing** et pouvez prendre une corde de remplacement. |

### 5. Déclencher la manche finale

À votre tour, depuis une prise du troisième niveau, appuyez sur **To stick** pour vous arrêter. Votre tour se termine et la manche finale commence. Les autres continuent jusqu’à atteindre votre nombre total de tours, en comptant celui où vous vous êtes arrêté.

Le joueur au **niveau le plus élevé** l’emporte. À niveau égal, la **prise la plus haute** l’emporte. Si plusieurs joueurs sont à égalité sur ces deux critères, ils partagent la victoire.

## Fonctionnalités

| Domaine | Ce que vous pouvez faire |
| --- | --- |
| Compte et profil | Vous inscrire, vous connecter ou vous déconnecter, et modifier les informations de votre profil. |
| Manuel du jeu | Ouvrir **Manual** pour apprendre les règles de la version web en espagnol, en anglais ou en français. |
| Parties multijoueur | Consulter la liste des parties, en créer une publique ou privée, et rejoindre une partie existante. Les parties privées nécessitent un code d’accès. |
| Salle d’attente | Voir les participants, copier le code de la partie et vous déclarer prêt. La partie commence après un compte à rebours lorsque tout le monde est prêt et qu’il y a au moins deux joueurs. |
| Plateau interactif | Sélectionner une prise pour déplacer votre grimpeur et consulter le tour actuel, la position des participants et leur équipement. L’application valide les mouvements et gère le changement de tour. |
| Cordes et mousquetons | Consulter la réserve par couleur, gérer votre inventaire et utiliser des mousquetons pour obtenir des cordes plus longues. |
| Fin de partie | Atteindre le troisième niveau pour ouvrir la manche finale. Lorsque tout le monde a joué le même nombre de tours, l’application indique qui est arrivé le plus haut et gère les égalités. |
| Administration | Créer, modifier et supprimer des utilisateurs depuis **Users**, et modifier ou supprimer des parties depuis **Matches**. |

## Interface de jeu

- Le bandeau du tour reste visible pendant le défilement. Les boutons **Preparing** et **Climbing** apparaissent dans le bandeau. Le bouton rouge **End turn** apparaît au-dessus du plateau et sous **Players** lorsqu’il est disponible.
- La salle d’attente affiche l’état de préparation des joueurs, le compte à rebours et un code d’invitation à copier pour les parties privées.
- La réserve reste centrée quand **Players** s’ouvre ou se ferme. Les noms des cordes reprennent la couleur de leur groupe. La salle d’attente, la réserve et le manuel partagent la même palette, et l’interface React utilise American Typewriter.
- La liste des parties utilise l’ambre pour les parties qui attendent de démarrer, le bleu pour les parties en cours et le violet pour les parties terminées.

## Installation locale

Vous avez besoin de **JDK 17** et de **Node.js avec npm**. Le projet utilise Node.js 18 comme version de référence.

1. Ouvrez le projet dans votre IDE et exécutez la méthode `main` de [RocodromoAplication.java](src/main/java/es/us/dp1/lx_xy_24_25/Rocodromo/RocodromoAplication.java). Laissez le backend tourner sur le port `8080`.

2. Ouvrez un terminal à la racine du dépôt et démarrez le frontend.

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
