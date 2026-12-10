# Plan de Pruebas

## 1. Introducción

Este documento describe cómo verificar las historias de usuario de la versión web de **Rocódromo**, proyecto del grupo 1 de **Diseño y Pruebas I**. Recoge la cobertura automatizada disponible y las comprobaciones en navegador del flujo multijugador y de la interfaz.

## 2. Alcance

El alcance de este plan de pruebas incluye:

- Pruebas unitarias.
  - Pruebas unitarias de backend incluyendo pruebas servicios o repositorios
  - Pruebas unitarias de frontend: pruebas de las funciones javascript creadas en frontend.
  - Pruebas unitarias de interfaz de usuario. Usan la interfaz de  usuario de nuestros componentes frontend.
- Pruebas de integración.  En nuestro caso principalmente son pruebas de controladores.
- Pruebas funcionales en navegador desde la sala de espera hasta la pantalla de resultados, y acceso al manual con y sin sesión.

## 3. Estrategia de Pruebas

### 3.1 Tipos de Pruebas

#### 3.1.1 Pruebas Unitarias
Las pruebas unitarias se realizarán para verificar el correcto funcionamiento de los componentes individuales del software. Se utilizarán herramientas de automatización de pruebas como **JUnit** en background y  Jest para pruebas en frontend.

#### 3.1.2 Pruebas de Integración
Las pruebas de integración se enfocarán en evaluar la interacción entre los distintos módulos o componentes del sistema, nosotros las realizaremos a nivel de API, probando nuestros controladores Spring.

## 4. Herramientas y Entorno de Pruebas

### 4.1 Herramientas
- **Maven**: Gestión de dependencias y ejecución de las pruebas.
- **JUnit**: Framework de pruebas unitarias.
- **Jacoco**: Generación de informes de cobertura de código.
- **Jest**: Framework para pruebas unitarias en javascript.
- **React-test**: Liberaría para la creación de pruebas unitarias de componentes React.

### 4.2 Entorno de Pruebas
Las pruebas se ejecutarán en el entorno de desarrollo y, eventualmente, en el entorno de pruebas del servidor de integración continua.

## 5. Planificación de Pruebas

### 5.1 Cobertura de Pruebas

JaCoCo genera el informe del backend en `target/site/jacoco/index.html` durante la fase `prepare-package` de Maven.

### 5.2 Trazabilidad con las pruebas automatizadas

Las pruebas de [MatchServiceTest](../../src/test/java/es/us/dp1/lx_xy_24_25/Rocodromo/match/MatchServiceTest.java) verifican reglas de juego. Las de [MatchControllerTest](../../src/test/java/es/us/dp1/lx_xy_24_25/Rocodromo/match/MatchControllerTest.java) verifican las respuestas HTTP de las operaciones de partida.

| Historias | Pruebas disponibles | Qué comprueban |
| --- | --- | --- |
| HU-02 y HU-06 | `setPlayerStateInMatch_ok_and_badRequest`, `movePlayer_ok_and_badRequest` | La API acepta las acciones válidas y devuelve un error cuando se rechazan. |
| HU-03 | `deleteShortestRopeFromCurrentPlayer_returns_rope_and_updates_gameboard`, `assignLongerRopeBasedOnCarabiners_rejectsFullInventory` | Se devuelve la cuerda más corta del color elegido y se rechaza tomar otra larga con el inventario lleno. |
| HU-04 y HU-05 | `assignShortestRopeToCurrentPlayer_assigns_rope_and_updates_entities`, `assignLongerRopeBasedOnCarabiners_selects_correct_longer_rope`, `addCarabinerToShortestRope_updates_counts_and_saves`, `changeTurn_advances_to_next_player_and_updates_states` | Se actualizan el inventario, los mosquetones y el jugador activo. |
| HU-08 y HU-14 | `movePlayerToHold_countsFreeStartAndEndsTurnAfterThirdClimb`, `movePlayerToHold_allowsFreeStartWithoutRopesAndAutomaticallyEndsTurn`, `movePlayerToHold_firstMove_above15_throws` | La salida libre cuenta, el límite de altura se valida y el turno termina al tercer movimiento válido o al agotar cuerdas. |
| HU-10, HU-11 y HU-15 | `stick_success_activatesFinalRound_and_changesTurn_fixedStage`, `stick_triggers_finish_and_setsWinners_fixedStage`, `stick_throws_when_player_not_on_level3` | Plantarse habilita la ronda final desde el nivel requerido y se registran los ganadores cuando se alcanza el objetivo de turnos. |
| HU-13 y HU-16 | `movePlayerToHold_withRope_fall_setsPreparing_and_returnsRopeToGameboard_fixedLength`, `movePlayerToHold_withRope_succeeds_removeRopeFromPlayer_and_addToGameboard` | La cuerda vuelve a la reserva tanto tras una caída como tras un movimiento válido. |
| HU-17 | `endTurn_passesTurnDuringPreparationWithoutTakingARope`, `endTurn_passesTurnAfterSuccessfulClimb`, `endTurn_rejectsWhenNoActionWasChosen`, `endTurn_rejectsClimbingWhenNoClimbHasSucceeded`, `endTurn_rejectsAnotherPlayer` | Se puede ceder el turno durante la preparación o tras escalar con éxito. Se rechazan los demás estados y el acceso de otro jugador. |
| HU-18 | `createMatch_returns_created`, `addPlayerToMatch_success`, `startMatch_sets_status_ok` | Los endpoints admiten crear la partida, incorporar a un jugador e iniciar el juego. |
| HU-19 | [AppNavbar.test.js](../../frontend/src/AppNavbar.test.js) | El enlace al manual es público y aparece junto a **Matches** al iniciar sesión. |

### 5.3 Comprobaciones en navegador

Para los casos multijugador, inicia el backend y el frontend según el [README](../../README.md#puesta-en-marcha-local) y usa dos sesiones independientes. Repite las comprobaciones de interfaz con un ancho de escritorio y uno de móvil.

| Caso | Historias | Pasos y resultado esperado |
| --- | --- | --- |
| PF-01. Consultar el manual | HU-19 | Abrir `/manual` sin sesión, cambiar entre los tres idiomas y abrir un enlace directo en francés. Comprobar el índice y el enlace a **Login**. Con sesión, abrir **Manual** junto a **Matches** y volver al listado desde la guía. |
| PF-02. Arrancar desde la sala de espera | HU-18 | Crear una partida privada, copiar el código y unirse desde otra sesión. Verificar los estados individuales y que el ancho de la pantalla permita usar los controles. Marcar **Ready** a ambos y comprobar la cuenta atrás de cinco segundos y la apertura del tablero. |
| PF-03. Elegir y ceder el turno | HU-02, HU-05 y HU-17 | Desplazarse por el tablero antes de elegir y verificar que el aviso sigue visible en ambas sesiones. Elegir **Preparing** y probar **End turn** encima del tablero o debajo de **Players** sin tomar cuerda. Repetir después de una escalada válida que deje el turno activo. El nombre del jugador activo debe actualizarse en ambas sesiones. |
| PF-04. Leer la reserva | HU-01 | Abrir y plegar **Players** y comparar la posición horizontal de la reserva. Comprobar el orden ascendente de longitud, el color de los nombres y la tipografía común en partida, lobby y manual. |
| PF-05. Gestionar equipo | HU-03 y HU-04 | Llenar el inventario con tres cuerdas. Las acciones de tomar quedan inhabilitadas y **Return rope** se resalta para los colores del inventario. Devolver una, añadir un mosquetón a la cuerda más corta de un grupo y comprobar la longitud de la opción **Skip**. Tomar esa cuerda debe ceder el turno. |
| PF-06. Escalar y resolver errores | HU-06 a HU-09, HU-12 a HU-14 y HU-16 | Verificar la distancia mostrada al pasar el cursor por una presa. Probar una presa ocupada, tres intentos sin el color requerido y una cuerda insuficiente tanto en cabeza como por detrás. Comprobar los mensajes, el relevo o la compensación y la devolución de la cuerda. Con equipo suficiente, encadenar tres movimientos válidos y comprobar el relevo. |
| PF-07. Revisar la ronda final | HU-10, HU-11 y HU-15 | Plantarse en el tercer nivel y comprobar que el resultado aparece cuando el resto iguala los turnos completados. Verificar con una partida o datos de prueba que, a igualdad de nivel y altura, se muestran varios ganadores. |
| PF-08. Abrir el listado y reconocer el estado | Interfaz | Pulsar **View matches** desde la portada. Verificar en el listado una partida sin empezar, una en curso y una terminada. Los tres estados muestran texto y colores distintos. |

## 6. Criterios de Aceptación

- Todas las pruebas unitarias deben pasar con éxito antes de la entrega final del proyecto.
- La cobertura de código debe ser al menos del 70%.
- No debe haber fallos críticos en las pruebas de integración y en la funcionalidad.

## 7. Conclusión

Este plan de pruebas establece la estructura y los criterios para asegurar la calidad del software desarrollado. Es responsabilidad del equipo de desarrollo y pruebas seguir este plan para garantizar la entrega de un producto funcional y libre de errores.
