import { useId } from "react";
import { getPlayerColor } from "../../../../util/playerColors";
import "./playerArea.css";

const PLAYER_STATES = {
  ACTIVE: "Choosing an action",
  PREPARING: "Preparing",
  CLIMBING: "Climbing",
  WAITING: "Waiting",
};

export default function PlayerArea({ match, players, onToggle, visible, currentUserUsername, turnAction }) {
  const panelId = useId();
  if (!players || players.length === 0) return null;

  const sortedPlayers = [...players].sort((a, b) => {
    if (a.username === currentUserUsername) return -1;
    if (b.username === currentUserUsername) return 1;
    return 0;
  });

  return (
    <aside className={`player-area-container${visible ? "" : " hidden"}`} aria-label="Players">
      <button
        type="button"
        className="player-area-toggle"
        aria-controls={panelId}
        aria-expanded={visible}
        onClick={onToggle}
      >
        {visible ? "Ocultar" : "Mostrar"}
      </button>
      <div className="player-area-panel" id={panelId} aria-hidden={!visible}>
        <h2 className="player-area-title">Players</h2>
        <div className="player-area-content">
          {sortedPlayers.map((player) => {
            const isYou = player.username === currentUserUsername;
            const isOnTurn = match?.currentTurnPlayer?.username === player.username;
            const state = PLAYER_STATES[player.playerState];
            const ropes = player.ropesInventory ?? [];

            return (
              <article
                key={player.id ?? player.username}
                className={`player-card${isOnTurn ? " player-card--on-turn" : ""}`}
                style={{ "--player-color": getPlayerColor(player.username, players) }}
              >
                <header className="player-card-header">
                  <span className="player-card-marker" aria-hidden="true" />
                  <h3 className="player-card-name">{player.username}</h3>
                  {isYou && <span className="player-card-self">You</span>}
                </header>
                <div className="player-card-status">
                  {isOnTurn && <strong>On turn</strong>}
                  {state && <span>{state}</span>}
                </div>
                <dl className="player-card-stats">
                  <div>
                    <dt>Turns</dt>
                    <dd>{player.numberTurns ?? 0}</dd>
                  </div>
                  <div>
                    <dt>Carabiners</dt>
                    <dd>{player.numberCarabiners ?? 0}</dd>
                  </div>
                </dl>
                <div className="player-card-equipment">
                  <h4>Ropes</h4>
                  {ropes.length > 0 ? (
                    <ul className="player-card-ropes">
                      {ropes.map((rope) => (
                        <li key={rope.id ?? rope.name}>
                          <span
                            className="player-rope-color"
                            style={{ backgroundColor: rope.ropeColor?.toLowerCase() }}
                            aria-hidden="true"
                          />
                          <span className="player-rope-name">{rope.name}</span>
                          <span className="player-rope-length">{rope.length} m</span>
                        </li>
                      ))}
                    </ul>
                  ) : (
                    <p className="player-card-empty">No ropes</p>
                  )}
                </div>
              </article>
            );
          })}
        </div>
        {visible && turnAction && <div className="player-area-actions">{turnAction}</div>}
      </div>
    </aside>
  );
}
