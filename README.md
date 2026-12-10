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
4. En tu turno, elige **Preparing** para gestionar las cuerdas o **Climbing** para avanzar por el tablero. Consulta el aviso superior para saber de quién es el turno.
5. Si alcanzas una presa del tercer nivel, puedes pulsar **To stick** para iniciar la ronda final.

## Decisiones de diseño de la partida

- **Aviso de turno.** La barra superior identifica al jugador activo para todos los participantes. Muestra **Your turn** si te toca y permanece visible al desplazarte. Los botones **Preparing** y **Climbing** aparecen en esa misma barra y te permiten explorar el tablero mientras decides.
- **Fin voluntario del turno.** **End turn** aparece en rojo encima del tablero y debajo de la lista de **Players**. Puedes usarlo mientras estás en **Preparing**, incluso antes de tomar una cuerda, o en **Climbing** después de al menos un movimiento válido. Tomar una cuerda durante la preparación cede el turno automáticamente.
- **Escaladas encadenadas.** Puedes realizar hasta tres movimientos válidos por turno. Tu primer movimiento, desde la salida hasta una presa libre de hasta 15 metros de altura, es gratuito y cuenta para ese límite. El turno acaba automáticamente tras el tercer movimiento válido o si te quedas sin cuerdas para continuar.
- **Ayudas del tablero.** Puedes consultar el color y la distancia a la presa al pasar el cursor sobre ella. Después de la salida, el juego elige la cuerda más larga de tu inventario que coincida con el color de la presa y comprueba su longitud. La cuerda utilizada vuelve a la reserva tras un movimiento válido o una caída.
- **Inventario y devolución.** La reserva agrupa las cuerdas por color y muestra su longitud y sus mosquetones en columnas. El límite es de tres cuerdas, tanto al tomar una corta como una larga. Si el inventario está lleno mientras preparas, los botones **Return rope** de los colores que tienes se resaltan con su color. Al pulsar uno, devuelves a la reserva la cuerda más corta de ese color y liberas espacio para tomar otra.
- **Intentos fallidos y caídas.** Tres intentos consecutivos sin cuerda del color necesario ceden el turno. Si la cuerda es demasiado corta y vas en cabeza, termina tu turno. Si vas por detrás, vuelves a **Preparing** y puedes tomar una cuerda de compensación.
- **Ronda final.** Plantarse desde el tercer nivel fija cuántos turnos debe completar el resto. Al igualar el número de turnos, gana quien haya llegado más alto. La partida admite empates.

## Puesta en marcha local

Necesitas un **JDK 17** y **Node.js con npm**. El proyecto se configuró con Node.js 18 como versión de referencia.

### 1. Iniciar el backend desde el IDE

Abre el proyecto en tu IDE y ejecuta el método `main` de [`RocodromoAplication.java`](src/main/java/es/us/dp1/lx_xy_24_25/Rocodromo/RocodromoAplication.java). En VS Code puedes pulsar **Run** encima de `main`. Deja el backend en ejecución en el puerto `8080`. Puedes comprobar que ha arrancado en [Swagger UI](http://localhost:8080/swagger-ui/index.html).

### 2. Iniciar el frontend

Abre una terminal en la raíz del repositorio. Si usas PowerShell en Windows, ejecuta estos comandos.

```powershell
cd frontend
npm.cmd install
npm.cmd start
```

En el Símbolo del sistema de Windows (`cmd`), Git Bash, macOS o Linux, puedes usar los comandos del README original.

```bash
cd frontend
npm install
npm start
```

La instalación de dependencias solo hace falta la primera vez o cuando cambien. En los arranques siguientes, ejecuta el comando de inicio desde `frontend/`.

Si una instalación anterior muestra `Environment key "jest/globals" is unknown`, detén React con **Ctrl+C** y repite los comandos desde una terminal nueva. La instalación aplicará la versión de TypeScript compatible con `react-scripts`.

Cuando React termine de compilar, abre la [aplicación web](http://localhost:3000). Mantén el backend y el frontend en ejecución mientras juegas. React reenvía las peticiones de la API al puerto `8080`. La configuración local usa H2 en memoria, por lo que las cuentas y partidas creadas durante la sesión se pierden al reiniciar el backend.

## Tecnología y documentación

- **Frontend.** React 18 con React Router y Bootstrap. [Código del frontend](frontend/src/)
- **Backend.** Java 17 y Spring Boot 3.3 con una API REST, autenticación JWT y persistencia con Spring Data JPA. [Código del backend](src/main/java/)
- **API.** Documentación interactiva en [Swagger UI](http://localhost:8080/swagger-ui/index.html) con el backend en ejecución.
- **Documentación del proyecto.** [Análisis de requisitos](docs/deliverables/An%C3%A1lisis%20de%20requisitos%20del%20sistema.md) · [Diseño del sistema](docs/deliverables/Dise%C3%B1o%20del%20Sistema.md) · [Plan de pruebas](docs/deliverables/Plan%20de%20Pruebas.md)
