# Rocódromo

[Español](README.md) · [Français](README.fr.md)

Rocódromo is the web adaptation of the climbing board game. From 2 to 4 players compete to climb as high as possible on a modular three-level wall. On each turn, they can prepare their equipment or climb, managing ropes and carabiners to reach new holds.

Academic project by group 1 of Diseño y Pruebas I (DP1), University of Seville, academic year 2024–2025.

## Features

| Area | What you can do |
| --- | --- |
| Account and profile | Register, log in or out, and edit your profile details. |
| Multiplayer matches | Browse matches, create a public or private one, and join an existing match. Private matches require an access code. |
| Waiting room | See who has joined, copy the match code, and mark yourself as ready. The match starts after a countdown when everyone is ready and at least two players have joined. |
| Interactive board | Select a hold to move your climber and view the current turn, the participants' positions, and their equipment. The application validates moves and manages turn changes. |
| Ropes and carabiners | Check the rope supply by colour, manage your inventory, and use carabiners to obtain longer ropes. |
| End of the match | Reach the third level to open the final round. Once everyone has played the same number of turns, the application shows who reached the highest point and allows ties. |
| Administration | Create, edit, and delete users from **Users**, and edit or delete matches from **Matches**. |

## How to play

1. Create an account from **Register** or log in from **Login**.
2. Open **Matches** and select **Create match** to create a match or **Join** to join an existing one. If it is private, share or enter the access code requested by the application.
3. In the waiting room, press **Ready** when you are prepared. The board opens once the countdown finishes.
4. On your turn, choose between preparing your equipment and climbing. You can make up to three valid moves. The first move from the starting line to a free hold at a height of 15 metres or less does not require a rope. For subsequent moves, you need a rope that matches the hold's colour and is long enough. The rope returns to the supply after use. After a successful move, select **End turn** to stop early. Your turn ends automatically after your third successful move or when you run out of ropes.
5. If you reach a hold on the third level, you can press **To stick** to start the final round.

## Local setup

You need **JDK 17** and **Node.js with npm**. The project uses Node.js 18 as its reference version.

1. From the repository root, start the backend in a PowerShell terminal.

   ```powershell
   .\mvnw.cmd spring-boot:run
   ```

   On Windows, `JAVA_HOME` must point to JDK 17. On macOS or Linux, run `sh ./mvnw spring-boot:run`.

2. Open another terminal at the root and start the frontend.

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
