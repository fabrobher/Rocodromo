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
4. **Plantarse.** Durante su turno, cualquier jugador situado en una presa del tercer nivel puede pulsar **To stick** para iniciar la ronda final.
5. **Ronda final.** Los demás completan los turnos necesarios para igualar el total del jugador que se plantó.

## Duración estimada de las partidas

- La duración media de una partida es de 10 minutos, aunque puede variar ligeramente según el número de jugadores y su experiencia.

## Condiciones de finalización de la partida

- La partida finaliza cuando los demás han alcanzado el número de turnos completados por quien se plantó, contando el turno en que lo hizo.

## Criterios de victoria

- Gana quien termine en el nivel más alto y, dentro de ese nivel, en la presa de mayor altura.
- Si dos o más jugadores terminan en el mismo nivel y a la misma altura, comparten la victoria.



[Enlace al vídeo de explicación de las reglas del juego / partida jugada por el grupo](https://www.youtube.com/watch?v=AZe7UguvEoc)

## Tipos de Usuarios / Roles

**Jugador:** Usuario que participa en una partida de Rocódromo. Puede preparar su turno, escalar en la pared y tomar decisiones estratégicas. Cada jugador controla un escalador con el objetivo de llegar lo más alto posible.

**Administrador:** Usuario con permisos especiales que puede gestionar el sistema de juego. Se encarga de crear nuevas partidas, supervisar su correcto desarrollo y reiniciar el estado del sistema si es necesario.

## Historias de Usuario

Las historias describen los requisitos de la versión web. Las imágenes de los mockups pertenecen al diseño inicial.

 ### HU-01: Visualizar reserva de cuerdas ([ISSUE](https://github.com/orgs/gii-is-DP1/projects/250/views/1?pane=issue&itemId=117605609&issue=gii-is-DP1%7CDP1-2024-2025--l5-03%7C342))
|Como jugador, quiero visualizar la reserva de cuerdas ordenadas por color y longitud, para facilitar mi elección.| 
|-----|
|![Mockup acciones](./images/mock-ups/hu-1.png)|
|La reserva **Rope supply** se muestra debajo del tablero, centrada tanto con **Players** abierto como cerrado. Cada familia muestra cuerdas de menor a mayor longitud con nombre, longitud y mosquetones. El título y el nombre de cada cuerda usan el color del grupo.|

### HU-02: Seleccionar acción del turno ([ISSUE](https://github.com/orgs/gii-is-DP1/projects/250/views/1?pane=issue&itemId=117605636&issue=gii-is-DP1%7CDP1-2024-2025--l5-03%7C343))
|Como jugador quiero que el sistema me permita elegir entre preparar una cuerda o escalar para adaptar mi estrategia.|
|-----|
|![Mockup acciones](./images/mock-ups/hu-2.png)|
|En el turno propio aparecen **Preparing** y **Climbing** en el aviso superior. El jugador puede recorrer el tablero mientras elige.|

### HU-03: Gestionar inventario de cuerdas ([ISSUE](https://github.com/orgs/gii-is-DP1/projects/250/views/1?pane=issue&itemId=117605808&issue=gii-is-DP1%7CDP1-2024-2025--l5-03%7C344))
|Como jugador quiero que el sistema me permita gestionar el inventario de cuerdas para decidir cuáles conservar o devolver.|
|-----|
|![Mockup inventario](./images/mock-ups/hu-3.png)|
|![Mockup inventario](./images/mock-ups/hu-4-3.png)|

|El contador de la reserva muestra el espacio ocupado de las tres cuerdas posibles. Durante **Preparing**, **Return rope** devuelve la cuerda más corta del color elegido al banco común. Con el inventario lleno, se desactivan las opciones para tomar otra cuerda y se resaltan en su color los botones de los grupos que el jugador lleva.|

### HU-04: Obtener cuerda más larga pagando mosquetones ([ISSUE](https://github.com/orgs/gii-is-DP1/projects/250/views/1?pane=issue&itemId=117605853&issue=gii-is-DP1%7CDP1-2024-2025--l5-03%7C345))
|Como jugador quiero que el sistema me permita pagar mosquetones para obtener una cuerda más larga y así planificar mejor mis movimientos.|
|-----|
|![Mockup mosquetones](./images/mock-ups/hu-4.png)|
|![Mockup mosquetones](./images/mock-ups/hu-4-2.png)|
|**Add carabiner** coloca un mosquetón del jugador en la cuerda más corta disponible del color elegido. Cada mosquetón de esa cuerda permite saltar una posición en el grupo. La opción de tomar una cuerda más larga muestra la longitud y cuántas se omiten mediante **Skip**. Al tomar una cuerda, sus mosquetones pasan al inventario personal y termina el turno.|

### HU-05: Cambio de turno automático ([ISSUE])
|Como jugador quiero que el sistema cambie automáticamente el turno al cumplirse las condiciones de cierre para mantener el flujo de la partida.|
|-----|
|![Mockup cambio de turno](./images/mock-ups/hu-5.png)|
|El sistema cambia automáticamente el turno tras tomar una cuerda al preparar, completar la tercera escalada válida, quedarse sin cuerdas tras una escalada válida, alcanzar tres intentos fallidos por falta de color o plantarse. Las caídas se resuelven según la HU-13. El jugador saliente pasa a `WAITING` y el siguiente pasa a `ACTIVE`.|


### HU-06: Validar escalada antes del movimiento ([ISSUE](https://github.com/orgs/gii-is-DP1/projects/250/views/1?pane=issue&itemId=117605970&issue=gii-is-DP1%7CDP1-2024-2025--l5-03%7C347))
|Como jugador quiero que el sistema valide si una cuerda es válida para escalar antes de mover al personaje para evitar movimientos inválidos.|
|-----|
|Después de la salida gratuita, el jugador elige una presa libre. El sistema selecciona la cuerda más larga del inventario que coincida con el color de la presa y comprueba su longitud. El tablero muestra el color y la distancia al pasar el cursor sobre la presa.|

### HU-07: Mostrar motivo de fallo de escalada ([ISSUE](https://github.com/orgs/gii-is-DP1/projects/250/views/1?pane=issue&itemId=117605982&issue=gii-is-DP1%7CDP1-2024-2025--l5-03%7C348))
|Como jugador quiero que el sistema me indique por qué ha fallado una escalada para entender la regla aplicada.|
|-----|
|![Mockup fallo](./images/mock-ups/hu-7.png)|
|Si la escalada falla, se muestra un mensaje emergente explicando si fue por longitud, color o presa ocupada.|

### HU-08: Encadenar hasta tres escaladas válidas por turno ([ISSUE])
|Como jugador quiero poder encadenar hasta tres escaladas válidas para aprovechar las cuerdas que he preparado y decidir cuándo cerrar el turno.|
|-----|
|Cada movimiento válido, incluida la salida libre de la HU-14, cuenta para el límite de tres. La cuerda utilizada vuelve a la reserva. Mientras siga siendo su turno, el jugador puede continuar escalando o pulsar **End turn**. El turno acaba automáticamente tras el tercer movimiento válido o al quedarse sin cuerdas tras un movimiento válido. Los intentos fallidos por falta de color y las caídas siguen las reglas de la HU-12 y la HU-13.|

### HU-09: Impedir ocupar presa ya ocupada ([ISSUE](https://github.com/orgs/gii-is-DP1/projects/250/views/1?pane=issue&itemId=117606401&issue=gii-is-DP1%7CDP1-2024-2025--l5-03%7C350))
|Como jugador quiero que el sistema impida mover mi escalador a una presa ocupada para respetar las reglas de espacio.|
|-----|
|![Mockup ocupada](./images/mock-ups/hu-9.png)|
|Al intentar seleccionar una presa ya ocupada, el sistema lo bloquea y muestra un mensaje indicando que está ocupada.|

### HU-10: Plantarse al llegar al nivel superior ([ISSUE](https://github.com/orgs/gii-is-DP1/projects/250/views/1?pane=issue&itemId=117606464&issue=gii-is-DP1%7CDP1-2024-2025--l5-03%7C351))
|Como jugador quiero que el sistema me permita decidir cuándo plantarme al llegar al nivel superior para poder desencadenar el final de la partida estratégicamente.|
|-----|
|![Mockup plantarse](./images/mock-ups/hu-10.png)|
|**To stick** activa la ronda final solo durante el turno propio, desde una presa del tercer nivel y mientras la ronda final siga sin iniciar.|

### HU-11: Igualar turnos al final de partida ([ISSUE](https://github.com/orgs/gii-is-DP1/projects/250/views/1?pane=issue&itemId=117606503&issue=gii-is-DP1%7CDP1-2024-2025--l5-03%7C352))
|Como jugador quiero que el sistema garantice que todos los jugadores jueguen el mismo número de turnos tras el final para que la partida sea justa.|
|-----|
|![Mockup turnos finales](./images/mock-ups/hu-11.png)|
|Al plantarse un jugador, el sistema fija como objetivo su número de turnos, incluido el que acaba de cerrar. Los demás juegan hasta alcanzar ese total.|


### HU-12: Controlar errores consecutivos de escalada ([ISSUE])
|Como jugador quiero que se cuenten mis intentos de escalar sin una cuerda del color de la presa para saber cuándo perderé el turno.|
|-----|
|![Mockup errores consecutivos](./images/mock-ups/hu-12.png)|
|Un intento sin cuerda del color necesario aumenta el contador. Una escalada válida lo reinicia. Al acumular tres intentos de este tipo, el sistema muestra el motivo y cede el turno.|

---

### HU-13: Caída por cuerda insuficiente ([ISSUE])
|Como jugador quiero que el sistema detecte cuando mi cuerda no llega a la presa destino y gestione automáticamente la caída según mi posición en la pared.|
|-----|
|![Mockup caída](./images/mock-ups/hu-13.png)|
|![Mockup caída2](./images/mock-ups/hu-13F2.png)|
|Si la cuerda es demasiado corta, el jugador permanece en su presa y la cuerda vuelve a la reserva. Si hay alguien más alto, pasa a `PREPARING` y puede tomar una cuerda. Si va en cabeza, también cuando comparte la mayor altura, cede el turno. El sistema muestra el motivo de la caída.|

---

### HU-14: Movimiento libre en el primer nivel ([ISSUE])
|Como jugador quiero poder iniciar la escalada desde la base sin tener que preparar una cuerda.|
|-----|
|Al elegir Escalar por primera vez, el jugador puede moverse sin cuerda a una presa libre con altura ≤ 15.0. Este movimiento cuenta para el límite de la HU-08. Al completar la salida, el sistema marca `isStartLineCrossed = true`. Los movimientos siguientes requieren cuerda.|

### HU-15: Determinar automáticamente el ganador al finalizar la partida ([ISSUE])
|Como jugador quiero que el sistema determine automáticamente al ganador cuando todos los turnos finales se hayan completado para conocer el resultado sin intervención manual.|
|-----|
|![Mockup ganador](./images/mock-ups/hu-15.png)|
|Cuando se alcanza el número de turnos de la ronda final, el sistema compara el nivel y la altura de la presa final. La pantalla de resultados muestra un ganador o varios si empatan en ambos valores.|

### HU-16: Recuperar cuerda al caer ([ISSUE])
|Como jugador quiero que el sistema devuelva automáticamente mi cuerda a la reserva del tablero cuando caigo, para que pueda volver a usarla más adelante.|
|-----|
|Si la cuerda no alcanza la presa, el sistema la devuelve a la reserva común (`Gameboard`) y aplica la consecuencia indicada en la HU-13. La cuerda también vuelve a la reserva tras una escalada válida.|

### HU-17. Consultar el turno y cederlo voluntariamente

Como jugador, quiero saber en todo momento de quién es el turno y disponer de un control para ceder el mío.

- El aviso permanece visible al desplazarse y muestra **Your turn** al jugador activo, o su nombre al resto.
- **End turn** se muestra en rojo encima del tablero y debajo de la lista de **Players**. Está disponible durante **Preparing**, incluso sin tomar cuerda, y durante **Climbing** después de una escalada válida si el turno sigue activo.

### HU-18. Entrar en una partida desde la sala de espera

Como jugador, quiero ver cuántos participantes han entrado y quiénes están listos para empezar juntos.

- La sala muestra los participantes, sus estados y la capacidad de cuatro jugadores. En partidas privadas ofrece un botón para copiar el código.
- **Ready** y **Not Ready** cambian el estado propio. Con un mínimo de dos participantes y todos listos, comienza una cuenta atrás de cinco segundos. Al completar el arranque, la aplicación abre el tablero.

### HU-19. Consultar el manual de la versión web

Como visitante o jugador, quiero aprender las reglas y reconocer los controles que veré al jugar.

- La navegación incluye **Manual**, junto a **Matches** al iniciar sesión. La ruta `/manual` es pública.
- El manual permite elegir entre español, inglés y francés. La dirección conserva el idioma elegido para poder abrirlo de nuevo o compartirlo.
- El manual explica la sala de espera, el turno, el equipo, la escalada, las caídas y la ronda final. Incluye un índice por secciones y un acceso a **Matches** para usuarios autenticados o a **Login** para visitantes.

### Requisitos de interfaz

- La sala de espera agrupa participantes, preparación e invitación. El panel plegable **Players** identifica al jugador activo y muestra sus turnos, mosquetones y cuerdas.
- La reserva permanece centrada al abrir o cerrar **Players** y adapta sus columnas al ancho disponible. El frontal React usa la tipografía American Typewriter.
- **View matches** abre el listado desde la portada. Las tarjetas identifican el estado con una etiqueta y un color: ámbar para partidas sin empezar, azul para partidas en curso y violeta para partidas terminadas.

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
    turnsToEnd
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
    climbsThisTurn
    totalErrors
    isStartLineCrossed
    isSticked
    hasTakenRopeThisTurn
}
class Color {
    <<enumeration>>
    PURPLE
    RED 
    ORANGE
    GREEN 
    BLUE
    GRAY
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
_La reserva inicial contiene cuatro cuerdas por cada uno de los cinco colores. Las cuerdas se agrupan por color y se ordenan de menor a mayor longitud._

### R-04 Acciones por turno
_El jugador elige preparar o escalar al empezar su turno. Una caída de un jugador que va por detrás puede cambiar su estado de escalar a preparar._

### R-05 Límite de escaladas por turno
_Un jugador puede realizar hasta tres movimientos válidos por turno, incluida la salida libre. Cada movimiento posterior requiere cuerda. Tras un movimiento válido, puede terminar el turno voluntariamente. El turno se cierra al tercer movimiento válido o si se queda sin cuerdas._

### R-06 Límite de preparación
_Durante la preparación se puede tomar una cuerda como máximo. Tomarla cede el turno automáticamente. También se puede ceder el turno con **End turn**._

### R-07 Límite de inventario
_Un jugador solo puede almacenar un máximo de 3 cuerdas._

### R-08 Gestión de inventario lleno
_Si un jugador intenta tomar una nueva cuerda con el inventario lleno, debe devolver una previamente._

### R-09 Cuerda más corta disponible
_La opción **Take shortest** toma la cuerda más corta disponible del color elegido. Para obtener una más larga se aplica la R-10._

### R-10 Pago por cuerda más larga
_Cada mosquetón colocado en la cuerda más corta disponible permite saltar una posición. Al tomar una cuerda, el jugador recibe los mosquetones que lleva._

### R-11 Coincidencia de color
_Después de la salida gratuita, el sistema usa la cuerda más larga del inventario cuyo color coincide con el de la presa de destino._

### R-12 Longitud suficiente
_La cuerda debe tener longitud suficiente para alcanzar la presa destino desde la presa origen._

### R-13 Validación de escalada
_La salida gratuita requiere una presa libre a 15 m de altura o menos. Las escaladas posteriores requieren una presa libre y una cuerda del mismo color con longitud suficiente._

### R-14 Compensación por fallo
_Si falla por longitud insuficiente y hay alguien más alto, pasa a preparar y puede tomar una cuerda de compensación. Si comparte el primer puesto o va en cabeza, cede el turno._

### R-15 Ocupación de presas
_No se puede mover a una presa ya ocupada por otro jugador._

### R-16 Paso por presas ocupadas
_Se permite trazar cuerdas por presas ocupadas, pero no terminar en ellas._

### R-17 Plantarse
_Un jugador puede plantarse en su turno desde una presa del tercer nivel, siempre que la ronda final siga sin iniciar._

### R-18 Turnos iguales tras plantarse
_El total de turnos de quien se planta, incluido el turno en que lo hace, fija el objetivo de los demás._

### R-19 Determinar ganador
_Gana quien termina en el nivel más alto y a mayor altura dentro de ese nivel. Si varios igualan ambos valores, comparten la victoria._


