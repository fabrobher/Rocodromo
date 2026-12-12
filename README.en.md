# Rocódromo

<p align="center">
  <a href="#features"><img src="https://img.shields.io/badge/Players-2--4-blue" alt="Players 2-4"></a>
  <a href="#features"><img src="https://img.shields.io/badge/Matches-Public%20and%20private-0f766e" alt="Matches Public and private"></a>
  <a href="#features"><img src="https://img.shields.io/badge/Interactive%20board-6d28d9" alt="Interactive board"></a>
  <a href="#how-to-play"><img src="https://img.shields.io/badge/Manual-3%20languages-475569" alt="Manual 3 languages"></a>
</p>

<p align="center">
  <a href="#technology-and-documentation"><img src="https://img.shields.io/badge/Java-17-b45309" alt="Java 17"></a>
  <a href="#technology-and-documentation"><img src="https://img.shields.io/badge/Spring%20Boot-3.3-3f6212?logo=springboot&amp;logoColor=white" alt="Spring Boot 3.3"></a>
  <a href="#technology-and-documentation"><img src="https://img.shields.io/badge/React-18-087ea4?logo=react&amp;logoColor=white" alt="React 18"></a>
  <a href="#technology-and-documentation"><img src="https://img.shields.io/badge/Bootstrap-5-6610f2?logo=bootstrap&amp;logoColor=white" alt="Bootstrap 5"></a>
  <a href="LICENSE"><img src="https://img.shields.io/badge/License-MIT-green?style=flat" alt="MIT License"></a>
</p>

[Español](README.md) · [Français](README.fr.md)

Rocódromo is the web adaptation of the climbing board game. From 2 to 4 players compete to climb as high as possible on a modular three-level wall. On each turn, they can prepare their equipment or climb, managing ropes and carabiners to reach new holds.

Academic project for Diseño y Pruebas I (DP1) at the University of Seville, 2024–2025. I developed the entire Rocódromo web adaptation using the course starter template.

## How to play

Follow the [local setup](#local-setup) to run the game on your computer. The **Manual** tab in the app also covers these rules in Spanish, English and French.

### 1. Create or join a match

1. Create an account with **Register** or sign in with **Login**.
2. Select **View matches** on the home page. In **Matches**, select **Create match** to start a public or private match, or **Join** to enter an existing one. To join a private match, use the code that can be copied from its waiting room.
3. Select **Ready**. Once 2 to 4 players have joined and everyone is ready, the board opens after a five-second countdown.

The match creator goes first. Each player starts at **START** with two carabiners and no ropes.

### 2. Choose what to do on your turn

When the banner says **Your turn**, choose **Preparing** to manage your equipment or **Climbing** to move up the wall. You can scroll through the board before deciding and check each player's equipment in **Players**.

### 3. Prepare ropes and carabiners

The **Rope supply** beneath the board groups ropes by colour and lists the shortest first. You can carry **up to three ropes**.

| Button | What it does |
| --- | --- |
| **Take shortest** | Take the shortest available rope of the selected colour. Any carabiners on that rope go into your inventory. |
| **Add carabiner** | Place one of your carabiners on the shortest available rope of that colour. Each carabiner on that rope lets you skip one position. Use the button showing the length and **Skip** to take the indicated longer rope. Carabiners stay on any ropes left in the supply. |
| **Return rope** | Return the shortest rope of that colour from your inventory. If you already carry three ropes, return one first. The buttons for the colours you carry are highlighted when your inventory is full. |

For example, if the two shortest available red ropes are 28.65 m and 38.65 m, a single carabiner on the first enables **Take 38.65 m · Skip 1**. Taking a rope ends your turn. You can also select **End turn** without taking one.

### 4. Climb

1. Your first move from **START** is free. Choose an unoccupied hold at a **height of 15 m or less**.
2. For every later move, you need a rope that matches the destination hold's colour. Hover over a hold to see its colour and distance from your position. The game automatically uses the longest rope you carry of that colour. If it reaches, you move to the hold and the rope goes back to the supply.
3. You can make **up to three valid moves** per turn, including the free start. Check the **Climbs** counter. Your turn ends after the third valid move or when you run out of ropes after a move. You can select **End turn** after a valid move if your turn is still active.

| When you try to climb… | What happens |
| --- | --- |
| The hold is occupied | The move is blocked and you can choose another hold. |
| You have no rope of that colour | Your turn ends after three consecutive attempts of this kind. A valid climb resets the counter. |
| Your rope is too short | You stay on your current hold and the rope returns to the supply. If you are highest, including a tie for the highest position, your turn ends. If someone is above you, you switch to **Preparing** and may take a replacement rope. |

### 5. Start the final round

On your turn, while on a third-level hold, select **To stick** to end your turn and start the final round. The other players play until they reach your total number of turns, including the turn you just ended.

The player on the **highest level** wins. Among players on the same level, the **highest hold** wins. Players tied on both share the victory.

## Features

| Area | What you can do |
| --- | --- |
| Account and profile | Register, log in or out, and edit your profile details. |
| Game manual | Open **Manual** to learn the rules of the web version in Spanish, English or French. |
| Multiplayer matches | Browse matches, create a public or private one, and join an existing match. Private matches require an access code. |
| Waiting room | See who has joined, copy the match code, and mark yourself as ready. The match starts after a countdown when everyone is ready and at least two players have joined. |
| Interactive board | Select a hold to move your climber and view the current turn, the participants' positions, and their equipment. The application validates moves and manages turn changes. |
| Ropes and carabiners | Check the rope supply by colour, manage your inventory, and use carabiners to obtain longer ropes. |
| End of the match | Reach the third level to open the final round. Once everyone has played the same number of turns, the application shows who reached the highest point and allows ties. |
| Administration | Create, edit, and delete users from **Users**, and edit or delete matches from **Matches**. |

## Game interface

- The turn banner stays visible as you scroll. **Preparing** and **Climbing** appear in the banner, and the red **End turn** button appears above the board and below **Players** when you can use it.
- The waiting room shows who is ready, the countdown and an invitation code you can copy for private matches.
- The rope supply stays centred when **Players** opens or closes. Rope names use their group's colour. The waiting room, supply and manual share a colour palette, and the React interface uses American Typewriter.
- The match list uses amber for matches that have yet to start, blue for matches in progress and violet for finished matches.

## Local setup

You need **JDK 17** and **Node.js with npm**. The project uses Node.js 18 as its reference version.

1. Open the project in your IDE and run the `main` method in [RocodromoAplication.java](src/main/java/es/us/dp1/lx_xy_24_25/Rocodromo/RocodromoAplication.java). Keep the backend running on port `8080`.

2. Open a terminal at the repository root and start the frontend.

   ```powershell
   cd frontend
   npm.cmd install
   npm.cmd start
   ```

   On macOS or Linux, use `npm install` and `npm start` from `frontend/`.

3. Open the [web application](http://localhost:3000). During development, React forwards API requests to the backend on port `8080`. The local configuration uses an in-memory H2 database, so accounts and matches created during the session are lost when the backend restarts.

## Technology and documentation

- **Frontend.** React 18 with React Router and Bootstrap. [Frontend source code](frontend/src/)
- **Backend.** Java 17 and Spring Boot 3.3 with a REST API, JWT authentication, and persistence with Spring Data JPA. [Backend source code](src/main/java/)
- **API.** Interactive documentation in [Swagger UI](http://localhost:8080/swagger-ui/index.html) with the backend running.
- **Project documentation.** [Requirements analysis](docs/deliverables/An%C3%A1lisis%20de%20requisitos%20del%20sistema.md) · [System design](docs/deliverables/Dise%C3%B1o%20del%20Sistema.md) · [Test plan](docs/deliverables/Plan%20de%20Pruebas.md)
