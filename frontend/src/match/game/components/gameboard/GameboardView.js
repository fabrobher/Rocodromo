import React from "react";
import "./gameboardView.css";
import { getPlayerColor, initializePlayerColors } from "../../../../util/playerColors"; // Importar función compartida

const LOGICAL_STAGE_SIZE = 70;
const SCALE = 4;
const PADDING_X = 10;
const PADDING_Y = 30;
const LINE_COLOR = "#444";
const LINE_HEIGHT = 2;



/*
//  Paleta fija de 4 colores por partida
const PLAYER_COLORS = ["#e74c3c", "#3498db", "#2ecc71", "#f1c40f"];
const playerColorMap = new Map();

// Asigna un color único y estable a cada jugador
function getPlayerColor(username) {
  if (playerColorMap.has(username)) return playerColorMap.get(username);

  const nextColor = PLAYER_COLORS[playerColorMap.size % PLAYER_COLORS.length];
  playerColorMap.set(username, nextColor);
  return nextColor;
}
*/

const calculateDistance = (hold, currentPlayer) => {
  if (!currentPlayer?.currentHold) return "";

  const dx = hold.position_x - currentPlayer.currentHold.position_x;
  const dy = hold.position_y - currentPlayer.currentHold.position_y;

  return Math.sqrt(dx * dx + dy * dy).toFixed(1); // Redondeamos a 1 decimal
};



const getHoldStyle = (hold, canClick) => {
  const totalStages = 3;
  
  // Usar directamente las posiciones del backend
  const x = PADDING_X + hold.position_x * SCALE;
  
  let invertedY;
  
  // Manejo especial para posición Y = 0.0 (zona START)
  if (hold.position_y === 0.0) {
    // Colocar en la zona START (parte inferior)
    invertedY = PADDING_Y + totalStages * LOGICAL_STAGE_SIZE * SCALE + 10; // En la zona START
  } else {
    // Invertir Y normal: posiciones menores van abajo, mayores van arriba
    const maxY = totalStages * LOGICAL_STAGE_SIZE;
    invertedY = PADDING_Y + (maxY - hold.position_y) * SCALE;
  }

  return {
    position: "absolute",
    left: `${x - (SCALE * 2)}px`,
    top: `${invertedY - (SCALE * 2)}px`,
    width: `${SCALE * 4}px`,
    height: `${SCALE * 4}px`,
    backgroundColor: hold.holdColor.toLowerCase(),
    border: "2px solid black",
    borderRadius: "50%",
    zIndex: 2,
    appearance: "none",
    outline: "none",
    cursor: canClick ? "pointer" : "default",
  };
};


const getStageLineStyle = (level) => {
  if (level === 3) return null;
  const index = level - 1;
  const y = PADDING_Y + (index + 1) * LOGICAL_STAGE_SIZE * SCALE;
  return {
    position: "absolute",
    top: `${y}px`,
    left: "0",
    width: "100%",
    height: `${LINE_HEIGHT}px`,
    backgroundColor: LINE_COLOR,
    zIndex: 1,
  };
};

const getVerticalDividerStyle = () => {
  const totalWidth = LOGICAL_STAGE_SIZE * 2 * SCALE + 2 * PADDING_X;
  const x = totalWidth / 2;
  return {
    position: "absolute",
    top: 0,
    left: `${x}px`,
    height: "100%",
    width: `${LINE_HEIGHT}px`,
    backgroundColor: LINE_COLOR,
    zIndex: 0,
  };
};

export default function GameboardView({ sections, onHoldClick, currentPlayer, match }) {
  const totalStages = 3;

  // Aumentar altura para incluir zona START
  const totalHeight = 2 * PADDING_Y + totalStages * LOGICAL_STAGE_SIZE * SCALE + 50; // +50 para zona START
  const totalWidth = LOGICAL_STAGE_SIZE * 2 * SCALE + 2 * PADDING_X;

  // Inicializar colores cuando cambie la lista de jugadores
  React.useEffect(() => {
    if (match?.players && match.players.length > 0) {
      initializePlayerColors(match.players);
    }
  }, [match?.players]);

  // Crear marcadores para jugadores en posición START (0.0)
  const createStartPlayerMarkers = () => {
    if (!match?.players) return [];
    
    const playersAtStart = match.players.filter(player => 
      !player.currentHold || player.currentHold.position_y === 0.0
    );

    if (playersAtStart.length === 0) return [];

    // Definir un margen fijo desde los bordes
    const marginFromEdge = 50; // Distancia fija desde el borde izquierdo/derecho
    const centerX = totalWidth / 2;
    const textWidth = 120; // Espacio reservado para el texto "START"
    
    const leftPlayers = Math.ceil(playersAtStart.length / 2);
    const rightPlayers = playersAtStart.length - leftPlayers;

    return playersAtStart.map((player, index) => {
      let x;
      if (index < leftPlayers) {
        // Jugadores a la izquierda - margen fijo desde el borde izquierdo
        const leftSpacing = (centerX - textWidth / 2 - marginFromEdge) / leftPlayers;
        x = marginFromEdge + leftSpacing * (index + 0.5);
      } else {
        // Jugadores a la derecha - margen fijo desde el borde derecho
        const rightIndex = index - leftPlayers;
        const rightSpacing = (centerX - textWidth / 2 - marginFromEdge) / rightPlayers;
        x = centerX + textWidth / 2 + marginFromEdge + rightSpacing * (rightIndex + 0.5);
      }

      return {
        id: `start-player-${index}`,
        username: player.username,
        x: x,
        y: totalHeight - 9, // Centrado verticalmente en la zona START
      };
    });
  };


  const startPlayerMarkers = createStartPlayerMarkers();

  return (
    <div
      className="gameboard-container"
      style={{
        height: `${totalHeight}px`,
        width: `${totalWidth}px`,
        paddingLeft: `${PADDING_X}px`,
        paddingRight: `${PADDING_X}px`,
      }}
    >
      {/* Opción elegante con patrón diagonal */}
      <div className="finish-line">
        <span className="finish-line-text">
          🏁 FINISH LINE 🏁
        </span>
      </div>

      {/* Zona START */}
      <div className="start-zone">
        START
      </div>

      {/* Marcadores de jugadores en zona START */}
      {startPlayerMarkers.map((marker) => (
        <div
          key={marker.id}
          className="start-player-marker"
          style={{
            left: `${marker.x - (SCALE * 2)}px`,
            top: `${marker.y - (SCALE * 2)}px`,
            width: `${SCALE * 4}px`,
            height: `${SCALE * 4}px`,
          }}
          title={`${marker.username} - START POSITION`}
        >
          <div
            className="player-marker"
            title={marker.username}
            style={{
              backgroundColor: getPlayerColor(marker.username),
            }}
          >
            {marker.username}
          </div>
        </div>
      ))}

      {/* Línea vertical divisoria */}
      <div style={getVerticalDividerStyle()} />

      {sections.map((section) => (
        <React.Fragment key={section.level}>
          {/* Stage Izquierda */}
          {section.stageLeft?.holds.map((hold, i) => (
            <button
              key={`left-${section.level}-${i}`}
              type="button"
              aria-disabled={!onHoldClick}
              style={getHoldStyle(hold, Boolean(onHoldClick))}
              title={`[${hold.holdColor}] (${hold.position_x}, ${hold.position_y})${
              currentPlayer && currentPlayer.currentHold
                ? ` | Distance: ${calculateDistance(hold, currentPlayer)}`
                : ""
            }`}
              onClick={() => onHoldClick?.(hold.id)}
            >
              {hold.isThereAPlayer && hold.occupiedByUsername && (
                <div
                  className="player-marker"
                  title={hold.occupiedByUsername}
                  style={{
                    backgroundColor: getPlayerColor(hold.occupiedByUsername),
                    color: "white",
                  }}
                >
                  {hold.occupiedByUsername}
                </div>
              )}

            </button>
          ))}

          {/* Stage Derecha */}
          {section.stageRight?.holds.map((hold, i) => (
            <button
              key={`right-${section.level}-${i}`}
              type="button"
              aria-disabled={!onHoldClick}
              style={getHoldStyle(hold, Boolean(onHoldClick))}
              title={`[${hold.holdColor}] (${hold.position_x}, ${hold.position_y})${
                currentPlayer && currentPlayer.currentHold
                  ? ` | Distance: ${calculateDistance(hold, currentPlayer)}m `
                  : ""
              }`}
              onClick={() => onHoldClick?.(hold.id)}
            >
              {hold.isThereAPlayer && hold.occupiedByUsername && (
                <div
                  className="player-marker"
                  title={hold.occupiedByUsername}
                  style={{
                    backgroundColor: getPlayerColor(hold.occupiedByUsername),
                    color: "white",
                  }}
                >
                  {hold.occupiedByUsername}
                </div>
              )}


            </button>
          ))}


        

          {getStageLineStyle(section.level) && (
            <div style={getStageLineStyle(section.level)} />
          )}
        </React.Fragment>
      ))}
    </div>
  );
}
