# Rocódromo

[English](README.en.md) · [Français](README.fr.md)

Rocódromo es la adaptación web del juego de mesa de escalada. De 2 a 4 jugadores compiten por llegar lo más alto posible en una pared modular de tres niveles. En cada turno pueden preparar su equipo o escalar, gestionando cuerdas y mosquetones para alcanzar nuevas presas.

Proyecto académico de Diseño y Pruebas I (DP1), Universidad de Sevilla, curso 2024–2025. Desarrollé íntegramente la adaptación web de Rocódromo a partir de la plantilla base de la asignatura.

## Cómo jugar

Para arrancar el juego en tu equipo, sigue la [puesta en marcha local](#puesta-en-marcha-local). También puedes consultar estas reglas en español, inglés o francés en la pestaña **Manual** de la aplicación.

### 1. Crear una partida o unirte

1. Crea una cuenta desde **Register** o inicia sesión desde **Login**.
2. Desde la portada, pulsa **View matches**. En **Matches**, usa **Create match** para crear una partida pública o privada, o **Join** para unirte a una existente. Para entrar en una privada, usa el código que se puede copiar desde su sala de espera.
3. Pulsa **Ready**. Cuando haya entre 2 y 4 jugadores y todos estén listos, el tablero se abre tras una cuenta atrás de cinco segundos.

Quien creó la partida juega primero. Cada jugador empieza en **START** con dos mosquetones y ninguna cuerda.

### 2. Elegir qué hacer en tu turno

Cuando el aviso superior muestre **Your turn**, elige **Preparing** para gestionar el equipo o **Climbing** para escalar. Puedes recorrer el tablero antes de elegir y consultar los recursos de cada participante en **Players**.

### 3. Preparar cuerdas y mosquetones

En **Rope supply**, debajo del tablero, las cuerdas se agrupan por color y se ordenan de menor a mayor longitud. Puedes llevar **hasta tres cuerdas**.

| Botón | Qué hace |
| --- | --- |
| **Take shortest** | Tomas la cuerda más corta disponible del color elegido. Los mosquetones que lleve se añaden a tu equipo. |
| **Add carabiner** | Colocas uno de tus mosquetones en la cuerda más corta de ese color. Cada mosquetón que tenga permite saltar una posición. Usa el botón con la longitud y **Skip** para tomar la cuerda más larga indicada. Los mosquetones de las cuerdas que quedan en la reserva siguen en ellas. |
| **Return rope** | Devuelves la cuerda más corta de ese color de tu inventario. Si ya llevas tres, primero debes devolver una. En ese caso se resaltan los botones de los colores que llevas. |

Por ejemplo, si las dos cuerdas rojas más cortas disponibles miden 28,65 y 38,65 m, con un único mosquetón en la primera aparece **Take 38.65 m · Skip 1**. Tomar cualquier cuerda termina el turno. También puedes pulsar **End turn** sin tomar ninguna.

### 4. Escalar

1. Tu primer movimiento desde **START** es gratuito. Elige una presa libre a **15 m de altura o menos**.
2. Para los movimientos posteriores, necesitas una cuerda del mismo color que la presa de destino. Pasa el cursor por una presa para consultar su color y la distancia desde tu posición. El juego usa automáticamente la cuerda más larga que lleves de ese color. Si alcanza la presa, te mueves y la cuerda vuelve a la reserva.
3. Puedes encadenar **hasta tres movimientos válidos** por turno, incluida la salida gratuita. Consulta el contador **Climbs**. El turno acaba al tercer movimiento válido o al quedarte sin cuerdas tras un movimiento. Puedes pulsar **End turn** después de un movimiento válido si el turno sigue activo.

| Si intentas escalar y… | Qué ocurre |
| --- | --- |
| La presa está ocupada | El movimiento se bloquea y puedes elegir otra presa. |
| Te falta una cuerda de ese color | El turno termina tras tres intentos consecutivos de este tipo. Una escalada válida reinicia el contador. |
| La cuerda es demasiado corta | Permaneces en tu presa y la cuerda vuelve a la reserva. Si estás en la posición más alta, incluso si la compartes, cedes el turno. Si alguien está por encima de ti, pasas a **Preparing** y puedes tomar una cuerda de compensación. |

### 5. Plantarte y terminar la partida

En tu turno, desde una presa del tercer nivel, puedes pulsar **To stick** para plantarte. Esto cierra tu turno e inicia la ronda final. Los demás juegan hasta igualar tu total de turnos, incluido el turno en que te plantaste.

Gana quien termine en el **nivel más alto** y, dentro de ese nivel, en la **presa de mayor altura**. Si varios jugadores igualan ambos valores, comparten la victoria.

## Funcionalidades

| Área | Qué puedes hacer |
| --- | --- |
| Cuenta y perfil | Registrarte, iniciar o cerrar sesión y editar los datos de tu perfil. |
| Manual del juego | Consultar las reglas de la versión web, con un índice para ir a la preparación, la escalada o la ronda final. |
| Partidas multijugador | Consultar el listado de partidas, crear una pública o privada y unirte. Las partidas privadas piden un código de acceso. |
| Sala de espera | Ver quién se ha unido, copiar el código de la partida y marcarte como listo. La partida arranca tras una cuenta atrás cuando todos están listos y hay al menos dos jugadores. |
| Tablero interactivo | Seleccionar una presa para mover a tu escalador y consultar el turno actual, la posición de los participantes y su equipo. La aplicación valida los movimientos y gestiona el cambio de turno. |
| Cuerdas y mosquetones | Consultar la reserva por colores, gestionar el inventario y usar mosquetones para conseguir cuerdas más largas. |
| Final de partida | Plantarte en el tercer nivel para abrir la ronda final. Cuando todos han jugado el mismo número de turnos, la aplicación muestra quién quedó a mayor altura y admite empates. |
| Administración | Crear, editar y eliminar usuarios desde **Users**, y editar o eliminar partidas desde **Matches**. |

## Decisiones de diseño de la partida

- **Aviso de turno.** La barra superior identifica al jugador activo para todos y permanece visible al desplazarse. **Preparing** y **Climbing** aparecen en esa misma barra. El botón rojo **End turn** está encima del tablero y debajo de la lista de **Players** cuando se puede ceder el turno.
- **Sala de espera.** El lobby reúne a los participantes, sus estados y la cuenta atrás. Las partidas privadas muestran el código y un botón para copiarlo.
- **Reserva y estilo.** Los nombres de las cuerdas usan el color de su grupo. La reserva permanece centrada al abrir o cerrar **Players**. El lobby, la reserva y el manual comparten paleta, y la interfaz React utiliza American Typewriter.
- **Estados de partida.** En **Matches**, el ámbar indica que la partida aún no ha empezado, el azul indica que está en curso y el violeta señala que ha terminado.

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
