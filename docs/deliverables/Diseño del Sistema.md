# Documento de diseño del sistema



## Introducción

El sistema desarrollado permite gestionar partidas de un juego de escalada deportiva en rocódromo, donde los jugadores deben avanzar por un tablero vertical formado por secciones, tramos y presas de diferentes colores. Este proyecto tiene como objetivo simular digitalmente la experiencia de una partida de escalada estratégica, aportando valor tanto desde el punto de vista lúdico como educativo.

Con su implementación se pretende ofrecer un sistema robusto y automatizado para crear, personalizar y controlar partidas entre múltiples jugadores, validando reglas internas del juego y ofreciendo una experiencia interactiva y competitiva.

### Objetivos del sistema
- Generar automáticamente un tablero válido según reglas específicas (como no repetir colores entre niveles).
- Gestionar dinámicamente el turno de cada jugador y el progreso de la partida.
- Evaluar y decidir el final del juego de forma automática.
- Facilitar el seguimiento del estado de cada jugador: su posición, sus cuerdas, su estado de escalada, etc.

### Participantes y desarrollo de la partida
Una partida puede jugarse entre un mínimo de **2 jugadores** y un máximo de **4 jugadores**, cada uno representado por un objeto `Player` asociado a un `User`.

El desarrollo de la partida consiste en turnos alternos en los que los jugadores escalan el muro del rocódromo utilizando sus cuerdas disponibles y tomando decisiones sobre si continuar, descansar o "plantarse" (`ToStick`). El muro está dividido en tres niveles, y cada nivel tiene dos secciones con tramos (`Stages`) configurados automáticamente al crear la partida.

### Duración y finalización
La duración de una partida depende del número de jugadores y de sus decisiones estratégicas, pero suele concluir en aproximadamente **10 a 15 minutos**.

Un jugador situado en una presa del tercer nivel puede plantarse durante su turno. Su turno se cierra y su total de turnos completados fija el objetivo de la ronda final. La partida termina cuando el resto alcanza ese total.

### Criterio de victoria
El servicio compara el nivel de la presa final y, dentro de ese nivel, su coordenada vertical. Todos los jugadores que igualan el mejor nivel y la mejor altura aparecen como ganadores en la pantalla de resultados.

[Enlace al vídeo de explicación de las reglas del juego / partida jugada por el grupo](http://youtube.com)

## Diagrama(s) UML:

### Diagrama de Dominio/Diseño




```mermaid
classDiagram
direction TB

%% ========== ENTIDADES PRINCIPALES ==========
class BaseEntity {
  <<abstract>>
  - id : Integer
  - version : Integer
}

class User {
  <<Entity>>
  - username : String [@NotBlank, unique]
  - password : String [@NotBlank, size(min=4)]
  - email : String [@Email, unique]
  - phone : String [unique]
  - authority : Authority [@NotNull]
}

class Match {
  <<Entity>>
  - code : String [@NotBlank, unique, length(6..12)]
  - name : String [@NotBlank]
  - startDate : LocalDateTime [@PastOrPresent]
  - endDate : LocalDateTime [@FutureOrPresent, nullable]
  - isPublic : Boolean [@NotNull]
  - statusGame : StatusGame [@NotNull]
  - isFinalRound : Boolean [default=false]
  - turnsToEnd : Integer [nullable]
  - winners : List~String~
}

class Player {
  <<Entity>>
  - numberCarabiners : Integer [@Min(0)]
  - playerState : PlayerActions [@NotNull]
  - lobbyState : LobbyActions [@NotNull]
  - numberTurns : Integer [@Min(0)]
  - climbsThisTurn : Integer [default=0]
  - totalErrors : Integer [@Min(0), @Max(3)]
  - isStartLineCrossed : Boolean [default=false]
  - isSticked : Boolean [default=false]
  - hasTakenRopeThisTurn : Boolean [default=false]
}

class Gameboard {
  <<Entity>>
  - id : Integer
  - name : String
}

class Rope {
  <<Entity>>
  - name : String [@NotBlank]
  - ropeColor : Color [@NotNull]
  - length : Double [@Positive]
  - numberCarabiners : Integer [@Min(0)]
}

class Section {
  <<Entity>>
  - level : Integer [@Range(1,3)]
}

class Stage {
  <<Entity>>
  - name : String [@NotBlank]
  - level : Integer [@Range(1,3)]
  - bottomColors : List~Color~
  - topColors : List~Color~
}

class Hold {
  <<Entity>>
  - name : String [@NotBlank]
  - holdColor : Color [@NotNull]
  - isThereAPlayer : Boolean [default=false]
  - isTargetHold : Boolean [default=false]
  - position_x : Double [@Positive]
  - position_y : Double [@Positive]
}

%% ========== ENUMERACIONES ==========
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
  NOT_STARTED
  IN_PROGRESS
  FINISHED
}

%% ========== RELACIONES ==========
User "1" --> "0..*" Match : crea
User "1" --> "0..*" Player : representa

Match "1" --> "1" Gameboard : contiene
Match "1" --> "1..4" Player : agrupa
Match "1" --> "1" User : creador

Player "1" --> "1" User : pertenece
Player "1" --> "1" Match : juegaEn
Player "1" --> "0..3" Rope : posee
Player "0..1" --> "0..1" Hold : ocupa

Gameboard "1" --> "1..3" Section : compone
Gameboard "1" --> "1..20" Rope : incluye

Section "1" --> "1..2" Stage : forma

Stage "1" --> "1..7" Hold : contiene
Hold "1" --> "1" Stage : pertenece

%% ========== HERENCIAS ==========
Match --|> BaseEntity
Player --|> BaseEntity
Gameboard --|> BaseEntity
Rope --|> BaseEntity
Section --|> BaseEntity
Stage --|> BaseEntity
Hold --|> BaseEntity
User --|> BaseEntity

%% ========== NOTAS ==========
note for Match "Representa una partida activa o finalizada, gestiona turnos y determina el ganador automáticamente."
note for Player "Modela el estado dinámico de un jugador durante la partida."
note for Hold "Cada presa pertenece a un Stage y puede estar ocupada por un jugador."
note for Rope "Recurso que pertenece al tablero o al inventario del jugador."
note for Gameboard "Tablero del juego con secciones, stages, holds y cuerdas."


```
_En este caso hemos vuelto a usar mermaid para crear el diagrama de dominio/diseño, pero recuerda que puedes usar cualquier otra herramienta que consideres oportuno para crear tus diagramas e inclurlos en este document como imagen tal y como se explica en [este tutorial](https://www.baeldung.com/ops/github-readme-insert-image)_

### Diagrama de Capas (incluyendo Controladores, Servicios y Repositorios)
_En esta sección debe proporcionar un diagrama UML de clases que describa el conjunto de controladores, servicios, y repositorios implementados, incluya la división en capas del sistema como paquetes horizontales tal y como se muestra en el siguiente ejemplo:_

![your-UML-diagram-name](http://www.plantuml.com/plantuml/proxy?cache=no&src=https://raw.githubusercontent.com/gii-is-DP1/group-project-seed/main/docs/diagrams/LayersUMLPackageDiagram.iuml)

_El diagrama debe especificar además las relaciones de uso entre controladores y servicios, entre servicios y servicios, y entre servicios y repositorios._
_Tal y como se muestra en el diagrama de ejemplo, para el caso de los repositorios se deben especificar las consultas personalizadas creadas (usando la signatura de su método asociado)._

_En este caso, como mermaid no soporta la definición de paquetes, hemos usado una [herramienta muy similar llamada plantUML}(https://www.plantuml.com/). Esta otra herramienta tiene un formulario para visualizar los diagramas previamente disponible en [https://www.plantuml.com/plantuml/uml/}(https://www.plantuml.com/plantuml/uml/). Lo que hemos hecho es preparar el diagrama en ese formulario, y una vez teníamos el diagrama lista, grabarlo en un fichero aparte dentro del propio repositorio, y enlazarlo con el formulario para que éste nos genera la imagen del diagrama usando una funcionalizad que nos permite especificar el código del diagrama a partir de una url. Por ejemplo, si accedes a esta url verás el editor con el código cargado a partir del fichero del repositorio original: [http://www.plantuml.com/plantuml/proxy?cache=no&src=https://raw.githubusercontent.com/gii-is-DP1/group-project-seed/main/docs/diagrams/LayersUMLPackageDiagram.iuml](http://www.plantuml.com/plantuml/proxy?cache=no&src=https://raw.githubusercontent.com/gii-is-DP1/group-project-seed/main/docs/diagrams/LayersUMLPackageDiagram.iuml)._

## Componentes de la interfaz

El [mockup inicial](images/Mock-up%20Rocodromo.png) recoge la primera distribución de la pantalla. La estructura de la versión web es la siguiente.

| Componente | Responsabilidad |
| --- | --- |
| `App` y `AppNavbar` | Definen las rutas y la navegación principal. **Manual** se sitúa junto a **Matches** al iniciar sesión. |
| `Home` y `MatchListing` | La portada enlaza a **Matches**. El listado muestra las tarjetas de partida con un color y una etiqueta de estado. |
| `GameManual` | Sirve la guía pública en `/manual` con un índice en español, inglés o francés. Enlaza a **Matches** o **Login** según la sesión. |
| `MatchLobby` | Presenta los participantes, cuántos están listos, la capacidad y la cuenta atrás de cinco segundos. En partidas privadas incluye la tarjeta de invitación con el código copiable. |
| `MatchPlay` y `TurnActionChoice` | Muestran el aviso persistente y los botones **Preparing** y **Climbing** cuando el jugador activo puede elegir. Gestionan las peticiones de juego y actualizan la vista con el estado de la API. |
| `GameboardView` | Presenta el muro, las presas y los escaladores. Al pasar el ratón, muestra el color, las coordenadas y la distancia a la presa desde la posición propia. |
| `PlayerArea` | Ofrece un panel derecho plegable con estado, turnos, mosquetones e inventario de cada participante. Aloja la segunda ubicación de **End turn**. |
| `RopeBoard` | Muestra la reserva centrada debajo del muro. Organiza las cuerdas por color y longitud, muestra el espacio del inventario y habilita las acciones de preparación según el turno. |
| `VictoryPage` | Presenta el resultado, los ganadores y los datos de cierre de la partida. |




## Documentación de las APIs
Se considerará parte del documento de diseño del sistema la documentación generada para las APIs, que debe incluir como mínimo, una descripción general de las distintas APIs/tags  proporcionadas. Una descripción de los distintos endpoints y operaciones soportadas. Y la especificación de las políticas de seguridad especificadas para cada endpoint y operación. Por ejemplo: “la operación POST sobre el endpoint /api/v1/game, debe realizarse por parte de un usuario autenticado como Player”.

Si lo desea puede aplicar la aproximación descrita en https://vmaks.github.io/2020/02/09/how-to-export-swagger-specification-as-html-or-word-document/ para generar una versión en formato Word de la especificación de la API generada por OpenAPI, colgarla en el propio repositorio y enlazarla en esta sección del documento.  En caso contrario debe asegurarse de que la interfaz de la documentación open-api de su aplicación está accesible, funciona correctamente, y está especificada conforme a las directrices descritas arriba.

## Patrones de diseño y arquitectónicos aplicados
Durante el desarrollo del sistema del rocódromo, se han aplicado distintos **patrones de diseño** con el objetivo de mejorar la **organización, mantenibilidad y extensibilidad del código**. Estos patrones han sido seleccionados en función de las necesidades específicas del dominio, como la construcción de estructuras complejas (tablero, secciones, jugadores), la generación dinámica de entidades o la reutilización de configuraciones.

En esta sección se describe el uso de cada patrón aplicado, incluyendo:
- Su tipo (de diseño o arquitectónico)
- El contexto en el que se ha utilizado
- Las clases o paquetes involucrados
- Las ventajas que ha aportado al proyecto

### Patrón: Builder
*Tipo*: de Diseño (documentado con `jpatterns`)

*Contexto de Aplicación*

El patrón Builder se ha utilizado para construir de forma controlada y flexible entidades complejas del dominio de la aplicación del rocódromo, como partidas (`Match`), tableros (`GameBoard`), secciones, tramos, presas, cuerdas y jugadores.

La lógica de creación está separada en distintas jerarquías de constructores específicos, lo que permite generar objetos con múltiples configuraciones (por ejemplo, 12 tipos distintos de tramos (`Stage`) con sus respectivas presas(`Hold`) ya asiganadas). 
Este patrón fue esencial para encapsular la lógica de generación automática del tablero (`GameBoard`) al iniciar una partida, permitiendo construir objetos paso a paso con validaciones de reglas del juego, como evitar coincidencias de colores entre niveles y asignar configuraciones específicas a secciones y jugadores.

El patrón está aplicado principalmente en los paquetes de cada componente bajo el sufijo `Builder` y está documentado con anotaciones `@BuilderPattern.Product` del proyecto .

*Clases o paquetes creados*

- `MatchBuilder`, `StandardMatchBuilder`, `AbstractMatchBuilder`, `MatchBuilderDirector`
- `SectionBuilder`, `AbstractSectionBuilder`, `ConcreteSectionBuilder`
- `StageBuilder`, `AbstractStageBuilder`, y las implementaciones `Stage1Builder` a `Stage12Builder`
- `HoldBuilder`, `AbstractHoldBuilder`, `ConcreteHoldBuilder`
- `RopeBuilder`, `AbstractRopeBuilder`, `ConcreteRopeBuilder`
- `PlayerBuilder`, `AbstractPlayerBuilder`, `ConcretePlayerBuilder`

*Ventajas alcanzadas al aplicar el patrón*

- Permite construir objetos complejos paso a paso de forma desacoplada.

- Encapsula las reglas de generación del juego en constructores reutilizables.
- Mejora la mantenibilidad del sistema al separar responsabilidades.
- Facilita futuras extensiones (nuevos tipos de `Stage`, reglas de colores, etc.) sin modificar las clases base.
- Reduce errores al centralizar la lógica de construcción en clases dedicadas.
- Mejora la legibilidad del código y respeta el principio de responsabilidad única (SRP).


### Patrón: Arquitectura en Capas (Controller - Service - Repository)
*Tipo*: Arquitectónico

*Contexto de Aplicación*

Durante el desarrollo del sistema del rocódromo se ha seguido una arquitectura clásica en capas para organizar la lógica de la aplicación. Este enfoque permite separar claramente las responsabilidades en el manejo de peticiones, lógica de negocio y acceso a datos, facilitando la mantenibilidad, escalabilidad y testeo del sistema.

Se ha aplicado sistemáticamente a todas las entidades principales del dominio, incluyendo `Match`, `Player`, `User`, `GameBoard`, `Section`, `Stage`, `Hold` y `Rope`.

La estructura típica por entidad es:

- `XController`: maneja las peticiones HTTP entrantes (capa de presentación)
- `XService`: contiene la lógica de negocio asociada a la entidad
- `XRepository`: expone el acceso a la base de datos mediante JPA

*Clases o paquetes creados (ejemplo con `Match`)*

- `MatchController.java`: recibe las solicitudes REST (GET, POST, PUT...), extrae parámetros y delega en el servicio.
- `MatchService.java`: implementa la lógica para crear partidas, validar jugadores, inicializar el GameBoard, etc.
- `MatchRepository.java`: extiende `JpaRepository<Match, Integer>`, proporcionando métodos CRUD y consultas personalizadas.

*Ventajas alcanzadas al aplicar el patrón*

- Separa completamente las responsabilidades entre presentación, negocio y persistencia.
- Permite reutilizar la lógica de negocio desde distintas interfaces (por ejemplo, REST o test).
- Facilita la escritura de tests unitarios e integración gracias al desacoplamiento.
- Cumple con los principios SOLID, especialmente el de responsabilidad única (SRP).
- Hace que el sistema sea extensible y comprensible para nuevos desarrolladores.
- La estructura en paquetes (`controller`, `service`, `repository`, `model`) refuerza la claridad arquitectónica.

Este patrón, aunque clásico, sigue siendo una de las mejores prácticas en aplicaciones Spring Boot modernas como esta.


### Patrón: Simplificación estructural con Lombok
*Tipo*: de Diseño (estructural / soporte)

*Contexto de Aplicación*

Durante el desarrollo de la aplicación del rocódromo se ha empleado ampliamente la librería [Project Lombok](https://projectlombok.org/) para reducir el código repetitivo (boilerplate) en las clases del modelo de dominio. Este enfoque permite centrarse en la lógica del sistema y evita la sobrecarga de métodos triviales generados manualmente.

Se ha aplicado en entidades como `Hold`, `Player`, `Match`, `Stage`, `User`, entre muchas otras, permitiendo mantener el código limpio y fácil de mantener.

*Anotaciones más utilizadas*

- `@Getter` y `@Setter`: genera automáticamente los métodos `getX()` y `setX()` para cada campo.

- `@NoArgsConstructor` y `@AllArgsConstructor`: genera constructores sin argumentos y con todos los argumentos.
- `@Builder`: permite aplicar el patrón Builder directamente a la clase, facilitando la construcción fluida.
- `@ToString`, `@EqualsAndHashCode`: mejora la representación textual y comparaciones entre objetos.

*Ejemplo aplicado en la clase `Hold`*

```java
@Getter
@Setter
@Entity
@Table(name = "holds")
@BuilderPattern.Product
public class Hold extends BaseEntity {
    private String name;
    private Color holdColor;
    private Boolean isThereAPlayer;
    private Boolean isTargetHold;
    private Double position_x;
    private Double position_y;
}
```

Con solo unas pocas anotaciones, se generan automáticamente:
- Todos los getters y setters
- Métodos `equals`, `hashCode`, `toString` (si se incluyen)
- Un constructor vacío y/o completo (si se añaden `@NoArgsConstructor` y `@AllArgsConstructor`)
- Opcionalmente un `builder()` si se añade `@Builder`

*Ventajas alcanzadas al aplicar el patrón

- Elimina la necesidad de escribir código repetitivo.
- Mejora la legibilidad del modelo de dominio.
- Facilita el mantenimiento y reduce el riesgo de errores humanos.
- Integra fácilmente con frameworks como JPA, Spring, y jpatterns.
- Refuerza principios como DRY (Don't Repeat Yourself) y SRP (Responsabilidad Única).

Aunque no es un patrón de diseño clásico como Builder o Strategy, el uso de Lombok se puede considerar un patrón estructural moderno que mejora la eficiencia del desarrollo.

### Patrón: Mapeo Objeto-Relacional con Jakarta Persistence (JPA)
*Tipo*: Arquitectónico

*Contexto de Aplicación*

Para representar y gestionar la persistencia de datos, la aplicación del rocódromo utiliza Jakarta Persistence (JPA), anteriormente conocida como Java Persistence API. Se ha aplicado a todas las entidades del modelo de dominio, como `Match`, `Player`, `Hold`, `Stage`, `User`, etc.

JPA permite mapear clases Java a tablas en una base de datos relacional, declarando sus relaciones, claves primarias, y restricciones directamente mediante anotaciones. Estas anotaciones estructuran la base de datos sin necesidad de escribir SQL manual, manteniendo el modelo de persistencia sincronizado con el modelo de objetos.

*Ejemplo 1: Clase `Match`*

```java
@OneToMany
@JoinTable(name = "matches_players")
private List<Player> players;

@OneToOne
@JoinColumn(name = "gameboard_id")
private GameBoard gameboard;
```

Aquí `Match`:
- Tiene una relación uno-a-muchos con `Player`, representada en la tabla intermedia `matches_players`
- Tiene una relación uno-a-uno con `GameBoard`, donde `gameboard_id` es una clave foránea

*Ejemplo 2: Clase `Hold`*

```java
@OneToOne(mappedBy = "currentHold")
private Player occupiedBy;

@Column(name = "is_target_hold")
private Boolean isTargetHold;
```

Aquí `Hold`:
- Está en una relación bidireccional uno-a-uno con `Player`
- Se utiliza `@Column` para especificar un nombre explícito para el campo en la base de datos

*Ventajas alcanzadas al aplicar JPA*

- El modelo de dominio se convierte automáticamente en el modelo de base de datos.
- Se evita escribir manualmente sentencias SQL para las operaciones básicas (CRUD).
- Las relaciones entre objetos se reflejan directamente como relaciones entre tablas (`@OneToOne`, `@ManyToOne`, etc.).
- Se mejora la mantenibilidad al centralizar la lógica de persistencia con las entidades.
- Facilita la navegación en el modelo de objetos como si fuera memoria, mientras JPA gestiona la sincronización con la base de datos.
- Permite integrar validaciones y restricciones directamente en el modelo con anotaciones adicionales (`@NotNull`, `@Size`, etc.).

En conjunto, el uso de Jakarta Persistence permite aplicar un patrón de persistencia sólido, desacoplado del motor de base de datos, y altamente integrado con Spring Data JPA.

## Decisiones de diseño
_En esta sección describiremos las decisiones de diseño que se han tomado a lo largo del desarrollo de la aplicación que vayan más allá de la mera aplicación de patrones de diseño o arquitectónicos._


### Decisión 1: Generación automática del tablero al iniciar la partida

#### Descripción del problema:

Era necesario implementar una funcionalidad que permitiera que, al iniciar una nueva partida (`Match`), se generara automáticamente el tablero de juego (`GameBoard`) sin intervención manual del usuario ni configuración desde el frontend. Esta generación debía incluir la creación de secciones (`Section`), tramos (`Stage`), presas (`Hold`) y cuerdas (`Rope`) de forma coherente con las reglas del juego (por ejemplo, sin coincidencia de colores entre niveles). El problema era decidir **dónde y cómo** encajar esa lógica de generación en el flujo de inicialización del sistema, asegurando encapsulamiento, mantenibilidad y compatibilidad con el modelo de dominio.

#### Alternativas de solución evaluadas:

*Alternativa A*: Generar el tablero desde el frontend o mediante un endpoint específico

*Ventajas:*

• Da flexibilidad al usuario para definir parámetros personalizados.

• Se desacopla la creación de la partida y del tablero.

*Inconvenientes:*

• Requiere más lógica en el frontend y coordinación con la API.

• Riesgo de errores si se crea una partida sin tablero o se desincronizan.

• Aumenta la complejidad del cliente.

---
*Alternativa B*: Generar el `GameBoard` dentro del servicio `MatchService`, justo al inicializar una partida.

*Ventajas:*

• Alta cohesión: el tablero está directamente ligado al ciclo de vida del `Match`.

• Se garantiza que toda partida válida tenga su `GameBoard`.

• Se oculta la complejidad de generación al frontend.

*Inconvenientes:*

• Introduce cierta lógica dentro del backend que puede crecer en complejidad si no se abstrae adecuadamente.

---

*Alternativa C*: Crear una clase `GameBoardBuilder` o usar el patrón Builder para encapsular toda la lógica de generación automática y delegarla desde `StandardMatchBuilder`.

*Ventajas:*

• Separa responsabilidades de construcción del tablero.

• Facilita las pruebas, reutilización y evolución de reglas de generación.

• Mantiene limpio el `MatchService`.

*Inconvenientes:*

• Requiere crear y mantener más clases.

• La curva de aprendizaje es mayor para desarrolladores nuevos.

*Justificación de la solución adoptada*

Seleccionamos la **Alternativa C**, encapsulando la lógica de generación automática del tablero dentro del patrón Builder (`GameBoardBuilder`), invocado desde `StandardMatchBuilder` al crear un `Match`. Esta solución permite que cada partida tenga automáticamente su tablero generado según las reglas de negocio (sin colores repetidos entre niveles, con cuerdas y secciones consistentes), sin necesidad de intervención del usuario.

Además, nos permite mantener la responsabilidad de construcción bien separada del servicio de negocio y preparar el sistema para posibles futuras reglas (dificultad, escenarios, tableros personalizados…). Esta opción cumple la separación de responsabilidades, mejora la mantenibilidad y hace que la lógica de generación sea testeable y extensible.


### Decisión 2: Modelado del rocódromo mediante secciones para diferenciar niveles

#### Descripción del problema:

Al modelar el tablero de juego (rocódromo), era necesario representar la estructura vertical de forma que se pudieran gestionar correctamente las reglas asociadas a los colores de los tramos (`Stages`) en cada nivel. El problema surge porque en el juego se establece que no puede haber coincidencia de colores entre la parte superior de un tramo y la parte inferior del siguiente nivel. Por tanto, se necesitaba una forma clara y estructurada de diferenciar los distintos niveles del rocódromo para validar estas condiciones.

#### Alternativas de solución evaluadas:

*Alternativa A: Modelar directamente el `GameBoard` como una lista plana de `Stages`.*

*Ventajas:*
- Modelo más simple a nivel de estructura de datos.
- Menor número de clases.

*Inconvenientes:*
- Dificulta la validación de reglas por nivel.
- Se pierde la agrupación lógica de `Stages` en secciones de juego.
- Se complica la generación automática controlada por nivel.

---
*Alternativa B: Introducir una clase intermedia `Section` que agrupe 2 `Stages` y contenga información del nivel.*

*Ventajas:*
- Se modela explícitamente la estructura jerárquica del rocódromo.
- Facilita las validaciones entre niveles (colores en top/bottom).
- Mejora la mantenibilidad y legibilidad del código.
- Permite extender la lógica por sección si fuera necesario (ej. zonas especiales).

*Inconvenientes:*
- Requiere una clase adicional y relaciones nuevas.
- Introduce un nivel más en el modelo de datos.

#### Justificación de la solución adoptada:

Se seleccionó la **Alternativa B**, implementando la clase `Section` como parte del modelo del `GameBoard`. Cada sección representa un nivel vertical e incluye dos tramos (`StageLeft` y `StageRight`). Esto permite organizar el rocódromo en tres niveles claros y facilita la validación de colores entre los `Stages` de secciones consecutivas. También mejora la comprensión del tablero y permite construirlo o visualizarlo como una estructura ordenada.

La solución adoptada ha demostrado ser eficaz tanto para la generación automática del tablero como para las comprobaciones internas del juego, y prepara el sistema para posibles ampliaciones del modelo (por ejemplo, validaciones por dificultad o tipo de zona).

### Decisión 3: Eliminación de la historia de usuario HU-05 “Declarar presa destino”

#### Descripción del problema:

Durante la fase de diseño se incluyó la historia de usuario **HU-05: Declarar presa destino**, cuyo objetivo era permitir que el jugador pudiera seleccionar una presa (*hold*) en el tablero como destino sin necesidad de medir distancias, manteniendo así la experiencia original del juego.  
La implementación de esta historia implicaba introducir nueva lógica en el backend y el frontend para gestionar la selección de la presa destino, validar si la distancia era alcanzable en función de las cuerdas del inventario y mantener un estado intermedio de “presa seleccionada” durante el turno del jugador.

Sin embargo, se observó que esta funcionalidad generaba una complejidad innecesaria en el flujo del juego, duplicando parte de la lógica existente y añadiendo validaciones redundantes sin aportar un valor significativo a la experiencia del jugador.

#### Alternativas de solución evaluadas:

*Alternativa A: Mantener la historia de usuario HU-05 y desarrollar la funcionalidad de selección de presa destino.*

*Ventajas:*
- Permite al jugador realizar una declaración explícita de la presa objetivo, lo que podría aumentar la sensación de control.
- Mantiene una fidelidad mayor respecto a la idea inicial de interacción por turnos.

*Inconvenientes:*
- Duplica la lógica de validación de movimientos ya existente.
- Añade complejidad tanto en la gestión del estado de la partida como en la interfaz de usuario.
- Requiere validaciones adicionales de distancia y de longitud de cuerda en cada selección.
- Dificulta el mantenimiento del código y el testeo de la funcionalidad.

---

*Alternativa B: Eliminar la historia de usuario HU-05 y simplificar la interacción del jugador.*

*Ventajas:*
- Simplifica significativamente la lógica del sistema, reduciendo los puntos de validación redundantes.
- Mantiene la experiencia de juego clara, ya que el jugador puede visualizar la distancia y el color de los *holds* directamente en el tablero.
- Aprovecha la información ya disponible en el inventario (longitud de cuerdas), eliminando la necesidad de una función específica de “declarar destino”.
- Reduce el número de estados intermedios y simplifica el flujo de turnos.

*Inconvenientes:*
- El jugador ya no realiza una acción explícita de declaración de destino, aunque la información necesaria para tomar decisiones sigue estando disponible visualmente.

#### Justificación de la solución adoptada:

Se adoptó la **Alternativa B**, eliminando la historia de usuario **HU-05**.  
El jugador puede observar en todo momento la **distancia visual** hacia los *holds* y el **color de cada presa**, así como consultar en su inventario las **longitudes de sus cuerdas**.  
De esta forma, la funcionalidad de “declarar presa destino” resulta redundante y su eliminación no afecta la jugabilidad, sino que **simplifica el desarrollo y mantenimiento del sistema**.

Esta decisión reduce la complejidad del código en ambas capas (frontend y backend), evita la gestión de estados adicionales y refuerza el principio de diseño **KISS (Keep It Simple, Stupid)**, manteniendo una experiencia fluida y clara para el jugador.  
Además, elimina posibles inconsistencias entre el cálculo de distancias, la disponibilidad de cuerdas y la validación de movimientos, contribuyendo a un sistema más estable y fácilmente ampliable en futuras iteraciones.


### Decisión 4: Simplificación de la interacción del jugador con el inventario de cuerdas

#### Descripción del problema:

La historia de usuario **HU-03: Gestionar inventario de cuerdas** tenía como objetivo permitir que el jugador decidiera qué cuerdas conservar o devolver.  
Inicialmente, el diseño contemplaba una gestión más detallada: el jugador debía seleccionar manualmente una cuerda específica para eliminarla antes de poder recoger una nueva. Este enfoque implicaba añadir lógica de selección individual en el frontend, validaciones en el backend y una gestión más compleja del estado del inventario.

Durante la implementación se identificó que este sistema generaba una experiencia de usuario poco fluida, además de aumentar la complejidad del código al mantener varias operaciones de eliminación y validación independientes por color y longitud de cuerda.

#### Alternativas de solución evaluadas:

*Alternativa A: Mantener la eliminación manual de cuerdas seleccionadas por el jugador.*

*Ventajas:*
- Ofrece control total sobre qué cuerda eliminar.
- Simula una gestión más realista del inventario.

*Inconvenientes:*
- Aumenta la complejidad de la interfaz (selección, confirmación y validación).
- Requiere manejar múltiples casos límite (inventario vacío, cuerda ya usada, etc.).
- Genera un flujo de juego más lento y menos intuitivo.

---

*Alternativa B: Simplificar la interacción eliminando automáticamente la cuerda más corta del color correspondiente.*

*Ventajas:*
- Interacción más directa y sencilla para el jugador.
- Reduce la complejidad del frontend y las validaciones del backend.
- Mantiene el equilibrio de juego, ya que la cuerda más corta suele ser la menos valiosa.
- Facilita la lectura del inventario y la toma de decisiones.

*Inconvenientes:*
- El jugador pierde la posibilidad de elegir qué cuerda específica eliminar.
- La eliminación automática puede no ser ideal en situaciones estratégicas muy concretas.

#### Justificación de la solución adoptada:

Se adoptó la **Alternativa B**. Al pulsar **Return rope** en la reserva durante **Preparing**, el sistema devuelve al banco común la cuerda más corta del color seleccionado que el jugador lleve. Con tres cuerdas en el inventario, se resaltan en su color los botones de los grupos que el jugador puede devolver. Esta acción libera espacio y permite continuar preparando el equipo.

La decisión optimiza tanto la usabilidad como la mantenibilidad del código, eliminando la necesidad de estados intermedios y reduciendo la lógica de validación.  
Siguiendo los principios de diseño **KISS (Keep It Simple, Stupid)** y **YAGNI (You Aren’t Gonna Need It)**, se prioriza una interacción clara, rápida y coherente con el resto de mecánicas del juego.

### Decisión 5: Gestión unificada de errores durante la partida mediante el backend y alertas en el frontend

#### Descripción del problema:

Durante las primeras versiones del sistema, los errores que se producían durante la partida —como movimientos no válidos, intentos fuera de turno o acciones no permitidas— no estaban gestionados de manera uniforme. En algunos casos, el control se realizaba parcialmente en el frontend, mientras que en otros se producían fallos sin retroalimentación clara para el jugador.  
Esto generaba inconsistencias en la experiencia de usuario y dificultaba el mantenimiento del código, ya que la lógica de validación y manejo de errores estaba distribuida entre distintas capas.

#### Alternativas de solución evaluadas:

*Alternativa A: Gestionar las validaciones y errores desde el frontend.*

*Ventajas:*
- Respuesta inmediata sin necesidad de comunicación con el servidor.
- Permite un control visual más flexible en la interfaz.

*Inconvenientes:*
- Duplica la lógica de validación (tanto en frontend como en backend).
- Riesgo de inconsistencias entre cliente y servidor.
- Mayor esfuerzo de mantenimiento al actualizar las reglas del juego.

---

*Alternativa B: Centralizar la gestión de errores en el backend y mostrar los mensajes mediante un `getErrorModal` en el frontend.*

*Ventajas:*
- Unifica la lógica de validación y evita duplicidad de reglas.
- Garantiza la coherencia entre el estado real del juego y la información mostrada al jugador.
- Facilita el mantenimiento del sistema y la depuración de errores.
- Mejora la experiencia del usuario al recibir mensajes claros y controlados directamente desde el backend.

*Inconvenientes:*
- Requiere comunicación constante con el servidor.
- Aumenta la dependencia entre backend y frontend para la gestión de feedback.

#### Justificación de la solución adoptada:

Se seleccionó la **Alternativa B**, centralizando toda la gestión de errores en el backend.  
Cada operación de juego (por ejemplo, movimientos de jugador, selección de presa o acción de plantarse) lanza excepciones controladas (`IllegalStateException`) que son capturadas por el frontend mediante un **`getErrorModal`**, el cual muestra mensajes descriptivos como:

> *“First climb is limited to holds at or below 15 meters. Choose a lower hold.”*  
> *“You don’t have any rope of color BLUE (2/3 failed attempts).”*  
> *“You failed 3 times in a row. Your turn ends!”*

Esta arquitectura permite que los errores se gestionen de forma predecible y uniforme, manteniendo la integridad del juego y ofreciendo al jugador información clara sobre las causas de cada acción no permitida.

En la resolución de una escalada, `@Transactional(noRollbackFor = IllegalStateException.class)` conserva efectos válidos asociados a algunos fallos, como incrementar el contador, devolver la cuerda o cambiar el turno. El frontend actualiza el estado de la partida, el tablero y la reserva tras resolver el intento.

La decisión se alinea con los principios **Single Source of Truth** y **Separation of Concerns**, al concentrar la lógica de validación en el backend y reservar el frontend para la presentación y comunicación visual de los errores mediante modales de alerta.

### Decisión 6: Centralización de la lógica de partida en la clase `MatchService`

#### Descripción del problema:

En las primeras fases del desarrollo, la lógica asociada a la gestión de partidas (`Match`) se encontraba distribuida entre diferentes capas y componentes del backend, principalmente en el `MatchController`, `MatchRepository` y en otras clases de servicio como `PlayerService`.  
Esto provocaba duplicidad de código, dificultades en el mantenimiento y una mayor complejidad al depurar o modificar funcionalidades relacionadas con el flujo de la partida, como el movimiento de jugadores, los turnos, la finalización de la partida o el manejo de errores durante el juego.

#### Alternativas de solución evaluadas:

*Alternativa A: Mantener la lógica distribuida entre varios servicios y controladores.*

*Ventajas:*
- Permite modularizar la lógica en funciones más pequeñas.
- Reduce la responsabilidad individual de cada clase.

*Inconvenientes:*
- Aumenta la dependencia entre clases.
- Dificulta el seguimiento del flujo de una partida.
- Genera duplicidades en validaciones y consultas al repositorio.
- Complica el mantenimiento y la refactorización del código.

---

*Alternativa B: Centralizar toda la lógica de gestión de partidas en un único servicio (`MatchService`).*

*Ventajas:*
- Facilita la trazabilidad y el mantenimiento del código.
- Evita duplicidades en validaciones y operaciones con partidas.
- Agrupa en un solo punto toda la lógica del ciclo de vida del `Match`: creación, edición, eliminación, movimientos, turnos y finalización.
- Mejora la legibilidad y la coherencia del sistema, aplicando el principio **Single Responsibility**.
- Simplifica la comunicación con el `MatchController`, que queda reducido a un rol de orquestación (solo recibe y envía respuestas).

*Inconvenientes:*
- `MatchService` concentra una mayor cantidad de lógica, aumentando su tamaño.
- Requiere una organización interna clara para mantener la cohesión y evitar sobrecarga de responsabilidades.

#### Justificación de la solución adoptada:

Se seleccionó la **Alternativa B**, consolidando toda la lógica relacionada con las partidas dentro de la clase **`MatchService`**.  
Este servicio ahora actúa como el **punto único de control** para todas las operaciones de la entidad `Match`, incluyendo:

- Creación, actualización y eliminación de partidas.  
- Gestión del flujo de turnos y estados de los jugadores.  
- Validación de movimientos y condiciones de victoria o derrota.  
- Control de errores y condiciones excepcionales dentro de la partida.  

Gracias a esta unificación, el `MatchController` se simplifica, limitándose a recibir las peticiones HTTP y delegarlas directamente en el `MatchService`. Esto mejora la organización del código, facilita las pruebas unitarias y reduce significativamente la posibilidad de errores por duplicación o inconsistencias.

Esta decisión sigue los principios de diseño **SRP (Single Responsibility Principle)** y **SoC (Separation of Concerns)**, mejorando la mantenibilidad y escalabilidad del sistema.

### Decisión 7: Incorporación del atributo `isStartLineCrossed` en la entidad `Player`

#### Descripción del problema:

En la adaptación web, el jugador puede moverse por primera vez desde la salida hasta una presa libre de altura igual o inferior a 15 metros sin usar cuerda. En el modelo inicial, todos los movimientos requerían cuerda.

Además, no existía ningún mecanismo claro para distinguir si un jugador aún se encontraba en la fase inicial (antes de cruzar la línea de salida) o si ya había comenzado a escalar con normalidad.

#### Alternativas de solución evaluadas:

*Alternativa A: Determinar el inicio libre de la escalada en función de la altura de la presa objetivo.*

*Ventajas:*
- No requiere agregar nuevos atributos al modelo `Player`.
- Evita cambios en la estructura de datos.

*Inconvenientes:*
- Complica la lógica de movimiento al depender de comparaciones constantes con la altura del `Hold`.
- No permite saber fácilmente si el jugador ya ha realizado su primera escalada libre.
- Dificulta las validaciones y la trazabilidad del estado del jugador.

---

*Alternativa B: Incorporar un atributo booleano `isStartLineCrossed` en la entidad `Player`.*

*Ventajas:*
- Representa de forma explícita si el jugador ya ha superado la fase inicial de escalada.
- Simplifica las validaciones en el método `movePlayerToHold` dentro de `MatchService`.
- Mejora la legibilidad del código y la claridad de las reglas.
- Facilita la ampliación de la lógica en el futuro (por ejemplo, para logros o restricciones de niveles).

*Inconvenientes:*
- Requiere actualizar la entidad `Player` y las tablas relacionadas.
- Añade un atributo adicional que debe mantenerse sincronizado con el flujo del turno.

#### Justificación de la solución adoptada:

Se adoptó la **Alternativa B**, añadiendo el atributo booleano **`isStartLineCrossed`** a la entidad `Player`.  
Este atributo permite distinguir entre la fase inicial de escalada (movimiento libre) y los movimientos posteriores que requieren cuerda.

Si `isStartLineCrossed = false`, el jugador puede elegir Escalar con el inventario vacío. Su primer movimiento válido tiene como destino una presa libre de altura ≤ 15.0, cuenta para el límite de la Decisión 10 y establece `isStartLineCrossed = true`. Los movimientos posteriores requieren cuerda.

Un único atributo booleano registra si el jugador ya ha realizado la salida libre.

La decisión sigue los principios de diseño **KISS (Keep It Simple, Stupid)** y **SRP (Single Responsibility Principle)**, al separar claramente la gestión del estado de inicio de la lógica general de escalada y garantizar una implementación sencilla, coherente y mantenible.

### Decisión 8: Creación de una relación bidireccional entre `Hold` y `Stage` para gestionar la finalización de la partida

#### Descripción del problema:

En la versión inicial del modelo de datos, la relación entre las entidades `Hold` y `Stage` era **unidireccional**, de `Stage` hacia `Hold`.  
Esto permitía que un `Stage` conociera las presas (`Holds`) que le pertenecían, pero no que una `Hold` supiera a qué `Stage` estaba asociada.  
Esta limitación generaba dificultades durante la ejecución de la lógica de fin de partida, especialmente al procesar la acción de **“plantarse”** (`stick`) dentro del `MatchService`.

El sistema necesitaba determinar con precisión si el jugador se encontraba en una presa de **nivel 3**, condición indispensable para permitir el plantarse y finalizar la partida según las reglas del juego.  
Sin una referencia inversa desde `Hold` hacia `Stage`, era necesario realizar búsquedas adicionales o recorrer estructuras jerárquicas completas, afectando el rendimiento y la claridad del código.

#### Alternativas de solución evaluadas:

*Alternativa A: Mantener la relación unidireccional (`Stage` → `Hold`) y resolver el nivel del hold mediante búsquedas.*

*Ventajas:*
- Mantiene el modelo más simple.  
- Evita referencias cíclicas entre entidades.  

*Inconvenientes:*
- Dificulta determinar el nivel de una presa desde el propio `Hold`.  
- Obliga a realizar consultas adicionales a la base de datos o a iterar sobre estructuras anidadas.  
- Complica la lógica del método `stick()` y reduce la eficiencia.  

---

*Alternativa B: Establecer una relación bidireccional entre `Hold` y `Stage`.*

*Ventajas:*
- Permite acceder directamente al `Stage` desde un `Hold`.  
- Simplifica la validación del nivel durante la acción de plantarse.  
- Mejora la legibilidad y el rendimiento del código al eliminar búsquedas innecesarias.  
- Facilita futuras extensiones de funcionalidad (por ejemplo, validaciones por nivel o puntuaciones).  

*Inconvenientes:*
- Introduce una referencia cíclica entre entidades, que requiere cuidado en la serialización y el uso de DTOs.  
- Aumenta ligeramente la complejidad del modelo de datos.  

#### Justificación de la solución adoptada:

Se adoptó la **Alternativa B**, implementando una **relación bidireccional entre `Hold` y `Stage`**.  
De este modo, cada `Hold` conoce el `Stage` al que pertenece, y cada `Stage` mantiene la lista de sus `Holds`.  
Esta modificación permite que, durante la ejecución del método `stick()` en `MatchService`, el sistema pueda determinar directamente si el jugador se encuentra en una presa de **nivel 3**, validando así si puede plantarse y activar la lógica de finalización de la partida.

La relación se definió de la siguiente manera:
- En `Stage.java`:  
  ```java
  @OneToMany(mappedBy = "stage", cascade = CascadeType.ALL)
  private List<Hold> holds;
  ```
- En `Hold.java`:  
  ```java
  @ManyToOne
  @JoinColumn(name = "stage_id")
  private Stage stage;
  ```

Esta decisión mejora la claridad del modelo, elimina búsquedas innecesarias en el `MatchService` y alinea la implementación con los principios de diseño **SRP (Single Responsibility Principle)** y **KISS**, facilitando la comprensión y mantenimiento del flujo de fin de partida.


### Decisión 9: Implementación del cambio de turno automático durante la partida

#### Descripción del problema:

En las versiones iniciales del sistema, el cambio de turno entre jugadores debía gestionarse de manera manual o a través de comprobaciones explícitas en distintas partes del código.  
Esto provocaba situaciones en las que un jugador podía continuar actuando incluso después de haber fallado tres veces consecutivas, caído o completado su turno, lo que generaba inconsistencias en el flujo del juego y en la sincronización entre los jugadores.  
Además, el controlador (`MatchController`) contenía lógica parcial para actualizar el turno, rompiendo el principio de responsabilidad única y dificultando la trazabilidad del flujo de la partida.

#### Alternativas de solución evaluadas:

*Alternativa A: Mantener el cambio de turno gestionado manualmente desde el frontend o desde distintos puntos del backend.*

*Ventajas:*
- Permite un control explícito por parte del desarrollador.
- No requiere modificar la estructura actual del servicio.

*Inconvenientes:*
- Aumenta el riesgo de errores y duplicación de código.
- Dificulta el mantenimiento y la depuración del sistema.
- Permite que un jugador realice acciones fuera de su turno si no se valida correctamente.

---

*Alternativa B: Implementar un cambio de turno automático controlado desde el `MatchService`.*

*Ventajas:*
- Garantiza que el flujo de turnos se mantenga consistente y sincronizado.
- Centraliza la gestión del turno en un único punto de control.
- Reduce errores al automatizar el cambio tras condiciones específicas (caídas, plantarse, fallos, etc.).
- Mejora la jugabilidad al hacer que la partida fluya sin intervención manual.

*Inconvenientes:*
- Incrementa la complejidad del `MatchService`.
- Requiere coordinación con el frontend para actualizar correctamente el jugador activo.

#### Justificación de la solución adoptada:

Se adoptó la **Alternativa B**, implementando el **cambio de turno automático** dentro del servicio `MatchService`.  
El método `changeTurn(Match match)` gestiona internamente la transición del turno al siguiente jugador activo, actualizando los estados de los jugadores y de la partida.  
El turno cambia automáticamente al tomar una cuerda durante la preparación, al alcanzar tres intentos fallidos por falta de color, al completar la tercera escalada válida o al quedarse sin cuerdas después de un movimiento válido. Si el líder cae por falta de longitud, pierde el turno. Si cae un jugador que va por detrás, pasa a Preparar para obtener la cuerda de compensación y cerrar su turno.

El jugador también puede cerrar su turno con **End turn** durante **Preparing**, o durante **Climbing** después de al menos una escalada válida. Puede plantarse en su turno desde una presa del tercer nivel si la ronda final aún está pendiente de iniciar.

Con este enfoque, el sistema garantiza que **solo un jugador puede actuar en cada momento**, y que los turnos avanzan de manera coherente sin intervención externa.  
El `MatchController` queda simplificado, ya que delega toda la lógica de gestión de turnos al servicio, siguiendo los principios **SRP (Single Responsibility Principle)** y **SoC (Separation of Concerns)**.

Esta decisión mejora la estabilidad del flujo de partida, reduce la cantidad de errores lógicos y proporciona una experiencia de juego más fluida, coherente y automatizada para todos los participantes.


### Decisión 10: Hasta tres escaladas válidas por turno

#### Descripción del problema

La regla anterior cerraba el turno tras el primer movimiento válido. Permitir varios movimientos en un mismo turno hace que preparar varias cuerdas tenga un efecto directo en el avance y da al jugador la opción de terminar antes de agotar su equipo.

#### Alternativas de solución evaluadas

- **Alternativa A.** Mantener una escalada válida por turno. Simplifica el relevo y reparte los avances entre más turnos.
- **Alternativa B.** Permitir hasta tres movimientos válidos y un cierre voluntario. Las cuerdas disponibles limitan cuánto puede avanzar un jugador y el límite de tres mantiene una duración acotada para cada turno.

#### Justificación de la solución adoptada

Se adopta la **Alternativa B** para dar más ritmo a la partida. El backend lleva la cuenta de los movimientos válidos del turno. La salida libre cuenta como el primero y, en los movimientos posteriores, la cuerda utilizada vuelve a la reserva.

El turno continúa mientras el jugador tenga al menos una cuerda y haya completado menos de tres movimientos válidos. Después de cada movimiento válido, el jugador puede cerrar el turno con **End turn** si el relevo aún no se ha producido. Al llegar a tres o quedarse sin cuerdas, el relevo es automático. Los intentos fallidos por falta de color y las caídas conservan su propio tratamiento.

### Decisión 11. Aviso persistente y fin voluntario del turno

La barra fija durante el desplazamiento muestra **Your turn** al jugador activo y el nombre del jugador activo al resto. Los botones **Preparing** y **Climbing** se integran en ella para poder examinar la pared antes de elegir. El estado se sincroniza mediante consultas periódicas a la API y una actualización inmediata al resolver una acción.

**End turn** se resalta en rojo encima del tablero y debajo de la lista de **Players** para poder acabar el turno desde las dos zonas de juego. Puede usarse en preparación sin tomar cuerda y, al escalar, cuando ya hay al menos un movimiento válido y el turno sigue activo. El servidor valida quién puede actuar y bloquea la fila de la partida durante las mutaciones del juego.

### Decisión 12. Ayudas de escalada y resolución automática

La versión web muestra la distancia al pasar el cursor sobre una presa para poder comparar el recorrido con las longitudes del inventario. El jugador selecciona la presa de destino y `MatchService` usa la cuerda más larga de su inventario que coincida con su color. Comprueba la distancia entre presas y devuelve la cuerda a la reserva tras un movimiento válido o una caída por longitud.

### Decisión 13. Reserva centrada y legible por colores

Se ubica la reserva bajo la pared con márgenes simétricos, de modo que abrir o cerrar el panel lateral no desplace las cuerdas. Las familias usan una cuadrícula adaptable. Dentro de cada familia, la longitud y los mosquetones se alinean en columnas y los nombres se resaltan con un fondo suave y texto del color del grupo. Con el inventario lleno, los botones **Return rope** disponibles recuperan el color de su familia.

Las operaciones de preparación se distinguen en la reserva. **Take shortest** selecciona la cuerda más corta. **Add carabiner** deja un mosquetón en esa cuerda. La opción de tomar una más larga muestra la longitud elegible y el número de posiciones que se saltan. Tomar cualquiera de las dos cuerdas entrega los mosquetones que lleve y cierra el turno.

### Decisión 14. Jerarquía visual del lobby y tipografía común

La sala de espera agrupa en áreas diferenciadas los participantes, el progreso de preparación y la invitación privada. Cada participante tiene un estado visible y el comienzo se anuncia con la cuenta atrás. El panel de jugadores del tablero usa tarjetas con el estado de turno, los recursos y las cuerdas de cada participante.

La paleta de la sala de espera se reutiliza en la reserva y en el manual. La variable `--app-font-family` define American Typewriter para la interfaz React a partir del archivo de fuente incluido en el proyecto. El listado usa ámbar, azul y violeta para distinguir los estados sin empezar, en curso y terminado. El nombre del estado acompaña al color.

### Decisión 15. Manual integrado en la navegación

La ruta pública `/manual` permite conocer las reglas antes de disponer de una cuenta. Su enlace aparece junto a **Matches** para los usuarios que han iniciado sesión. La guía traduce el contenido al español, al inglés y al francés y conserva los nombres de los botones del juego. El parámetro `lang` guarda la selección en la dirección. Los enlaces a cada sección mantienen el mismo identificador en los tres idiomas.

### Decisión 16. Ronda final con igualdad de turnos y victoria compartida

Plantarse en el tercer nivel fija el número de turnos que han de alcanzar los demás. Cuando se cumple esa condición, el servicio registra a quienes igualen el mejor nivel y la mayor altura dentro de ese nivel. La pantalla de resultados muestra un ganador o varios según corresponda.


## Refactorizaciones aplicadas

### Refactorización 1: Simplificación del modelo eliminando la clase `Carabiner`

En esta refactorización se ha eliminado la clase `Carabiner` como entidad independiente y se ha reemplazado por un atributo entero (`numberCarabiners`) en las clases `Player` y `Rope`.

#### Estado inicial del código

```java
@Entity
public class Rope {
    ...
    @OneToMany
    private List<Carabiner> carabiners;
}
```

```java
@Entity
public class Player {
    ...
    @OneToMany
    private List<Carabiner> ownedCarabiners;
}
```

#### Estado del código refactorizado

```java
@Entity
public class Rope {
    ...
    private Integer numberCarabiners;
}
```

```java
@Entity
public class Player {
    ...
    private Integer numberCarabiners;
}
```

#### Problema que nos hizo realizar la refactorización

La clase `Carabiner` no aportaba un comportamiento propio ni contenía atributos adicionales relevantes. Su presencia solo complicaba el modelo de dominio y la gestión de relaciones sin justificar una entidad separada. Además, para la lógica del juego era suficiente con conocer el número de mosquetones que posee cada jugador o que incluye una cuerda.

#### Ventajas que presenta la nueva versión del código respecto de la versión original

- Simplifica el modelo de datos eliminando una entidad innecesaria.
- Reduce el número de relaciones y consultas a la base de datos.
- Hace más eficiente y directa la gestión del inventario de cuerdas y jugadores.
- Facilita el desarrollo de lógica relacionada con la disponibilidad de mosquetones.
- Mejora la claridad del dominio eliminando ruido conceptual.

Esta refactorización favorece el principio KISS (*Keep It Simple, Stupid*) al evitar una complejidad innecesaria y mantiene el modelo alineado con la lógica real del juego.
