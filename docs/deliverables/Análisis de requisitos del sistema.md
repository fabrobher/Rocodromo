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
 ### HU-(ISSUE#ID): Nombre ([Enlace a la Issue asociada a la historia de usuario]()
|Descripción de la historia siguiendo el esquema:  "Como <rol> quiero que el sistema <funcionalidad>  para poder <objetivo/beneficio>."| 
|-----|
|Mockups (prototipos en formato imagen de baja fidelidad) de la interfaz de usuario del sistema|
|Decripción de las interacciones concretas a realizar con la interfaz de usuario del sistema para lleva a cabo la historia. |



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


