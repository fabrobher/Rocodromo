import React from "react";
import "./gameboardView.css";

const LOGICAL_STAGE_SIZE = 70;
const SCALE = 4;
const PADDING_X = 10;
const PADDING_Y = 30;
const LINE_COLOR = "#444";
const LINE_HEIGHT = 2;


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

const calculateDistance = (hold, currentPlayer) => {
  if (!currentPlayer?.currentHold) return "";

  const dx = hold.position_x - currentPlayer.currentHold.position_x;
  const dy = hold.position_y - currentPlayer.currentHold.position_y;

  return Math.sqrt(dx * dx + dy * dy).toFixed(1); // Redondeamos a 1 decimal
};



const getHoldStyle = (hold, level, isRightSide) => {
  const totalLevels = 3; // Número total de niveles visibles
  const stageIndex = level - 1;
  const stageSize = LOGICAL_STAGE_SIZE * SCALE;
  const offsetX = isRightSide ? stageSize : 0;

  const clamp = (value) => Math.max(0, Math.min(LOGICAL_STAGE_SIZE, value));

  // Invertimos el orden de los niveles (nivel 1 abajo, nivel 3 arriba)
  const invertedLevel = totalLevels - 1 - stageIndex;

  const x = PADDING_X + offsetX + clamp(hold.position_x) * SCALE;
  const y = PADDING_Y + invertedLevel * stageSize + clamp(hold.position_y) * SCALE;

  return {
    position: "absolute",
    left: `${x - (SCALE * 2)}px`,
    top: `${y - (SCALE * 2)}px`,
    width: `${SCALE * 4}px`,
    height: `${SCALE * 4}px`,
    backgroundColor: hold.holdColor.toLowerCase(),
    border: "2px solid black",
    borderRadius: "50%",
    zIndex: 2,
    appearance: "none",
    outline: "none",
    cursor: "pointer",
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

export default function GameboardView({ sections, onHoldClick, currentPlayer }) {
  const totalStages = 3;
  const totalHeight = 2 * PADDING_Y + totalStages * LOGICAL_STAGE_SIZE * SCALE;
  const totalWidth = LOGICAL_STAGE_SIZE * 2 * SCALE + 2 * PADDING_X;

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
      {/* Línea de meta ajedrezada */}
      <div
        style={{
          position: "absolute",
          top: "0",
          left: "0",
          width: "100%",
          height: "38px",
          backgroundImage: `
            linear-gradient(90deg, white 0%, white 12.5%, black 12.5%, black 25%, white 25%, white 37.5%, black 37.5%, black 50%, white 50%, white 62.5%, black 62.5%, black 75%, white 75%, white 87.5%, black 87.5%, black 100%)`,
          backgroundSize: "24px 38px",
          backgroundPosition: "12px 0",
          zIndex: 3,
        }}
      />

      {/* Línea vertical divisoria */}
      <div style={getVerticalDividerStyle()} />

      {sections.map((section) => (
        <React.Fragment key={section.level}>
          {/* Stage Izquierda */}
          {section.stageLeft?.holds.map((hold, i) => (
            <button
              key={`left-${section.level}-${i}`}
              type="button"
              style={getHoldStyle(hold, section.level, false)}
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
              style={getHoldStyle(hold, section.level, true)}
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
