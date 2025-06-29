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



[Enlace al vídeo de explicación de las reglas del juego / partida jugada por el grupo](http://youtube.com)

## Tipos de Usuarios / Roles

**Jugador:** Usuario que participa en una partida de Rocódromo. Puede preparar su turno, escalar en la pared y tomar decisiones estratégicas. Cada jugador controla un escalador con el objetivo de llegar lo más alto posible.

**Administrador:** Usuario con permisos especiales que puede gestionar el sistema de juego. Se encarga de crear nuevas partidas, supervisar su correcto desarrollo y reiniciar el estado del sistema si es necesario.

## Historias de Usuario

A continuación se definen  todas las historias de usuario a implementar:
_Os recomentamos usar la siguiente plantilla de contenidos que usa un formato tabular:_

 ### HU-01: Visualizar reserva de cuerdas ([Enlace a la Issue asociada a la historia de usuario]()
|Como jugador, quiero visualizar la reserva de cuerdas ordenadas por color y longitud, para facilitar mi elección.| 
|-----|
|Mockups (prototipos en formato imagen de baja fidelidad) de la interfaz de usuario del sistema|
|Al abrir el menú de cuerdas, se muestra un panel con columnas por color y orden descendente de longitud; se puede seleccionar una cuerda haciendo clic sobre ella. |

### HU-02: Seleccionar acción del turno ([Enlace a la Issue asociada a la historia de usuario]())
|Como jugador quiero que el sistema me permita elegir entre preparar una cuerda o escalar para adaptar mi estrategia.|
|-----|
|![Mockup acciones](mockups/hu-2.png)|
|Se muestran dos botones: 'Preparar cuerda' y 'Escalar'. Al pulsar uno, se activa la funcionalidad correspondiente.|

### HU-03: Gestionar inventario de cuerdas ([Enlace a la Issue asociada a la historia de usuario]())
|Como jugador quiero que el sistema me permita gestionar el inventario de cuerdas para decidir cuáles conservar o devolver.|
|-----|
|![Mockup inventario](mockups/hu-3.png)|
|El jugador ve un panel con las 3 cuerdas actuales, puede hacer clic en una para descartarla si quiere recoger una nueva.|

### HU-04: Obtener cuerda más larga pagando mosquetones ([Enlace a la Issue asociada a la historia de usuario]())
|Como jugador quiero que el sistema me permita pagar mosquetones para obtener una cuerda más larga y así planificar mejor mis movimientos.|
|-----|
|![Mockup mosquetones](mockups/hu-4.png)|
|El jugador hace clic en la cuerda deseada y el sistema le pregunta si quiere gastar X mosquetones para obtenerla. Confirma o cancela.|

### HU-05: Declarar presa destino ([Enlace a la Issue asociada a la historia de usuario]())
|Como jugador quiero que el sistema me permita declarar una presa destino sin medir distancias para mantener la experiencia original.|
|-----|
|![Mockup presa](mockups/hu-5.png)|
|El jugador selecciona una presa en la pared como destino. No se muestra distancia; se valida al confirmar.|

### HU-06: Validar escalada antes del movimiento ([Enlace a la Issue asociada a la historia de usuario]())
|Como jugador quiero que el sistema valide si una cuerda es válida para escalar antes de mover al personaje para evitar movimientos inválidos.|
|-----|
|![Mockup validación](mockups/hu-6.png)|
|Tras seleccionar origen y destino, el sistema comprueba color y longitud antes de permitir mover al escalador.|

### HU-07: Mostrar motivo de fallo de escalada ([Enlace a la Issue asociada a la historia de usuario]())
|Como jugador quiero que el sistema me indique por qué ha fallado una escalada para entender la regla aplicada.|
|-----|
|![Mockup fallo](mockups/hu-7.png)|
|Si la escalada falla, se muestra un mensaje emergente explicando si fue por longitud, color o presa ocupada.|

### HU-08: Realizar múltiples escaladas por turno ([Enlace a la Issue asociada a la historia de usuario]())
|Como jugador quiero que el sistema me permita hacer varias escaladas si tengo cuerdas disponibles para maximizar mi progreso.|
|-----|
|![Mockup múltiples movimientos](mockups/hu-8.png)|
|Después de una escalada válida, si hay cuerdas, el botón 'Escalar otra vez' aparece hasta que se usen las 3 posibles.|

### HU-9: Impedir ocupar presa ya ocupada ([Enlace a la Issue asociada a la historia de usuario]())
|Como jugador quiero que el sistema impida mover mi escalador a una presa ocupada para respetar las reglas de espacio.|
|-----|
|![Mockup ocupada](mockups/hu-10.png)|
|Al intentar seleccionar una presa ya ocupada, el sistema lo bloquea y muestra un mensaje indicando que está ocupada.|

### HU-10: Plantarse al llegar al nivel superior ([Enlace a la Issue asociada a la historia de usuario]())
|Como jugador quiero que el sistema me permita decidir cuándo plantarme al llegar al nivel superior para poder desencadenar el final de la partida estratégicamente.|
|-----|
|![Mockup plantarse](mockups/hu-10.png)|
|El jugador pulsa un botón 'Plantarse' visible solo cuando su escalador está en el tercer nivel. Esto activa el final de partida.|

### HU-11: Igualar turnos al final de partida ([Enlace a la Issue asociada a la historia de usuario]())
|Como jugador quiero que el sistema garantice que todos los jugadores jueguen el mismo número de turnos tras el final para que la partida sea justa.|
|-----|
|![Mockup turnos finales](mockups/hu-11.png)|
|El sistema lleva la cuenta de los turnos y, tras el plantado de un jugador, permite que el resto juegue una última ronda antes de declarar al ganador.|

## Diagrama conceptual del sistema

A continuación se muestra el diagrama de clases conceptual del proyecto *Rocódromo*, que representa los elementos principales del dominio del juego y sus relaciones.



```mermaid

classDiagram
    %% Clases principales
    class Match {
        code
        startDate
        endDate
        isPublic
        
    }

    class User {
        username
        password
        authority
        email
        numero
        isSticked
        playerState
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
        position_x
        position_y

    }

    class Carabiner{
        name
    }
    class Rope{
        name
        ropeColor
        length
        isCarabined
    }

    class Section{
        level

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
    }




    class GameBoard {
    }


    



    %% Relaciones  Gameboard 
    GameBoard "1" --* "1..20" Rope :  contiene
    GameBoard "1" --* "0..8"  Carabiner:  contiene
    GameBoard "1" --* "1..3" Section :  contiene
    
    %% Relaciones Match
    Match "1" --> "2..*" User : juega
    Match "1" --*"1" GameBoard : tiene

    %% Relaciones Hold
    Hold "1" <|--|> "1" User : ocupa

    %% Relaciones Section
    Section "1" --* "1..2" Stage :  tiene

    %% Relaciones Stage
    Stage "1" --* "1..7" Hold :  tiene

    %% Realaciones Rope
    Rope "1" --* "0..*" Carabiner :  tiene


    %% Relaciones User
    User "1" --o "0..3" Rope: tiene
    User "1" --o "0..*" Carabiner: tiene
    User "1..*" -- >"1" Match : crea

    
```




## Reglas de Negocio
### R-< X > < Nombre Regla de negocio >
_< Descripción de la restricción a imponer >_

_Ej:_ 
### R1 – Diagnósticos imposibles
El diagnóstico debe estar asociado a una enfermedad que es compatible con el tipo de mascota de su visita relacionada. Por ejemplo, no podemos establecer como enfermedad diagnosticada una otitis cuando la visita está asociada a una mascota que es un pez, porque éstos no tienen orejas ni oídos (y por tanto no será uno de los tipos de mascota asociados a la enfermedad otitis en el vademecum).

…

_Muchas de las reglas del juego se transformarán en nuestro caso en reglas de negocio, por ejemplo, “la carta X solo podrá jugarse en la ronda Y si en la ronda anterior se jugó la carta Z”, o “en caso de que un jugador quede eliminado el turno cambia de sentido”_


