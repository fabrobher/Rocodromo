<p align="center">
  <img src="frontend/public/logo1-rocodromo.jpg" alt="Portada del juego de mesa Rocódromo" width="92">
</p>

<h1 align="center">Rocódromo</h1>

<p align="center"><strong>Juego de mesa de escalada para 2 a 4 jugadores, en el navegador.</strong></p>

<p align="center">
  <a href="#funcionalidades"><img src="https://img.shields.io/badge/Jugadores-2--4-blue" alt="Jugadores 2-4"></a>
  <a href="#funcionalidades"><img src="https://img.shields.io/badge/Partidas-P%C3%BAblicas%20y%20privadas-0f766e" alt="Partidas Públicas y privadas"></a>
  <a href="#funcionalidades"><img src="https://img.shields.io/badge/Tablero%20interactivo-6d28d9" alt="Tablero interactivo"></a>
  <a href="#cómo-jugar"><img src="https://img.shields.io/badge/Manual-3%20idiomas-475569" alt="Manual 3 idiomas"></a>
</p>

<p align="center">
  <a href="#arquitectura"><img src="https://img.shields.io/badge/Java-17-b45309" alt="Java 17"></a>
  <a href="#arquitectura"><img src="https://img.shields.io/badge/Spring%20Boot-3.3-3f6212?logo=springboot&amp;logoColor=white" alt="Spring Boot 3.3"></a>
  <a href="#arquitectura"><img src="https://img.shields.io/badge/React-18-087ea4?logo=react&amp;logoColor=white" alt="React 18"></a>
  <a href="#arquitectura"><img src="https://img.shields.io/badge/Bootstrap-5-6610f2?logo=bootstrap&amp;logoColor=white" alt="Bootstrap 5"></a>
  <a href="LICENSE"><img src="https://img.shields.io/badge/License-MIT-green?style=flat" alt="Licencia MIT"></a>
</p>

<p align="center">
  <a href="#funcionalidades">Funcionalidades</a> ·
  <a href="#puesta-en-marcha-local">Puesta en marcha</a> ·
  <a href="#cómo-jugar">Cómo jugar</a> ·
  <a href="#arquitectura">Arquitectura</a> ·
  <a href="README.en.md">English</a> ·
  <a href="README.fr.md">Français</a>
</p>

Compite por llegar a la presa más alta de una pared modular de tres niveles. En cada turno eliges entre preparar tu equipo o escalar. Las cuerdas determinan qué presas puedes alcanzar y los mosquetones te permiten conseguir cuerdas más largas.

## Funcionalidades

| Funcionalidad | Qué ofrece |
| --- | --- |
| Partidas de 2 a 4 jugadores | Crea una partida pública o invita a otros jugadores a una privada mediante un código. La sala de espera muestra quién está listo y arranca con una cuenta atrás. |
| Tablero interactivo | Consulta la distancia a cada presa, las posiciones, el turno y el equipo de cada jugador. La aplicación valida los movimientos. |
| Gestión de equipo | Toma o devuelve cuerdas por color y usa mosquetones para acceder a las más largas de la reserva. |
| Ronda final | Plántate en el tercer nivel para iniciar la última ronda. El tablero muestra quién ganó y admite victorias compartidas. |
| Cuenta y administración | Regístrate y edita tu perfil. Los administradores pueden gestionar usuarios y partidas. |

## Puesta en marcha local

Necesitas **JDK 17** y **Node.js con npm**. El proyecto usa Node.js 18 como versión de referencia.

```bash
git clone https://github.com/fabrobher/Rocodromo.git
cd Rocodromo
```

### 1. Arranca el backend

Desde la raíz del repositorio, ejecuta el Maven Wrapper.

```bash
bash mvnw spring-boot:run
```

En PowerShell, usa `.\mvnw.cmd spring-boot:run`. Desde un IDE también puedes ejecutar el método `main` de [RocodromoAplication.java](src/main/java/es/us/dp1/lx_xy_24_25/Rocodromo/RocodromoAplication.java). El servidor escucha en el puerto `8080` y expone la documentación en [Swagger UI](http://localhost:8080/swagger-ui/index.html).

### 2. Arranca el frontend

Abre una segunda terminal en la raíz del repositorio.

```bash
cd frontend
npm install
npm start
```

En PowerShell, puedes usar `npm.cmd install` y `npm.cmd start`. Tras la primera instalación, basta con ejecutar el comando de inicio desde `frontend/`.

Abre [Rocódromo en localhost:3000](http://localhost:3000) y deja ambos procesos en ejecución. El frontend reenvía las peticiones de la API al backend. La base local usa H2 en memoria, así que las cuentas y partidas creadas durante la sesión se pierden al reiniciar el backend.

<details>
<summary>Si React indica que el entorno jest/globals es desconocido</summary>

Detén React con **Ctrl+C** y vuelve a instalar las dependencias desde `frontend/`. El proyecto fija una versión de TypeScript compatible con `react-scripts`.

</details>

## Cómo jugar

1. **Crea una partida o únete.** Regístrate, abre **View matches** y elige una partida. Marca **Ready** en la sala de espera.
2. **Prepara tu equipo o escala.** En tu turno puedes buscar cuerdas más largas o usarlas para alcanzar hasta tres presas.
3. **Plántate en el tercer nivel.** Esto inicia la ronda final. Gana quien termine en el nivel más alto y, dentro de ese nivel, en la presa de mayor altura.

La pestaña **Manual** de la aplicación ofrece las reglas en español, inglés y francés.

<details>
<summary>Ver las reglas completas</summary>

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

</details>

## Arquitectura

| Componente | Tecnología | Código |
| --- | --- | --- |
| Frontend | React 18, React Router y Bootstrap | [frontend/src](frontend/src/) |
| Backend | Java 17 y Spring Boot 3.3, API REST y autenticación JWT | [src/main/java](src/main/java/) |
| Persistencia | Spring Data JPA y H2 en el entorno local | [src/main/resources](src/main/resources/) |
| Pruebas | JUnit 5 en el backend y Jest con Testing Library en el frontend | [src/test](src/test/) · [frontend/src](frontend/src/) |

Para ejecutar las pruebas del backend, usa `bash mvnw test` desde la raíz (`.\mvnw.cmd test` en PowerShell). Para las del frontend, usa `npm test -- --watchAll=false` desde `frontend/` (`npm.cmd test -- --watchAll=false` en PowerShell).

## Documentación

- [Análisis de requisitos](docs/deliverables/An%C3%A1lisis%20de%20requisitos%20del%20sistema.md)
- [Diseño del sistema](docs/deliverables/Dise%C3%B1o%20del%20Sistema.md)
- [Plan de pruebas](docs/deliverables/Plan%20de%20Pruebas.md)

## Sobre el proyecto

Desarrollé íntegramente esta adaptación web de Rocódromo a partir de la plantilla de Diseño y Pruebas I (DP1) de la Universidad de Sevilla, en el curso 2024–2025.
