# Plan de Pruebas

## 1. Introducción

Este documento describe el plan de pruebas para el proyecto **[Nombre del Proyecto]** desarrollado en el marco de la asignatura **Diseño y Pruebas 1** por el grupo **LX-XY**. El objetivo del plan de pruebas es garantizar que el software desarrollado cumple con los requisitos especificados en las historias de usuario y que se han realizado las pruebas necesarias para validar su funcionamiento.

## 2. Alcance

El alcance de este plan de pruebas incluye:

- Pruebas unitarias.
  - Pruebas unitarias de backend incluyendo pruebas servicios o repositorios
  - Pruebas unitarias de frontend: pruebas de las funciones javascript creadas en frontend.
  - Pruebas unitarias de interfaz de usuario. Usan la interfaz de  usuario de nuestros componentes frontend.
- Pruebas de integración.  En nuestro caso principalmente son pruebas de controladores.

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

El informe de cobertura de pruebas se puede consultar [aquí](
https://html-preview.github.io/?url=https://raw.githubusercontent.com/gii-is-DP1/group-project-seed/main/target/site/jacoco/index.html).

### 5.2 Matriz de Trazabilidad

| Historia de Usuario | Prueba | Descripción | Estado | Tipo |
|----------------------|--------|--------------|---------|------|
| **HU-01:** Visualizar reserva de cuerdas | [UTB-1:TestViewRopes](./src/test/java/es/us/dp1/rocodromo/tests/TestViewRopes.java) | Verifica que las cuerdas se muestran ordenadas por color y longitud. | Implementada | Unitaria en backend |
| **HU-02:** Seleccionar acción del turno | [UTB-2:TestSelectAction](./src/test/java/es/us/dp1/rocodromo/tests/TestSelectAction.java) | Comprueba que el jugador puede elegir entre escalar o preparar cuerda. | Implementada | Integración backend-frontend |
| **HU-03:** Gestionar inventario de cuerdas | [UTB-3:TestInventoryManagement](./src/test/java/es/us/dp1/rocodromo/tests/TestInventoryManagement.java) | Valida que el jugador puede eliminar la cuerda más corta por color. | Implementada | Unitaria en backend |
| **HU-04:** Obtener cuerda más larga pagando mosquetones | [UTB-4:TestLongerRopeByCarabiners](./src/test/java/es/us/dp1/rocodromo/tests/TestLongerRopeByCarabiners.java) | Verifica que se puede añadir un mosquetón y obtener una cuerda más larga. | Implementada | Unitaria en backend |
| **HU-05:** Cambio de turno automático | [UTB-5:TestAutomaticTurnChange](./src/test/java/es/us/dp1/rocodromo/tests/TestAutomaticTurnChange.java) | Comprueba que el turno avanza automáticamente al cumplirse una condición de cierre. | Implementada | Unitaria en backend |
| **HU-06:** Validar escalada antes del movimiento | [UTB-6:TestValidateClimb](./src/test/java/es/us/dp1/rocodromo/tests/TestValidateClimb.java) | Comprueba que el sistema valida el color y longitud de la cuerda antes de mover al jugador. | Implementada | Unitaria en backend |
| **HU-07:** Mostrar motivo de fallo de escalada | [UTB-7:TestFailReason](./src/test/java/es/us/dp1/rocodromo/tests/TestFailReason.java) | Verifica que se muestra un mensaje indicando el motivo del fallo (color, longitud o presa ocupada). | Implementada | Unitaria en backend |
| **HU-08:** Encadenar hasta tres escaladas válidas por turno | [UTB-8:Escaladas por turno](../../src/test/java/es/us/dp1/lx_xy_24_25/Rocodromo/match/MatchServiceTest.java) | Comprueba que el turno continúa si quedan cuerdas y movimientos, y se cierra al llegar al límite, al agotar las cuerdas o al terminarlo voluntariamente. | Implementada | Unitaria en backend |
| **HU-09:** Impedir ocupar presa ya ocupada | [UTB-9:TestHoldOccupied](./src/test/java/es/us/dp1/rocodromo/tests/TestHoldOccupied.java) | Comprueba que el sistema bloquea el intento de escalar hacia una presa ocupada. | Implementada | Unitaria en backend |
| **HU-10:** Plantarse al llegar al nivel superior | [UTB-10:TestStickAction](./src/test/java/es/us/dp1/rocodromo/tests/TestStickAction.java) | Verifica que el jugador puede plantarse al alcanzar el nivel superior y activar el final de la partida. | Implementada | Integración backend-frontend |
| **HU-11:** Igualar turnos al final de partida | [UTB-11:TestEqualTurnsEnd](./src/test/java/es/us/dp1/rocodromo/tests/TestEqualTurnsEnd.java) | Asegura que todos los jugadores juegan el mismo número de turnos tras el plantado. | Implementada | Unitaria en backend |
| **HU-12:** Controlar errores consecutivos de escalada | [UTB-12:TestConsecutiveFails](./src/test/java/es/us/dp1/rocodromo/tests/TestConsecutiveFails.java) | Verifica que al fallar tres veces consecutivas, el jugador pierde el turno. | Implementada | Unitaria en backend |
| **HU-13:** Caída por cuerda insuficiente | [UTB-13:TestFallShortRope](./src/test/java/es/us/dp1/rocodromo/tests/TestFallShortRope.java) | Comprueba que si la cuerda no llega a la presa destino, el jugador cae y se gestiona su estado. | Implementada | Unitaria en backend |
| **HU-14:** Movimiento libre en el primer nivel | [UTB-14:TestFreeFirstLevelMove](../../src/test/java/es/us/dp1/lx_xy_24_25/Rocodromo/match/MatchServiceTest.java) | Verifica que el jugador puede iniciar la escalada con el inventario vacío y que el primer movimiento está limitado a las presas de altura ≤ 15.0. | Implementada | Unitaria en backend |
| **HU-15:** Determinar automáticamente el ganador | [UTB-15:TestAutoWinner](./src/test/java/es/us/dp1/rocodromo/tests/TestAutoWinner.java) | Valida que el sistema determina correctamente el ganador al finalizar la partida. | Implementada | Unitaria en backend |
| **HU-16:** Recuperar cuerda al caer | [UTB-16:TestRecoverRopeAfterFall](./src/test/java/es/us/dp1/rocodromo/tests/TestRecoverRopeAfterFall.java) | Comprueba que al caer, la cuerda usada vuelve al banco común del tablero. | Implementada | Unitaria en backend |


### 5.3 Matriz de Trazabilidad entre Pruebas e Historias de Usuario

| Prueba                                      | HU-01 | HU-02 | HU-03 | HU-04 | HU-05 | HU-06 | HU-07 | HU-08 | HU-09 | HU-10 | HU-11 | HU-12 | HU-13 | HU-14 | HU-15 | HU-16 |
|---------------------------------------------|-------|-------|-------|-------|-------|-------|-------|-------|-------|-------|-------|-------|-------|-------|-------|-------|
| **UTB-1:TestViewRopes**                     |   X   |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |
| **UTB-2:TestSelectAction**                  |       |   X   |       |       |       |       |       |       |       |       |       |       |       |       |       |       |
| **UTB-3:TestInventoryManagement**           |       |       |   X   |       |       |       |       |       |       |       |       |       |       |       |       |       |
| **UTB-4:TestLongerRopeByCarabiners**        |       |       |       |   X   |       |       |       |       |       |       |       |       |       |       |       |       |
| **UTB-5:TestAutomaticTurnChange**           |       |       |       |       |   X   |       |       |       |       |       |       |       |       |       |       |       |
| **UTB-6:TestValidateClimb**                 |       |       |       |       |       |   X   |       |       |       |       |       |       |       |       |       |       |
| **UTB-7:TestFailReason**                    |       |       |       |       |       |       |   X   |       |       |       |       |       |       |       |       |       |
| **UTB-8:Escaladas por turno**              |       |       |       |       |       |       |       |   X   |       |       |       |       |       |       |       |       |
| **UTB-9:TestHoldOccupied**                  |       |       |       |       |       |       |       |       |   X   |       |       |       |       |       |       |       |
| **UTB-10:TestStickAction**                  |       |       |       |       |       |       |       |       |       |   X   |       |       |       |       |       |       |
| **UTB-11:TestEqualTurnsEnd**                |       |       |       |       |       |       |       |       |       |       |   X   |       |       |       |       |       |
| **UTB-12:TestConsecutiveFails**             |       |       |       |       |       |       |       |       |       |       |       |   X   |       |       |       |       |
| **UTB-13:TestFallShortRope**                |       |       |       |       |       |       |       |       |       |       |       |       |   X   |       |       |       |
| **UTB-14:TestFreeFirstLevelMove**           |       |       |       |       |       |       |       |       |       |       |       |       |       |   X   |       |       |
| **UTB-15:TestAutoWinner**                   |       |       |       |       |       |       |       |       |       |       |       |       |       |       |   X   |       |
| **UTB-16:TestRecoverRopeAfterFall**         |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |   X   |

## 6. Criterios de Aceptación

- Todas las pruebas unitarias deben pasar con éxito antes de la entrega final del proyecto.
- La cobertura de código debe ser al menos del 70%.
- No debe haber fallos críticos en las pruebas de integración y en la funcionalidad.

## 7. Conclusión

Este plan de pruebas establece la estructura y los criterios para asegurar la calidad del software desarrollado. Es responsabilidad del equipo de desarrollo y pruebas seguir este plan para garantizar la entrega de un producto funcional y libre de errores.
