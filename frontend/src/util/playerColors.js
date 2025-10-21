const PLAYER_COLORS = ["#e74c3c", "#3498db", "#2ecc71", "#f1c40f"];
const playerColorMap = new Map();

// Función para obtener color estable por usuario
export function getPlayerColor(username, allPlayers = []) {
  if (playerColorMap.has(username)) {
    return playerColorMap.get(username);
  }

  // Si tenemos la lista de todos los jugadores, usar el índice para asignar color
  if (allPlayers.length > 0) {
    const playerIndex = allPlayers.findIndex(player => 
      player.username === username || player === username
    );
    if (playerIndex >= 0) {
      const color = PLAYER_COLORS[playerIndex % PLAYER_COLORS.length];
      playerColorMap.set(username, color);
      return color;
    }
  }

  // Fallback: usar el tamaño actual del mapa
  const color = PLAYER_COLORS[playerColorMap.size % PLAYER_COLORS.length];
  playerColorMap.set(username, color);
  return color;
}

// Función para resetear colores (útil cuando cambia la partida)
export function resetPlayerColors() {
  playerColorMap.clear();
}

// Función para inicializar colores con una lista de jugadores
export function initializePlayerColors(players) {
  playerColorMap.clear();
  players.forEach((player, index) => {
    const username = player.username || player;
    const color = PLAYER_COLORS[index % PLAYER_COLORS.length];
    playerColorMap.set(username, color);
  });
}