import { default as jwtDecode } from "jwt-decode";
import { useEffect, useState } from "react";
import { useNavigate } from "react-router-dom";
import { Button } from "reactstrap";
import tokenService from "../services/token.service";
import "../static/css/matches/lobby.css";
import getIdFromUrl from "../util/getIdFromUrl";

const jwt = tokenService.getLocalAccessToken();

export default function Lobby() {
  const [match, setMatch] = useState(null);
  const [players, setPlayers] = useState([]);
  const [copiedToClipboard, setCopiedToClipboard] = useState(false);
  const [copiedMsgFadeOut, setCopiedMsgFadeOut] = useState(false);
  const [startMatchPopup, setStartMatchPopup] = useState(false);
  const [startMatchFadeOut, setStartMatchFadeOut] = useState(false);
  const [currentPlayer, setCurrentPlayer] = useState(null);
  const [countdown, setCountdown] = useState(null); // Temporizador
  const [allReady, setAllReady] = useState(false); // Control para jugadores listos
  const navigate = useNavigate();
  const code = getIdFromUrl(2);

  
  
 


    useEffect(() => {
      fetchMatch();
      // Refrescar cada 5 segundos para actualizar la lista
      const interval = setInterval(() => {
          fetchMatch();
      }, 5000);

      return () => clearInterval(interval);
  }, []);



  const fetchMatch = async () => {
    try {
      const response = await fetch(`/api/v1/matches/code/${code}`, {
        headers: {
          Authorization: `Bearer ${jwt}`,
        },
      });
      if (!response.ok) {
        console.error("Error fetching match data");
        return;
      }
      const data = await response.json();
      setMatch(data);
      if (data.players) {
        setPlayers(data.players);
      } else {
        setPlayers([]);
      }
      setCurrentPlayer(
        data.players.find((player) => player.username === jwtDecode(jwt).sub)
      );
      setAllReady(data.players.every((player) => player.lobbyState === "READY")); // Verifica si todos los jugadores están listos
    } catch (error) {
      console.error("Error fetching match data:", error);
    }
  };

  // Actualización inicial de datos
  useEffect(() => {
    fetchMatch();

    // Actualización cada segundo
    const interval = setInterval(() => {
      fetchMatch();
    }, 1000);

    return () => clearInterval(interval);
  }, []);


  const copyToClipboard = (text) => {
    navigator.clipboard
      .writeText(text)
      .then(() => {
        setCopiedToClipboard(true);
        setCopiedMsgFadeOut(false);

        setTimeout(() => {
          setCopiedMsgFadeOut(true);
          setTimeout(() => {
            setCopiedToClipboard(false);
          }, 1000);
        }, 2000);
      })
      .catch((error) => {
        console.error("Error copying to clipboard:", error);
        setCopiedToClipboard(false);
      });
  };


  const toggleReadyStatus = async () => {
    try {
      const response = await fetch(`/api/v1/players/${match.code}/toggleReady`, {
        method: "PUT",
        headers: {
          Authorization: `Bearer ${jwt}`,
          "Content-Type": "application/json",
        },
      });
      if (!response.ok) {
        throw new Error("Failed to toggle player status");
      }
      fetchMatch(); // Recarga el estado de la partida después de cambiar
    } catch (error) {
      console.error("Error toggling player status:", error);
    }
  };


  useEffect(() => {
    if (allReady && countdown === null) {
      const currentPlayer = match.players.find(
        (player) => player.username === jwtDecode(jwt).sub
      );

      setCountdown(5); // Inicia el temporizador si todos están listos
      startGame();      // Carga todo

    } else if (!allReady) {
      setCountdown(null); // Detiene el temporizador si alguien no está listo
    }
  }, [allReady]);


  const updateStatusToPlaying = async () => {
    try {
      const response = await fetch(`/api/v1/matches/start/${match?.code}`, {
        method: "PUT",
        headers: {
          Authorization: `Bearer ${jwt}`,
          "Content-Type": "application/json",
        },
      });

      if (!response.ok) {
        throw new Error("Failed to update match status to Playing");
      }

      const data = await response.text();
      console.log("Match status updated to Playing:", data);
    } catch (error) {
      console.error("Error updating match status:", error);
    }
  };



  const changeStatusToNotReady = async () => {
    try {
      const response = await fetch(`/api/v1/players/${match.code}/notReady`, {
        method: "PUT",
        headers: {
          Authorization: `Bearer ${jwt}`,
          "Content-Type": "application/json",
        },
      });

      if (!response.ok) {
        throw new Error("Failed to update player status");
      }

      const data = await response.json();
      console.log("Player status updated to PREPARING (Not Ready):", data);

      // Opcional: recargar el estado del match si lo necesitas
      fetchMatch?.();
    } catch (error) {
      console.error("Error updating player status:", error);
    }
  };


  

  const gameBoard = match?.gameBoard; // Obtén el gameBoard del match 
  


  
  

  const initializeTurn = async () => {
    const jwt = tokenService.getLocalAccessToken(); // Obtén el token JWT del usuario actual

    try {
      const response = await fetch(`/api/v1/matches/${match?.code}/initializeTurn`, {
        method: 'PUT',
        headers: {
          Authorization: `Bearer ${jwt}`,
          'Content-Type': 'application/json',
        },
      });

      if (!response.ok) {
        const errorData = await response.json();
        throw new Error(errorData.message || 'Error initializing turn');
      }

      const updatedMatch = await response.json(); // Match actualizado con el primer turno asignado
      console.log('Turn initialized successfully:', updatedMatch);
      return updatedMatch;
    } catch (error) {
      console.error('Error initializing turn:', error);
      throw error;
    }
  };

  

  const startGame = async () => {
    try {
      // Llamar a las funciones necesarias de manera secuencial
       await initializeTurn(); // Asignar turnos
      await updateStatusToPlaying(); // Actualizar estado a "Playing"

      console.log("Game setup completed successfully!");
    } catch (error) {
      console.error("Error starting the game:", error);
      alert("Failed to start the game. Please try again.");
    }
  };

  useEffect(() => {
    if (countdown === null) return;
  
    if (countdown > 0) {
      const timer = setTimeout(() => {
        setCountdown((prev) => prev - 1);
      }, 1000);
  
      return () => clearTimeout(timer);
    }

    if (countdown === 0) {
      console.log("Game setup completed successfully!");
      navigate(`/matches/${match.code}/play`); // Navegar a la página de juego
      const executeFunctions = async () => {
  
        // Agregar un retraso de 2 segundos antes de ejecutar changeStatusToNotReady
        setTimeout(() => {
          changeStatusToNotReady();
        }, 6000);
      };
      
      executeFunctions(); // Ejecutar las funciones en orden
    }
  }, [countdown]);
  

  return (
    <div className="auth-page-container">
      <div className="lobby-page-container">
        <div className="welcome-div">
          <h1>!Bienvenido al lobby!</h1>
        </div>

        <div className="players-div">
          {players.length > 0 ? (
            players.map((player, index) => (
              <div key={index} className="player-square">
                <div className="playersName-div">{player.username}</div>
                <div
                  className="player-status"
                  style={{
                    color: player.lobbyState === 'READY' ? "blue" : "red", // Azul para Ready, rojo para Not Ready
                    fontWeight: "bold",
                  }}
                >
                  {player.lobbyState === 'READY' ? "Listo" : "No Listo"}
                </div>
              </div>
            ))
          ) : (
            <div className="no-players">No hay jugadores en esta partida.</div>
          )}
        </div>

        {countdown !== null && (
          <div className="countdown-timer">
            <h2>Comenzando el juego en {countdown}...</h2>
          </div>
        )}

        <div className="waitingText-div">
          {players.length >= 2 ? (
            <h2>
              Esperando a más jugadores... 
              <span style={{ color: "green" }}> [{players.length} / 4]</span>
              <span
                style={{
                  color: "green",
                  alignItems: "center",
                  marginTop: "10px",
                  display: "flex",
                }}
              >
                ¡Puedes empezar el juego ahora!
              </span>
            </h2>
          ) : (
            <h2>Esperando a más jugadores... [{players.length} / 4]</h2>
          )}
        </div>

        {/* <p>{jwt}</p> */}

        <div className="buttons-div">
          {match && match.isPublic === false && (
            <div>
              <Button
                className="room-code-button"
                onClick={() => copyToClipboard(match.code)}
              >
                Copiar código de partida
              </Button>
            </div>
          )}

          {copiedToClipboard && (
            <div className={`popup-message ${copiedMsgFadeOut ? "fade-out" : ""}`}>
              ¡Copiado al portapapeles!
            </div>
          )}

          <div
            style={{
              display: "flex",
              flexDirection: "column",
              alignItems: "center",
            }}
          >
          { players.length >= 2 && (
              <Button
                color={currentPlayer?.lobbyState === "READY" ? "danger" : "primary"} // 🔵 Azul si está Ready, 🔴 Rojo si está Not Ready
                onClick={toggleReadyStatus}
              >
                {currentPlayer?.lobbyState === "READY" ? "Not Ready" : "Ready"}
              </Button>
          )}
          </div>
          {startMatchPopup && (
            <div
              className={`popup-message ${startMatchFadeOut ? "fade-out" : ""}`}
              style={{ backgroundColor: "red" }}
            >
              ¡No hay suficientes jugadores para empezar el juego!
            </div>
          )}
        </div>

      </div>
    </div>
  );
}