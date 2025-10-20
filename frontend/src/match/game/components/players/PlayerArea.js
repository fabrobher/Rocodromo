import "./playerArea.css";

export default function PlayerArea({ players, onToggle, visible }) {
  if (!players || players.length === 0) return null;

  return (
    <div className={`player-area-container ${!visible ? "hidden" : ""}`}>
      <button className="toggle-btn" onClick={onToggle}>
        {visible ? "Ocultar" : "Mostrar"}
      </button>
      <h2>Players</h2>
      <div className="player-area-content">
        {players.map((player, idx) => (
          <div key={idx} className="player-card">
            <strong>{player.username}</strong>
            <div>
              Carabiners: <strong>{player.numberCarabiners}</strong>
            </div>
             <div>
              Player state: <strong>{player.playerState}</strong>
            </div>
            <div>
              Current Hold: <strong>{player.currentHold?.name || "Null"}</strong>
            </div>
            <div>
              {player.ropesInventory && player.ropesInventory.length > 0 ? (
                player.ropesInventory.map((rope, i) => (
                  <div key={i} style={{ color: rope.ropeColor.toLowerCase(), fontWeight: 'bold' }}>
                    {rope.name}
                  </div>
                ))
              ) : (
                <em>Without ropes</em>
              )}
            </div>
          </div>
        ))}
      </div>
    </div>
  );
}
