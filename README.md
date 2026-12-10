# Rocódromo

[English](README.en.md) · [Français](README.fr.md)

Rocódromo es la adaptación web del juego de mesa de escalada. De 2 a 4 jugadores compiten por llegar lo más alto posible en una pared modular de tres niveles. En cada turno pueden preparar su equipo o escalar, gestionando cuerdas y mosquetones para alcanzar nuevas presas.

Proyecto académico del grupo 1 de Diseño y Pruebas I (DP1), Universidad de Sevilla, curso 2024–2025.

## Funcionalidades

| Área | Qué puedes hacer |
| --- | --- |
| Cuenta y perfil | Registrarte, iniciar o cerrar sesión y editar los datos de tu perfil. |
| Partidas multijugador | Consultar el listado de partidas, crear una pública o privada y unirte. Las partidas privadas piden un código de acceso. |
| Sala de espera | Ver quién se ha unido, copiar el código de la partida y marcarte como listo. La partida arranca tras una cuenta atrás cuando todos están listos y hay al menos dos jugadores. |
| Tablero interactivo | Seleccionar una presa para mover a tu escalador y consultar el turno actual, la posición de los participantes y su equipo. La aplicación valida los movimientos y gestiona el cambio de turno. |
| Cuerdas y mosquetones | Consultar la reserva por colores, gestionar el inventario y usar mosquetones para conseguir cuerdas más largas. |
| Final de partida | Plantarte en el tercer nivel para abrir la ronda final. Cuando todos han jugado el mismo número de turnos, la aplicación muestra quién quedó a mayor altura y admite empates. |
| Administración | Crear, editar y eliminar usuarios desde **Users**, y editar o eliminar partidas desde **Matches**. |

## Cómo jugar

1. Crea una cuenta desde **Register** o inicia sesión desde **Login**.
2. Abre **Matches** y selecciona **Create match** para crear una partida o **Join** para unirte a una existente. Si es privada, comparte o introduce el código que pide la aplicación.
3. En la sala de espera, pulsa **Ready** cuando estéis preparados. Al terminar la cuenta atrás se abrirá el tablero.
4. En tu turno, elige entre preparar el equipo y escalar. Puedes encadenar hasta tres movimientos válidos. El primero, desde la salida hasta una presa libre a una altura de hasta 15 metros, no requiere cuerda. En los siguientes, necesitas una cuerda del color de la presa y de longitud suficiente. La cuerda usada vuelve a la reserva. Después de un movimiento válido, pulsa **End turn** si quieres terminar antes. El turno acaba automáticamente al tercer movimiento válido o al quedarte sin cuerdas.
5. Si alcanzas una presa del tercer nivel, puedes pulsar **To stick** para iniciar la ronda final.

## Puesta en marcha local

Necesitas un **JDK 17** y **Node.js con npm**. El proyecto se configuró con Node.js 18 como versión de referencia.

### 1. Iniciar el backend desde el IDE

Abre el proyecto en tu IDE y ejecuta el método `main` de [`RocodromoAplication.java`](src/main/java/es/us/dp1/lx_xy_24_25/Rocodromo/RocodromoAplication.java). En VS Code puedes pulsar **Run** encima de `main`. Deja el backend en ejecución en el puerto `8080`. Puedes comprobar que ha arrancado en [Swagger UI](http://localhost:8080/swagger-ui/index.html).

### 2. Iniciar el frontend

Abre una terminal en la raíz del repositorio. Si usas PowerShell en Windows, ejecuta estos comandos.

```powershell
cd frontend
npm.cmd install
npm.cmd start
```

En el Símbolo del sistema de Windows (`cmd`), Git Bash, macOS o Linux, puedes usar los comandos del README original.

```bash
cd frontend
npm install
npm start
```

La instalación de dependencias solo hace falta la primera vez o cuando cambien. En los arranques siguientes, ejecuta el comando de inicio desde `frontend/`.

Cuando React termine de compilar, abre la [aplicación web](http://localhost:3000). Mantén el backend y el frontend en ejecución mientras juegas. React reenvía las peticiones de la API al puerto `8080`. La configuración local usa H2 en memoria, por lo que las cuentas y partidas creadas durante la sesión se pierden al reiniciar el backend.

### Si React se detiene por `jest/globals`

Si aparece `Environment key "jest/globals" is unknown`, pulsa **Ctrl+C** para detener el servidor de desarrollo. Desde `frontend/`, vuelve a arrancarlo con la comprobación de ESLint desactivada en esa terminal. En PowerShell usa estos comandos.

```powershell
$env:DISABLE_ESLINT_PLUGIN = 'true'
npm.cmd start
```

En el Símbolo del sistema de Windows (`cmd`), ejecuta `set "DISABLE_ESLINT_PLUGIN=true"` y después `npm start`. En macOS, Linux o Git Bash usa `DISABLE_ESLINT_PLUGIN=true npm start`.

## Tecnología y documentación

- **Frontend.** React 18 con React Router y Bootstrap. [Código del frontend](frontend/src/)
- **Backend.** Java 17 y Spring Boot 3.3 con una API REST, autenticación JWT y persistencia con Spring Data JPA. [Código del backend](src/main/java/)
- **API.** Documentación interactiva en [Swagger UI](http://localhost:8080/swagger-ui/index.html) con el backend en ejecución.
- **Documentación del proyecto.** [Análisis de requisitos](docs/deliverables/An%C3%A1lisis%20de%20requisitos%20del%20sistema.md) · [Diseño del sistema](docs/deliverables/Dise%C3%B1o%20del%20Sistema.md) · [Plan de pruebas](docs/deliverables/Plan%20de%20Pruebas.md)
