# Rocódromo

[English](README.en.md) · [Français](README.fr.md)

Rocódromo es la adaptación web del juego de mesa de escalada. De 2 a 4 jugadores compiten por llegar lo más alto posible en una pared modular de tres niveles. En cada turno pueden preparar su equipo o escalar, gestionando cuerdas y mosquetones para alcanzar nuevas presas.

Proyecto académico del grupo 1 de Diseño y Pruebas I (DP1), Universidad de Sevilla, curso 2024–2025.

## Funcionalidades

| Área | Qué puedes hacer |
| --- | --- |
| Cuenta y perfil | Registrarte, iniciar o cerrar sesión y editar los datos de tu perfil. |
| Partidas multijugador | Consultar el listado de partidas, crear una pública o privada y unirte. Las partidas privadas piden un código de acceso. |
| Sala de espera | Ver quién se ha unido, copiar el código de la partida y marcarte como listo. La partida arranca tras una cuenta atrás cuando todos están listos y hay al menos dos jugadores. |
| Tablero interactivo | Seleccionar una presa para mover a tu escalador y consultar el turno actual, la posición de los participantes y su equipo. La aplicación valida los movimientos y gestiona el cambio de turno. |
| Cuerdas y mosquetones | Consultar la reserva por colores, gestionar el inventario y usar mosquetones para conseguir cuerdas más largas. |
| Final de partida | Plantarte en el tercer nivel para abrir la ronda final. Cuando todos han jugado el mismo número de turnos, la aplicación muestra quién quedó a mayor altura y admite empates. |
| Administración | Crear, editar y eliminar usuarios desde **Users**, y editar o eliminar partidas desde **Matches**. |

## Cómo jugar

1. Crea una cuenta desde **Register** o inicia sesión desde **Login**.
2. Abre **Matches** y selecciona **Create match** para crear una partida o **Join** para unirte a una existente. Si es privada, comparte o introduce el código que pide la aplicación.
3. En la sala de espera, pulsa **Ready** cuando estéis preparados. Al terminar la cuenta atrás se abrirá el tablero.
4. En tu turno, elige entre preparar el equipo y escalar. Tu primer movimiento a una presa libre del primer nivel no requiere cuerda. Para los siguientes movimientos, la aplicación comprueba que tienes una cuerda del color de la presa y con longitud suficiente.
5. Si alcanzas una presa del tercer nivel, puedes pulsar **To stick** para iniciar la ronda final.

## Puesta en marcha local

Necesitas un **JDK 17** y **Node.js con npm**. El proyecto toma Node.js 18 como versión de referencia.

1. Desde la raíz del repositorio, inicia el backend en una terminal de PowerShell.

   ```powershell
   .\mvnw.cmd spring-boot:run
   ```

   En Windows, `JAVA_HOME` debe apuntar al JDK 17. En macOS o Linux, ejecuta `sh ./mvnw spring-boot:run`.

2. Abre otra terminal en la raíz e inicia el frontend.

   ```powershell
   cd frontend
   npm.cmd install
   npm.cmd start
   ```

   En macOS o Linux, usa `npm install` y `npm start` desde `frontend/`.

3. Abre la [aplicación web](http://localhost:3000). Durante el desarrollo, React reenvía las peticiones de la API al backend en el puerto `8080`. La configuración local usa H2 en memoria, por lo que las cuentas y partidas creadas durante la sesión se pierden al reiniciar el backend.

## Tecnología y documentación

- **Frontend.** React 18 con React Router y Bootstrap. [Código del frontend](frontend/src/)
- **Backend.** Java 17 y Spring Boot 3.3 con una API REST, autenticación JWT y persistencia con Spring Data JPA. [Código del backend](src/main/java/)
- **API.** Documentación interactiva en [Swagger UI](http://localhost:8080/swagger-ui/index.html) con el backend en ejecución.
- **Documentación del proyecto.** [Análisis de requisitos](docs/deliverables/An%C3%A1lisis%20de%20requisitos%20del%20sistema.md) · [Diseño del sistema](docs/deliverables/Dise%C3%B1o%20del%20Sistema.md) · [Plan de pruebas](docs/deliverables/Plan%20de%20Pruebas.md)
