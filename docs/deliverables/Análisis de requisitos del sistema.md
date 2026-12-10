# Documento de análisis de requisitos del sistema

## Introducción

El proyecto Rocódromo es un juego de mesa competitivo que simula una carrera de escalada deportiva entre varios jugadores. Su principal funcionalidad es ofrecer una experiencia lúdica y estratégica en la que los participantes deben gestionar recursos (cuerdas y mosquetones) para ascender lo más alto posible por una pared modular construida con tramos intercambiables.

Este juego aporta valor como herramienta de entretenimiento para niños y adultos, fomentando la planificación táctica, la gestión de recursos y la toma de decisiones bajo presión. Además, su mecánica accesible permite partidas rápidas, lo que lo convierte en una excelente opción para sesiones breves de juego.

## Objetivos de la implementación

- Simular la experiencia de una competición de escalada.
- Diseñar un sistema de juego dinámico, accesible y rejugable.
- Promover la interacción entre jugadores y fomentar la estrategia.
- Implementar un flujo de partida sólido y sincronizado para varios jugadores, asegurando la coherencia del estado del juego.
- Integrar medidas de trazabilidad, fiabilidad y seguridad para garantizar el correcto funcionamiento en entornos multiusuario.
- Aplicar patrones de diseño, separación por capas y repositorios.


## Número de jugadores permitidos

- **Mínimo:** 2 jugadores.  
- **Máximo:** 4 jugadores.

## Desarrollo típico de una partida

1. **Inicio:** cada jugador comienza en la base de la pared de escalada.
2. **Turnos:** en su turno, un jugador puede:
   - Prepararse (obtener cuerdas para escalar).
   - Escalar (utilizar las cuerdas para ascender por secciones del rocódromo).
3. **Avance:** los jugadores escalan una pared compuesta por tres niveles (fácil, medio y difícil).
4. **Plantarse:** el primer jugador que llega a la cima puede decidir “plantarse”.
5. **Última ronda:** el resto de jugadores juega una última vez.

## Duración estimada de las partidas

- La duración media de una partida es de 10 minutos, aunque puede variar ligeramente según el número de jugadores y su experiencia.

## Condiciones de finalización de la partida

- La partida finaliza cuando un jugador se ha “plantado” tras llegar a la cima, y el resto de jugadores ha completado su último turno.

## Criterios de victoria

- El jugador que haya alcanzado la presa más alta al finalizar la partida será el vencedor.
- En caso de empate, se puede considerar como criterio secundario el número de turnos empleados o los recursos restantes (cuerdas).



[Enlace al vídeo de explicación de las reglas del juego / partida jugada por el grupo](https://www.youtube.com/watch?v=AZe7UguvEoc)

## Tipos de Usuarios / Roles

**Jugador:** Usuario que participa en una partida de Rocódromo. Puede preparar su turno, escalar en la pared y tomar decisiones estratégicas. Cada jugador controla un escalador con el objetivo de llegar lo más alto posible.

**Administrador:** Usuario con permisos especiales que puede gestionar el sistema de juego. Se encarga de crear nuevas partidas, supervisar su correcto desarrollo y reiniciar el estado del sistema si es necesario.

## Historias de Usuario

A continuación se definen  todas las historias de usuario a implementar:

 ### HU-01: Visualizar reserva de cuerdas ([ISSUE](https://github.com/orgs/gii-is-DP1/projects/250/views/1?pane=issue&itemId=117605609&issue=gii-is-DP1%7CDP1-2024-2025--l5-03%7C342))
|Como jugador, quiero visualizar la reserva de cuerdas ordenadas por color y longitud, para facilitar mi elección.| 
|-----|
|![Mockup acciones](./images/mock-ups/hu-1.png)|
|Al abrir el menú de cuerdas, se muestra un panel con columnas por color y orden descendente de longitud; se puede seleccionar una cuerda haciendo clic sobre ella. |

### HU-02: Seleccionar acción del turno ([ISSUE](https://github.com/orgs/gii-is-DP1/projects/250/views/1?pane=issue&itemId=117605636&issue=gii-is-DP1%7CDP1-2024-2025--l5-03%7C343))
|Como jugador quiero que el sistema me permita elegir entre preparar una cuerda o escalar para adaptar mi estrategia.|
|-----|
|![Mockup acciones](./images/mock-ups/hu-2.png)|
|Se muestran dos botones: 'Preparar cuerda' y 'Escalar'. Al pulsar uno, se activa la funcionalidad correspondiente.|

### HU-03: Gestionar inventario de cuerdas ([ISSUE](https://github.com/orgs/gii-is-DP1/projects/250/views/1?pane=issue&itemId=117605808&issue=gii-is-DP1%7CDP1-2024-2025--l5-03%7C344))
|Como jugador quiero que el sistema me permita gestionar el inventario de cuerdas para decidir cuáles conservar o devolver.|
|-----|
|![Mockup inventario](./images/mock-ups/hu-3.png)|
|![Mockup inventario](./images/mock-ups/hu-4-3.png)|

||El jugador dispone de un panel de inventario dividido por colores. Cada panel muestra las cuerdas disponibles con su longitud y número de mosquetones.  
Puede utilizar el botón **🗑 Delete Shortest Rope** para eliminar automáticamente la cuerda más corta del color correspondiente, simplificando la gestión del inventario sin necesidad de seleccionar manualmente una cuerda específica.|

### HU-04: Obtener cuerda más larga pagando mosquetones ([ISSUE](https://github.com/orgs/gii-is-DP1/projects/250/views/1?pane=issue&itemId=117605853&issue=gii-is-DP1%7CDP1-2024-2025--l5-03%7C345))
|Como jugador quiero que el sistema me permita pagar mosquetones para obtener una cuerda más larga y así planificar mejor mis movimientos.|
|-----|
|![Mockup mosquetones](./images/mock-ups/hu-4.png)|
|![Mockup mosquetones](./images/mock-ups/hu-4-2.png)|
|El jugador dispone de un panel de inventario dividido por colores.  
Cada panel muestra las cuerdas disponibles con su longitud y número de mosquetones.  
Cuando el jugador hace clic sobre el botón de **añadir un mosquetón** a la cuerda más pequeña de un grupo de cuerdas de un color, el sistema la toma automáticamente y **consume un mosquetón** por cada interacción.  
No se solicita confirmación: cada clic representa directamente el gasto de un mosquetón asociado a la acción de tomar la cuerda.|

### HU-05: Cambio de turno automático ([ISSUE])
|Como jugador quiero que el sistema cambie automáticamente el turno al cumplirse las condiciones de cierre para mantener el flujo de la partida.|
|-----|
|![Mockup cambio de turno](./images/mock-ups/hu-5.png)|
|El sistema cambia automáticamente el turno tras tomar una cuerda al preparar, completar la tercera escalada válida, quedarse sin cuerdas tras una escalada válida, alcanzar tres intentos fallidos por falta de color o plantarse. Las caídas se resuelven según la HU-13. El jugador saliente pasa a `WAITING` y el siguiente pasa a `ACTIVE`.|


### HU-06: Validar escalada antes del movimiento ([ISSUE](https://github.com/orgs/gii-is-DP1/projects/250/views/1?pane=issue&itemId=117605970&issue=gii-is-DP1%7CDP1-2024-2025--l5-03%7C347))
|Como jugador quiero que el sistema valide si una cuerda es válida para escalar antes de mover al personaje para evitar movimientos inválidos.|
|-----|
|El jugador selecciona únicamente una presa destino, y el sistema comprueba automáticamente el color y la longitud de la cuerda antes de permitir el movimiento del escalador.|

### HU-07: Mostrar motivo de fallo de escalada ([ISSUE](https://github.com/orgs/gii-is-DP1/projects/250/views/1?pane=issue&itemId=117605982&issue=gii-is-DP1%7CDP1-2024-2025--l5-03%7C348))
|Como jugador quiero que el sistema me indique por qué ha fallado una escalada para entender la regla aplicada.|
|-----|
|![Mockup fallo](./images/mock-ups/hu-7.png)|
|Si la escalada falla, se muestra un mensaje emergente explicando si fue por longitud, color o presa ocupada.|

### HU-08: Encadenar hasta tres escaladas válidas por turno ([ISSUE])
|Como jugador quiero poder encadenar hasta tres escaladas válidas para aprovechar las cuerdas que he preparado y decidir cuándo cerrar el turno.|
|-----|
|Cada movimiento válido, incluida la salida libre de la HU-14, cuenta para el límite de tres. La cuerda utilizada vuelve a la reserva. Mientras siga siendo su turno, el jugador puede continuar escalando o pulsar **End turn**. El turno acaba automáticamente tras el tercer movimiento válido o al quedarse sin cuerdas tras un movimiento válido. Los intentos fallidos por falta de color y las caídas siguen las reglas de la HU-12 y la HU-13.|

### HU-9: Impedir ocupar presa ya ocupada ([ISSUE](https://github.com/orgs/gii-is-DP1/projects/250/views/1?pane=issue&itemId=117606401&issue=gii-is-DP1%7CDP1-2024-2025--l5-03%7C350))
|Como jugador quiero que el sistema impida mover mi escalador a una presa ocupada para respetar las reglas de espacio.|
|-----|
|![Mockup ocupada](./images/mock-ups/hu-9.png)|
|Al intentar seleccionar una presa ya ocupada, el sistema lo bloquea y muestra un mensaje indicando que está ocupada.|

### HU-10: Plantarse al llegar al nivel superior ([ISSUE](https://github.com/orgs/gii-is-DP1/projects/250/views/1?pane=issue&itemId=117606464&issue=gii-is-DP1%7CDP1-2024-2025--l5-03%7C351))
|Como jugador quiero que el sistema me permita decidir cuándo plantarme al llegar al nivel superior para poder desencadenar el final de la partida estratégicamente.|
|-----|
|![Mockup plantarse](./images/mock-ups/hu-10.png)|
|El jugador pulsa un botón 'Plantarse' visible en todo momento. Esto activa el final de partida.|

### HU-11: Igualar turnos al final de partida ([ISSUE](https://github.com/orgs/gii-is-DP1/projects/250/views/1?pane=issue&itemId=117606503&issue=gii-is-DP1%7CDP1-2024-2025--l5-03%7C352))
|Como jugador quiero que el sistema garantice que todos los jugadores jueguen el mismo número de turnos tras el final para que la partida sea justa.|
|-----|
|![Mockup turnos finales](./images/mock-ups/hu-11.png)|
|El sistema lleva la cuenta de los turnos y, tras el plantado de un jugador, permite que el resto juegue una última ronda antes de declarar al ganador.|


### HU-12: Controlar errores consecutivos de escalada ([ISSUE])
|Como jugador quiero que el sistema controle mis intentos fallidos de escalada sin la cuerda de el hold para que mi turno termine automáticamente si fallo tres veces seguidas.|
|-----|
|![Mockup errores consecutivos](./images/mock-ups/hu-12.png)|
|Durante su turno, el jugador puede fallar una escalada hasta tres veces consecutivas. Estos fallos son si van a un hold del que no tienen cuerdas.  
Cada fallo aumenta un contador de errores.  
Al alcanzar tres fallos seguidos, el sistema muestra un mensaje indicando el fin del turno y cambia automáticamente al siguiente jugador.|

---

### HU-13: Caída por cuerda insuficiente ([ISSUE])
|Como jugador quiero que el sistema detecte cuando mi cuerda no llega a la presa destino y gestione automáticamente la caída según mi posición en la pared.|
|-----|
|![Mockup caída](./images/mock-ups/hu-13.png)|
|![Mockup caída2](./images/mock-ups/hu-13F2.png)|
|Si la distancia entre la presa actual y la presa destino supera la longitud de la cuerda usada, el jugador **cae automáticamente**.  
El sistema verifica si el jugador era el más alto:  
- Si no lo era, cambia su estado a `PREPARING` y le permite tomar una nueva cuerda.  
- Si lo era, pierde el turno.  
En ambos casos se muestra un mensaje con la causa de la caída.|

---

### HU-14: Movimiento libre en el primer nivel ([ISSUE])
|Como jugador quiero poder iniciar la escalada desde la base sin tener que preparar una cuerda.|
|-----|
|Al elegir Escalar por primera vez, el jugador puede moverse sin cuerda a una presa libre con altura ≤ 15.0. Este movimiento cuenta para el límite de la HU-08. Al completar la salida, el sistema marca `isStartLineCrossed = true`. Los movimientos siguientes requieren cuerda.|

### HU-15: Determinar automáticamente el ganador al finalizar la partida ([ISSUE])
|Como jugador quiero que el sistema determine automáticamente al ganador cuando todos los turnos finales se hayan completado para conocer el resultado sin intervención manual.|
|-----|
|![Mockup ganador](./images/mock-ups/hu-15.png)|
|Cuando todos los jugadores han completado su turno tras el plantado de un jugador, el sistema calcula automáticamente la altura alcanzada por cada uno y **declara ganador al jugador situado más alto**.  
En caso de empate, se aplica un criterio de desempate basado en el número de turnos o en los recursos restantes (cuerdas).  
El sistema muestra un mensaje emergente con el nombre del ganador y la posibilidad de **iniciar una nueva partida**.|

### HU-16: Recuperar cuerda al caer ([ISSUE])
|Como jugador quiero que el sistema devuelva automáticamente mi cuerda a la reserva del tablero cuando caigo, para que pueda volver a usarla más adelante.|
|-----|
|Cuando el jugador cae porque la cuerda no llega o falla la escalada, la cuerda usada se **devuelve automáticamente** al banco común (`Gameboard`).  
Esto permite mantener la coherencia del inventario de cuerdas y evitar pérdidas injustificadas de recursos.  
El sistema actualiza el estado de la partida y muestra un mensaje informativo sobre la caída y la devolución de la cuerda.|


## Diagrama conceptual del sistema

A continuación se muestra el diagrama de clases conceptual del proyecto *Rocódromo*, que representa los elementos principales del dominio del juego y sus relaciones.



```mermaid

classDiagram
class Match {
    code
    startDate
    endDate
    isPublic
    statusGame
    winners
    isFinalRound
}
class User {
    username
    password
    email
    number
    authority
}
class Stage {
    name
    bottomColors
    topColors
    level
}
class Hold {
    name
    holdColor
    isThereAPlayer
    isTargetHold
    position_x
    position_y
}
class Rope{
    name
    ropeColor
    length
    numberCarabiners
}
class Section{
    level
}
class GameBoard {}
class Player{
    username
    numberCarabiners
    lobbyState
    playerState
    numberTurns
    totalErrors
    isStartLineCrossed
    isSticked
    hasTakenRopeThisTurn
}
class Color {
    <<enumeration>>
    PURPLE
    RED 
    YELLOW 
    GREEN 
    BLUE   
}
class PlayerActions {
    <<enumeration>>
    PREPARING
    CLIMBING
    WAITING
    ACTIVE
}
class LobbyActions {
    <<enumeration>>
    NOT_READY
    READY
}
class StatusGame {
    <<enumeration>>
    IN_PROGRESS
    FINISHED
    NOT_STARTED
}

%% Relaciones principales
User "1" --> "0..*" Match : crea
Match "1" --> "1" User : tiene como creador

Match "1" --* "1" GameBoard : tiene
GameBoard "1" --> "1" Match : pertenece a

Match "1" --* "1..4" Player : tiene
Player "1" --> "1" Match : pertenece a

User "1" *-- "0..*" Player : juega con
Player "1" --> "1" User : pertenece a

Player "0..1" --> "0..1" Hold : ocupa
Hold "0..1" --> "0..1" Player : ocupado por

Hold "1" --> "1" Stage : pertenece a
Stage "1" --* "1..7" Hold : tiene

Stage "1" --> "1" Section : pertenece a
Section "1" --* "1..2" Stage : tiene

GameBoard "1" --* "1..20" Rope : contiene
Rope "1" --> "1" GameBoard : pertenece a

GameBoard "1" --* "1..21" Hold : contiene
Hold "1" --> "1" GameBoard : pertenece a


    
```




## Reglas de Negocio

### R-01 Preparación del rocódromo
_La pared del rocódromo debe construirse con 6 tramos colocados en 3 niveles._

### R-02 Distribución de niveles
_Cada nivel consta de exactamente 2 tramos._

### R-03 Organización de cuerdas
_Las cuerdas están agrupadas por color y ordenadas por longitud._

### R-04 Acciones por turno
_Cada jugador puede realizar solo una acción por turno: preparar o escalar._

### R-05 Límite de escaladas por turno
_Un jugador puede realizar hasta tres movimientos válidos por turno, incluida la salida libre. Cada movimiento posterior requiere cuerda. Tras un movimiento válido, puede terminar el turno voluntariamente. El turno se cierra al tercer movimiento válido o si se queda sin cuerdas._

### R-06 Límite de preparación
_La acción de preparar solo permite obtener una cuerda por turno._

### R-07 Límite de inventario
_Un jugador solo puede almacenar un máximo de 3 cuerdas._

### R-08 Gestión de inventario lleno
_Si un jugador intenta tomar una nueva cuerda con el inventario lleno, debe devolver una previamente._

### R-09 Cuerda más corta disponible
_El jugador solo puede tomar la cuerda más corta del color deseado._

### R-10 Pago por cuerda más larga
_El jugador puede pagar un mosquetón por cada cuerda más corta que desea omitir._

### R-11 Coincidencia de color
_La cuerda usada debe coincidir en color con la sección de la presa destino._

### R-12 Longitud suficiente
_La cuerda debe tener longitud suficiente para alcanzar la presa destino desde la presa origen._

### R-13 Validación de escalada
_La escalada es válida solo si se cumple longitud, color y ausencia de bloqueo._

### R-14 Compensación por fallo
_Si el jugador falla una escalada y no es el más alto, puede tomar una cuerda como compensación._

### R-15 Ocupación de presas
_No se puede mover a una presa ya ocupada por otro jugador._

### R-16 Paso por presas ocupadas
_Se permite trazar cuerdas por presas ocupadas, pero no terminar en ellas._

### R-17 Plantarse
_Un jugador puede plantarse voluntariamente al llegar al tercer nivel._

### R-18 Turnos iguales tras plantarse
_Todos los jugadores deben jugar el mismo número de turnos después de que alguien se plante._

### R-19 Determinar ganador
_El ganador es el jugador que finaliza más alto en la pared._


