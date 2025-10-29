import "./playerArea.css";
import { getPlayerColor } from "../../../../util/playerColors"; // AÑADIR ESTA LÍNEA

/*
// Mover el mapa fuera del componente para que persista entre renders
const PLAYER_COLORS = ["#e74c3c", "#3498db", "#2ecc71", "#f1c40f"];
const playerColorMap = new Map();

// Asignar colores basado en el orden original de jugadores, no en el orden sorted
function getPlayerColor(username, allPlayers) {
  if (playerColorMap.has(username)) return playerColorMap.get(username);

  // Usar el índice del jugador en el array ORIGINAL para asignar color consistente
  const originalIndex = allPlayers.findIndex(player => player.username === username);
  const colorIndex = originalIndex >= 0 ? originalIndex % PLAYER_COLORS.length : playerColorMap.size % PLAYER_COLORS.length;
  const assignedColor = PLAYER_COLORS[colorIndex];
  
  playerColorMap.set(username, assignedColor);
  return assignedColor;
}
*/
export default function PlayerArea({ match, players, onToggle, visible, currentUserUsername }) {
  if (!players || players.length === 0) return null;

  // Función para obtener el icono según el estado del jugador
  const getPlayerStateIcon = (playerState) => {
    switch(playerState) {
      case 'PREPARING':
        return '🧰';
      case 'CLIMBING':
        return '🧗‍♂️';
      case 'WAITING':
        return '⏳'
      case 'ACTIVE':
        return '🟩'
      default:
        return '';
    }
  };

  // Ordenar jugadores: el jugador actual primero, luego los demás
  const sortedPlayers = [...players].sort((a, b) => {
    if (a.username === currentUserUsername) return -1;
    if (b.username === currentUserUsername) return 1;
    return 0;
  });

  return (
    <div className={`player-area-container ${!visible ? "hidden" : ""}`}>
      <button className="toggle-btn" onClick={onToggle}>
        {visible ? "Ocultar" : "Mostrar"}
      </button>
      <h2>Players</h2>
      <div className="player-area-content">
        {sortedPlayers.map((player, idx) => {
          // Calcular el color usando el array original
          const playerColor = getPlayerColor(player.username, players);
          
          return (
              <div 
                key={idx} 
                className="player-card"
                style={{
                  border: player.username === currentUserUsername 
                    ? `6px solid ${playerColor}` // Más grueso para el jugador actual
                    : `4px solid ${playerColor}`, // Normal para otros jugadores
                  backgroundColor: `${playerColor}15`,
                  border: player.username === currentUserUsername 
                    ? "none" // Sin borde adicional para el jugador actual
                    : "1px solid #ddd" // Borde sutil para otros jugadores
                }}
              >
              <strong style={{ color: playerColor }}>
                {player.username}
                {player.username === currentUserUsername && " (You)"}
              </strong>
              <div>
                - CurrentTurn: <strong>{match.currentTurnPlayer.username === player.username ? "✅" : "❌"}</strong>
              </div>
              <div>
                - Number of Turns: <strong>{player.numberTurns}💫</strong>
              </div>
              <div>
                - Carabiners: <strong>{player.numberCarabiners}</strong>
              </div>
              
              <div>
                - Player state: <strong>{getPlayerStateIcon(player.playerState)} {player.playerState}</strong>
              </div>

              <div>
                - Ropes:
                {player.ropesInventory && player.ropesInventory.length > 0 ? (
                  player.ropesInventory.map((rope, i) => (
                    <div key={i} style={{ color: rope.ropeColor.toLowerCase(), fontWeight: 'bold' }}>
                      {rope.name} - {rope.length}m
                    </div>
                  ))
                ) : (
                  <em>Without ropes</em>
                )}
              </div>
            </div>
          );
        })}
      </div>
    </div>
  );
}