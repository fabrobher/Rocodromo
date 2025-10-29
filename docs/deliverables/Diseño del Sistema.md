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

La partida termina cuando **todos los jugadores han decidido plantarse** o **no pueden continuar escalando por falta de recursos o posiciones válidas**.

### Criterio de victoria
El vencedor es el jugador que **ha escalado más alto** en el muro, determinado por su nivel alcanzado y posición final. En caso de empate, se pueden considerar criterios adicionales como el uso de cuerdas o el número de presas alcanzadas.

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
  - winners : List~String~
}

class Player {
  <<Entity>>
  - numberCarabiners : Integer [@Min(0)]
  - playerState : PlayerActions [@NotNull]
  - lobbyState : LobbyActions [@NotNull]
  - numberTurns : Integer [@Min(0)]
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

## Descomposición del mockups del tablero de juego en componentes

En esta sección procesamos el mockup del tablero de juego del proyecto **Rocódromo**. Se han identificado visualmente las zonas y componentes principales que conforman la interfaz de usuario. Para cada una de ellas, se detalla su jerarquía de componentes, los estados que deben mantener, las llamadas a la API implicadas y los parámetros globales necesarios para su correcto funcionamiento.

El objetivo es construir una interfaz clara, modular y fácilmente implementable desde el punto de vista del desarrollo frontend.

El siguiente mockup representa el **estado inicial de la partida** dentro del juego Rocódromo:

![Descomposición en componentes de la interfaz de Rocodromo](https://github.com/gii-is-DP1/DP1-2024-2025--2Conv-G1/blob/fabrobher/docs/deliverables/images/Mock-up%20Rocodromo.png)

- App – Componente principal de la aplicación
  - $\color{orange}{\textsf{NavBar – Barra superior de navegación}}$
    - $\color{darkred}{\textsf{[ NavButton ] – Botón de navegación con icono (Rocódromo, Matches, Logout)}}$
  - $\color{darkblue}{\textsf{GameBoard – Área central del juego que agrupa el tablero de juego}}$  
  - $\color{cyan}{\textsf{RopeInventoryPanel – Panel lateral izquierdo con las cuerdas disponibles por color}}$  
  - $\color{lightgreen}{\textsf{PlayersInfoPanel – Panel lateral derecho con el estado de cada jugador}}$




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

Se adoptó la **Alternativa B**, implementando la opción de **eliminar directamente la cuerda más corta del color seleccionado**.  
De este modo, el jugador no necesita seleccionar manualmente una cuerda: basta con pulsar el botón “🗑 Delete Shortest Rope” en el panel de inventario del color correspondiente, y el sistema elimina automáticamente la cuerda más corta disponible.  
Este cambio **simplifica la experiencia de juego**, reduce el número de interacciones necesarias y mejora la legibilidad de la interfaz.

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

Además, el uso de la anotación `@Transactional(noRollbackFor = IllegalStateException.class)` permite lanzar mensajes de error sin deshacer la transacción ni alterar el estado del juego, garantizando así la continuidad del turno y la consistencia de los datos.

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

a### Decisión 7: Incorporación del atributo `isStartLineCrossed` en la entidad `Player`

#### Descripción del problema:

Durante la implementación de la lógica de movimiento de los jugadores se detectó una discrepancia con las reglas originales del juego.  
Según el manual de **Rocódromo**, el jugador puede iniciar su primera escalada libremente desde el suelo hasta una presa del **primer nivel** (altura igual o inferior a 15 metros), sin necesidad de utilizar una cuerda.  
En el modelo inicial, todos los movimientos requerían el uso de una cuerda, incluso el primero, lo que obligaba a los jugadores a gastar recursos desde el inicio y rompía la coherencia con las reglas del juego físico.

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

La lógica implementada en el método `movePlayerToHold` de `MatchService` establece que:
- Si `isStartLineCrossed = false`, el jugador puede moverse libremente **a cualquier presa del primer nivel (altura ≤ 15.0)** sin necesidad de cuerda.  
- Tras completar este primer movimiento válido, el atributo pasa a `true`, indicando que el jugador ha iniciado su escalada normal y, a partir de entonces, **deberá usar cuerdas** para continuar ascendiendo.

Esta modificación hace que el sistema sea fiel a las reglas oficiales del juego y mantiene una experiencia de usuario más intuitiva.  
Además, simplifica la lógica de movimiento, ya que la verificación del estado inicial se realiza mediante un único atributo booleano en lugar de múltiples comprobaciones condicionales.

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
Este cambio se invoca automáticamente tras cada acción relevante del jugador, como:

- Caídas por cuerda insuficiente (`checkFallAndHandle`).  
- Alcanzar el límite de errores consecutivos (3 fallos).  
- Movimiento válido completado.  
- Acción de **plantarse** (`stick()`).

Con este enfoque, el sistema garantiza que **solo un jugador puede actuar en cada momento**, y que los turnos avanzan de manera coherente sin intervención externa.  
El `MatchController` queda simplificado, ya que delega toda la lógica de gestión de turnos al servicio, siguiendo los principios **SRP (Single Responsibility Principle)** y **SoC (Separation of Concerns)**.

Esta decisión mejora la estabilidad del flujo de partida, reduce la cantidad de errores lógicos y proporciona una experiencia de juego más fluida, coherente y automatizada para todos los participantes.


### Decisión 10: Restricción a una única escalada por turno

#### Descripción del problema:

En la versión inicial del sistema, los jugadores podían realizar **múltiples escaladas en un mismo turno** siempre que tuvieran cuerdas disponibles.  
Aunque esta funcionalidad ofrecía más libertad de acción, generaba **desequilibrios en la jugabilidad** y **complicaciones en la gestión del turno automático**, ya que era necesario controlar múltiples actualizaciones de posición, consumo de cuerdas y validaciones consecutivas dentro del mismo turno.

Además, esta mecánica no respetaba la dinámica progresiva prevista en el diseño original del juego, donde cada turno debía representar una decisión estratégica y una única acción principal.

#### Alternativas de solución evaluadas:

*Alternativa A: Mantener la posibilidad de realizar múltiples escaladas por turno.*

*Ventajas:*
- Permite una progresión más rápida del jugador.
- Ofrece más libertad y dinamismo en una misma ronda.

*Inconvenientes:*
- Dificulta la sincronización del cambio de turno automático.
- Aumenta el riesgo de errores lógicos al gestionar varias actualizaciones consecutivas.
- Rompe el equilibrio entre jugadores al permitir avances excesivos en un solo turno.

---

*Alternativa B: Limitar la escalada a una única acción por turno.*

*Ventajas:*
- Simplifica la lógica de turnos y reduce el riesgo de inconsistencias.
- Refuerza la estrategia del juego al obligar a planificar mejor cada movimiento.
- Mantiene la coherencia con el flujo de turnos automático.
- Facilita la detección de fin de ronda y la activación de condiciones de victoria.

*Inconvenientes:*
- Reduce ligeramente la libertad de acción del jugador en un mismo turno.

#### Justificación de la solución adoptada:

Se seleccionó la **Alternativa B**, implementando un control en la función responsable del movimiento del jugador (`movePlayerToHold`) para que **solo se permita una escalada por turno**.  
Tras completar una escalada válida (ya sea exitosa o con caída), el sistema **cambia automáticamente el turno al siguiente jugador**, bloqueando cualquier intento adicional de escalar hasta que vuelva a ser su turno.

Esta modificación mejora la consistencia del sistema, evita errores en el manejo de cuerdas y asegura un flujo de partida más equilibrado y fiel al diseño original.  
Además, se alinea con el cambio previo del **cambio de turno automático**, reforzando la integridad de la mecánica de juego por turnos.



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