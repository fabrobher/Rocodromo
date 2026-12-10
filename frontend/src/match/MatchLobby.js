import jwtDecode from "jwt-decode";
import { useEffect, useState } from "react";
import { useNavigate, useParams } from "react-router-dom";
import tokenService from "../services/token.service";
import useAutoFetchState from "../util/useAutoFetchState";
import lobbyPhoto from "../static/images/Rocodromo-img02.jpg";
import "../static/css/matches/lobby.css";

const MIN_PLAYERS = 2;
const MAX_PLAYERS = 4;
const COUNTDOWN_SECONDS = 5;

async function updateLobby(path, jwt) {
  const response = await fetch(`/api/v1/${path}`, {
    method: "PUT",
    headers: { Authorization: `Bearer ${jwt}` },
  });
  if (!response.ok) throw new Error(`Lobby request failed (${response.status})`);
}

export default function MatchLobby() {
  const { code } = useParams();
  const navigate = useNavigate();
  const jwt = tokenService.getLocalAccessToken();
  const username = jwt ? jwtDecode(jwt).sub : null;
  const [loadError, setLoadError] = useState(null);
  const [match, , refreshMatch] = useAutoFetchState(null, `/api/v1/matches/code/${code}`, jwt, setLoadError);
  const [readyPending, setReadyPending] = useState(false);
  const [readyError, setReadyError] = useState(false);
  const [copyStatus, setCopyStatus] = useState(null);
  const [countdown, setCountdown] = useState(null);
  const [startStatus, setStartStatus] = useState(null);

  const players = match?.players ?? [];
  const currentPlayer = players.find((player) => player.username === username);
  const readyCount = players.filter((player) => player.lobbyState === "READY").length;
  const enoughPlayers = players.length >= MIN_PLAYERS;
  const allReady = enoughPlayers && readyCount === players.length;
  const isReady = currentPlayer?.lobbyState === "READY";
  const isPrivate = match?.isPublic === false;

  useEffect(() => {
    if (!allReady) {
      setCountdown(null);
      setStartStatus(null);
      return;
    }

    let active = true;
    setCountdown(COUNTDOWN_SECONDS);
    setStartStatus("starting");
    async function startGame() {
      try {
        await updateLobby(`matches/${code}/initializeTurn`, jwt);
        if (!active) return;
        await updateLobby(`matches/start/${code}`, jwt);
        if (active) setStartStatus("started");
      } catch (error) {
        if (active) {
          setCountdown(null);
          setStartStatus("failed");
        }
        console.error("Error starting the match:", error);
      }
    }

    startGame();
    return () => { active = false; };
  }, [allReady, code, jwt]);

  useEffect(() => {
    if (countdown === null || !allReady) return;
    if (countdown > 0) {
      const timer = window.setTimeout(() => setCountdown(countdown - 1), 1000);
      return () => window.clearTimeout(timer);
    }
    if (startStatus === "started") {
      navigate(`/matches/${code}/play`);
      // Give other clients time to finish their countdown before resetting the ready state.
      window.setTimeout(() => {
        updateLobby(`players/${code}/notReady`, jwt).catch(console.error);
      }, 6000);
    }
  }, [allReady, countdown, startStatus, code, jwt, navigate]);

  useEffect(() => {
    if (copyStatus !== "copied") return;
    const timer = window.setTimeout(() => setCopyStatus(null), 2200);
    return () => window.clearTimeout(timer);
  }, [copyStatus]);

  async function toggleReady() {
    setReadyPending(true);
    setReadyError(false);
    try {
      await updateLobby(`players/${code}/toggleReady`, jwt);
      await refreshMatch();
    } catch (error) {
      setReadyError(true);
      console.error("Error updating ready status:", error);
    } finally {
      setReadyPending(false);
    }
  }

  async function copyCode() {
    try {
      await navigator.clipboard.writeText(code);
      setCopyStatus("copied");
    } catch {
      setCopyStatus("failed");
    }
  }

  let startMessage = "La partida empieza cuando todos estén listos.";
  if (!match) startMessage = "Cargando la partida…";
  else if (!enoughPlayers) startMessage = "Se necesitan al menos dos jugadores para empezar.";
  else if (countdown > 0) startMessage = `La partida empieza en ${countdown} s`;
  else if (countdown === 0) startMessage = "Abriendo el tablero…";

  return (
    <main className="match-lobby">
      <div className="lobby-shell">
        <header className="lobby-hero">
          <div className="lobby-hero-content">
            <p className="lobby-context">Sala de espera</p>
            <h1>{match?.name || "Rocódromo"}</h1>
            {match && <p className="lobby-visibility">{isPrivate ? "Partida privada" : "Partida pública"}</p>}
          </div>
          <img className="lobby-hero-image" src={lobbyPhoto} alt="" />
        </header>

        <div className="lobby-layout">
          <section className="lobby-card lobby-roster" aria-labelledby="lobby-players-title">
            <div className="lobby-card-heading">
              <h2 id="lobby-players-title">Jugadores</h2>
              {match && <span className="lobby-capacity">{players.length} / {MAX_PLAYERS} plazas</span>}
            </div>
            {players.length > 0 ? (
              <ul className="lobby-players">
                {players.map((player) => {
                  const playerReady = player.lobbyState === "READY";
                  const isYou = player.username === username;
                  return (
                    <li key={player.id ?? player.username} className="lobby-player">
                      <span className={`lobby-avatar${isYou ? " lobby-avatar--you" : ""}`} aria-hidden="true">
                        {Array.from(player.username)[0]?.toLocaleUpperCase()}
                      </span>
                      <div className="lobby-player-name">
                        <strong>{player.username}</strong>
                        {isYou && <span>Tú</span>}
                      </div>
                      <span className={`lobby-player-status${playerReady ? " lobby-player-status--ready" : ""}`}>
                        {playerReady ? "Listo" : "Pendiente"}
                      </span>
                    </li>
                  );
                })}
              </ul>
            ) : (
              <div className="lobby-empty" role="status">
                <p>{match ? "Aún no hay jugadores en esta partida." : loadError || "Cargando jugadores…"}</p>
                {!match && loadError && (
                  <button type="button" className="lobby-button lobby-button--secondary" onClick={refreshMatch}>
                    Reintentar
                  </button>
                )}
              </div>
            )}
          </section>

          <div className="lobby-sidebar">
            <section className="lobby-card lobby-start" aria-labelledby="lobby-start-title">
              <h2 id="lobby-start-title">Inicio de partida</h2>
              <p className={countdown === null ? "lobby-detail" : "lobby-countdown"} role="status">
                {startMessage}
              </p>
              <div className="lobby-progress-group">
                <span>{readyCount} de {players.length} listos</span>
                <progress aria-label="Jugadores listos" value={readyCount} max={Math.max(MIN_PLAYERS, players.length)} />
              </div>
              <button
                type="button"
                className={`lobby-button${isReady ? " lobby-button--secondary" : ""}`}
                onClick={toggleReady}
                disabled={!enoughPlayers || !currentPlayer || readyPending}
              >
                {readyPending ? "Guardando…" : isReady ? "Not Ready" : "Ready"}
              </button>
              {readyError && <p className="lobby-error" role="alert">No se pudo actualizar tu estado. Inténtalo de nuevo.</p>}
              {startStatus === "failed" && (
                <p className="lobby-error" role="alert">No se pudo iniciar la partida. Pulsa Not Ready y vuelve a marcarte como listo.</p>
              )}
            </section>

            {isPrivate && (
              <section className="lobby-card lobby-invite" aria-labelledby="lobby-invite-title">
                <h2 id="lobby-invite-title">Invitar jugadores</h2>
                <p className="lobby-detail">Comparte este código para que se unan a la partida.</p>
                <div className="lobby-invite-code">
                  <code>{code}</code>
                  <button type="button" className="lobby-button lobby-button--secondary" onClick={copyCode} aria-label="Copiar código de partida">
                    {copyStatus === "copied" ? "Copiado" : "Copiar"}
                  </button>
                </div>
                {copyStatus === "copied" && <span className="visually-hidden" role="status">Código copiado</span>}
                {copyStatus === "failed" && <p className="lobby-error" role="status">Puedes seleccionar y copiar el código manualmente.</p>}
              </section>
            )}
          </div>
        </div>
      </div>
    </main>
  );
}
