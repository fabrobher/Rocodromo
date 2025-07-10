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

_En esta sección debe proporcionar un diagrama UML de clases que describa el modelo de dominio, recuerda que debe estar basado en el diagrama conceptual del documento de análisis de requisitos del sistema pero que debe:_
•	_Especificar la direccionalidad de las relaciones (a no ser que sean bidireccionales)_
•	_Especificar la cardinalidad de las relaciones_
•	_Especificar el tipo de los atributos_
•	_Especificar las restricciones simples aplicadas a cada atributo de cada clase de domino_
•	_Incluir las clases específicas de la tecnología usada, como por ejemplo BaseEntity, NamedEntity, etc._
•	_Incluir los validadores específicos creados para las distintas clases de dominio (indicando en su caso una relación de uso con el estereotipo <<validates>>._

_Un ejemplo de diagrama para los ejercicios planteados en los boletines de laboratorio sería (hemos omitido las generalizaciones hacia BaseEntity para simplificar el diagrama):_


_Ej:_

```mermaid
classDiagram
    note "From Duck till Zebra"
    Animal <|-- Duck
    note for Duck "can fly\ncan swim\ncan dive\ncan help in debugging"
    Animal <|-- Fish
    Animal <|-- Zebra
    Animal : age
    Animal : gender
    class Duck{
        beakColor        
    }
    class Fish{
       sizeInFeet
    }
    class Zebra{
        is_wild
        
    }
```
_En este caso hemos vuelto a usar mermaid para crear el diagrama de dominio/diseño, pero recuerda que puedes usar cualquier otra herramienta que consideres oportuno para crear tus diagramas e inclurlos en este document como imagen tal y como se explica en [este tutorial](https://www.baeldung.com/ops/github-readme-insert-image)_

### Diagrama de Capas (incluyendo Controladores, Servicios y Repositorios)
_En esta sección debe proporcionar un diagrama UML de clases que describa el conjunto de controladores, servicios, y repositorios implementados, incluya la división en capas del sistema como paquetes horizontales tal y como se muestra en el siguiente ejemplo:_

![your-UML-diagram-name](http://www.plantuml.com/plantuml/proxy?cache=no&src=https://raw.githubusercontent.com/gii-is-DP1/group-project-seed/main/docs/diagrams/LayersUMLPackageDiagram.iuml)

_El diagrama debe especificar además las relaciones de uso entre controladores y servicios, entre servicios y servicios, y entre servicios y repositorios._
_Tal y como se muestra en el diagrama de ejemplo, para el caso de los repositorios se deben especificar las consultas personalizadas creadas (usando la signatura de su método asociado)._

_En este caso, como mermaid no soporta la definición de paquetes, hemos usado una [herramienta muy similar llamada plantUML}(https://www.plantuml.com/). Esta otra herramienta tiene un formulario para visualizar los diagramas previamente disponible en [https://www.plantuml.com/plantuml/uml/}(https://www.plantuml.com/plantuml/uml/). Lo que hemos hecho es preparar el diagrama en ese formulario, y una vez teníamos el diagrama lista, grabarlo en un fichero aparte dentro del propio repositorio, y enlazarlo con el formulario para que éste nos genera la imagen del diagrama usando una funcionalizad que nos permite especificar el código del diagrama a partir de una url. Por ejemplo, si accedes a esta url verás el editor con el código cargado a partir del fichero del repositorio original: [http://www.plantuml.com/plantuml/proxy?cache=no&src=https://raw.githubusercontent.com/gii-is-DP1/group-project-seed/main/docs/diagrams/LayersUMLPackageDiagram.iuml](http://www.plantuml.com/plantuml/proxy?cache=no&src=https://raw.githubusercontent.com/gii-is-DP1/group-project-seed/main/docs/diagrams/LayersUMLPackageDiagram.iuml)._

## Descomposición del mockups del tablero de juego en componentes

En esta sección procesaremos el mockup del tablero de juego (o los mockups si el tablero cambia en las distintas fases del juego). Etiquetaremos las zonas de cada una de las pantallas para identificar componentes a implementar. Para cada mockup se especificará el árbol de jerarquía de componentes, así como, para cada componente el estado que necesita mantener, las llamadas a la API que debe realizar y los parámetros de configuración global que consideramos que necesita usar cada componente concreto. 
Por ejemplo, para la pantalla de visualización de métricas del usuario en un hipotético módulo de juego social:

![Descomposición en componentes de la interfaz de estadísticas](https://github.com/gii-is-DP1/react-petclinic/assets/756431/12b36c37-39ed-422e-b8d9-56c94753cbdc)

  - App – Componente principal de la aplicación
    - $\color{orange}{\textsf{NavBar – Barra de navegación lateral}}$
      - $\color{darkred}{\textsf{[ NavButton ]. Muestra un botón de navegación con un icono asociado.}}$
    - $\color{darkblue}{\textsf{UserNotificationArea – Área de notificaciones e identificación del usuario actual}}$
    - $\color{blue}{\textsf{MetricsBar – En este componente se muestran las métricas principales del juego. Se mostrarán 4 métricas: partidas jugadas, puntos logrados, tiempo total, y cartas jugadas.}}$
      - $\color{darkgreen}{\textsf{[ MetricWell ] – Proporciona el valor y el incremento semanal de una métrica concreta. }}$
    - $\color{purple}{\textsf{GamesEvolutionChart – Muestra la tendencia de evolución en ellos últimos 4 meses en cuanto a partida jugadas, ganadas, perdidas y abandonadas.}}$
    - $\color{yellow}{\textsf{PopularCardsChart – Muestra la proporción de las N (parámetro de configuración) cartas más jugadas en el juego por el jugador.}}$
    - $\color{red}{\textsf{FrequentCoPlayersTable – Muestra los jugadores  con los que más se  ha jugado (de M en M donde M es un parámetro definido por la configuración del componente). Concretamente, se mostrarán la el nombre, la fecha de la última partida, la localización del jugador el porcentaje de partidas jugadas por ambos en las que el usuario ha ganado y si el jugador es amigo o no del usuario.}}$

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

### Decisión X
#### Descripción del problema:*

Describir el problema de diseño que se detectó, o el porqué era necesario plantearse las posibilidades de diseño disponibles para implementar la funcionalidad asociada a esta decisión de diseño.

#### Alternativas de solución evaluadas:
Especificar las distintas alternativas que se evaluaron antes de seleccionar el diseño concreto implementado finalmente en el sistema. Si se considera oportuno se pude incluir las ventajas e inconvenientes de cada alternativa

#### Justificación de la solución adoptada

Describir porqué se escogió la solución adoptada. Si se considera oportuno puede hacerse en función de qué  ventajas/inconvenientes de cada una de las soluciones consideramos más importantes.
Os recordamos que la decisión sobre cómo implementar las distintas reglas de negocio, cómo informar de los errores en el frontend, y qué datos devolver u obtener a través de las APIs y cómo personalizar su representación en caso de que sea necesario son decisiones de diseño relevantes.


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