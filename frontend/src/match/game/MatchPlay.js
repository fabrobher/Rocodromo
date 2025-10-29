
import jwtDecode from "jwt-decode";
import { useEffect, useMemo, useState } from "react";
import tokenService from "../../services/token.service";
import getErrorModal from "../../util/getErrorModal";
import getIdFromUrl from "../../util/getIdFromUrl";
import getStateChoiceModal from "../../util/getStateChoiceModal";
import useAutoFetchState from "../../util/useAutoFetchState";
import GameboardView from "./components/gameboard/GameboardView";
import PlayerArea from "./components/players/PlayerArea";
import RopeBoard from "./components/ropes/RopeBoard";
import { getPlayerColor } from "../../util/playerColors";
import "./matchPlay.css";
import { useNavigate } from "react-router-dom";

export default function MatchPlay() {
    
    // Extract the match code from the URL
    const code = getIdFromUrl(2);

    // Get the JWT token from the token service
    const jwt = tokenService.getLocalAccessToken(); 

    //playeUsername
    const username = useMemo(() => jwtDecode(jwt)?.sub, [jwt]);
    
    // navigate
    const navigate = useNavigate();

    // Use the custom hook to fetch match and gameboard data
    const [match, setMatch] = useAutoFetchState(null, `/api/v1/matches/code/${code}`, jwt);
    // Fetch gameboard
    const [gameboard, setGameboard] = useAutoFetchState(null, `/api/v1/matches/code/${code}/gameboard`, jwt);
    // Fetch Ropes Gameboard
    const [ropes, setRopes] = useAutoFetchState([], `/api/v1/matches/code/${code}/ropes`, jwt);

    //Variables juego
    const [currentTurn, setCurrentTurn] = useState()
    const [stateModalVisible, setStateModalVisible] = useState(null);
    const [currentPlayer, setCurrentPlayer] = useState(null); 

    
    //Errores
    const [errorVisible, setErrorVisible] = useState(false);
    const [errorMessage, setErrorMessage] = useState("");
    const [playersVisible, setPlayersVisible] = useState(true);

    // Final partida
    const [finalRoundAlertShown, setFinalRoundAlertShown] = useState(false);




    // Sincroniza info del match -> turno y tu jugador
    useEffect(() => {
        setCurrentTurn(match?.currentTurnPlayer?.username);
        if (match?.players && username) {
        const me = match.players.find((p) => p.username === username);
        setCurrentPlayer(me || null);
        }
    }, [match, username]);


    // Mostrar el modal SOLO cuando es tu turno y estás en ACTIVE
    useEffect(() => {
        if (
        currentTurn === username &&
        currentPlayer?.playerState === "ACTIVE"
        ) {
        setStateModalVisible(true);
        } else {
        setStateModalVisible(false);
        }
        
    }, [currentTurn, username, currentPlayer]);

    useEffect(() => {
        if (errorVisible) {
            document.body.style.overflow = "hidden";
        } else {
            document.body.style.overflow = "auto";
        }
        
        return () => {
            document.body.style.overflow = "auto";
        };
    }, [errorVisible]);


    // Mostrar aviso global cuando se active la ronda final
    useEffect(() => {
        if (match?.isFinalRound) {
            const turns = match.turnsToEnd ?? "unknown";
            setErrorMessage(`Final round activated! Last turn before the match ends.`);
            setErrorVisible(true);
        }
    }, [match?.isFinalRound]);



    // Detectar fin de partida
    useEffect(() => {
        if (!match) return;
        const finished = match.statusGame === "FINISHED" || match.result === true;
        if (finished) {
            navigate(`/matches/${code}/victory`);
        }
    }, [match, code, navigate]);



    // Lógica turno ---------------------------------------------
    const onChooseState = async (state) => {
        try {
            const response = await fetch(`/api/v1/matches/${code}/setState/${state}`, {
            method: "PUT",
            headers: {
                Authorization: `Bearer ${jwt}`,
            },
            });

            if (!response.ok) {
            const error = await response.text();
            setErrorMessage(error);
            setErrorVisible(true);
            return;
            }

            const updatedPlayer = await response.json();
            console.log("Player state updated:", updatedPlayer);

            // Cierra el modal y refresca la partida
            setStateModalVisible(false);

            // Actualiza los datos del match
            const refreshed = await fetch(`/api/v1/matches/code/${code}`, {
            headers: { Authorization: `Bearer ${jwt}` },
            });
            setMatch(await refreshed.json());
        } catch (error) {
            setErrorMessage("Unexpected error setting player state.");
            setErrorVisible(true);
        }
    };



    // Lógica cuerdas ---------------------------------------------
    // Agrupar cuerdas por color (solo cuando ropes cambie)
    const ropesByColor = useMemo(() => {
        const grouped = {
        red: [],
        blue: [],
        green: [],
        purple: [],
        orange: []
        };

        ropes.forEach((rope) => {
        const color = rope.ropeColor.toLowerCase();
        if (grouped[color]) {
            grouped[color].push(rope);
        }
        });

        return grouped;
    }, [ropes]);


    const onTakeRope = async (color) => {
        try {
            const response = await fetch(`/api/v1/matches/${code}/assignRope/${color}`, {
            method: "PUT",
            headers: {
                Authorization: `Bearer ${jwt}`,
                "Content-Type": "application/json"
            }
            });

            if (!response.ok) {
            const errorMessage = await response.text(); // 👈 esto ahora sí tiene contenido
            setErrorMessage(errorMessage);
            setErrorVisible(true);
            return;
            }

            const rope = await response.json();
            console.log("Rope assigned:", rope);

        } catch (error) {
            setErrorMessage("Unexpected error assigning rope.");
            setErrorVisible(true);
        }
    };

    const onTakeNextRope = async (color) => {
        try {
            const response = await fetch(`/api/v1/matches/${code}/assignNextRope/${color}`, {
            method: "PUT",
            headers: {
                Authorization: `Bearer ${jwt}`,
                "Content-Type": "application/json"
            }
            });

            if (!response.ok) {
            const errorMessage = await response.text();
            setErrorMessage(errorMessage);
            setErrorVisible(true);
            return;
            }

            const rope = await response.json();
            console.log("Next shortest rope assigned:", rope);

        } catch (error) {
            setErrorMessage("Unexpected error assigning next rope.");
            setErrorVisible(true);
        }
    };


    const onDeleteShortestRope = async (color) => {
        try {
            const response = await fetch(`/api/v1/matches/${code}/deleteRope/${color}`, {
            method: "PUT",
            headers: {
                Authorization: `Bearer ${jwt}`,
                "Content-Type": "application/json"
            }
            });

            if (!response.ok) {
            const errorText = await response.text();
            setErrorMessage(errorText || "Error deleting rope");
            setErrorVisible(true);
            return;
            }

            const deletedRope = await response.json();
            console.log("Deleted shortest rope:", deletedRope);
        } catch (error) {
            setErrorMessage("Unexpected error deleting rope.");
            setErrorVisible(true);
        }
    };

    // Mover jugador a un hold ---------------------------------------------

    // Mover jugador a un hold ---------------------------------------------
    const movePlayer = async (holdId) => {
        try {
            const response = await fetch(`/api/v1/matches/${match.code}/move`, {
            method: "PUT",
            headers: {
                Authorization: `Bearer ${jwt}`,
                "Content-Type": "application/json",
            },
            body: JSON.stringify({
                username: jwtDecode(jwt).sub, // jugador actual
                holdId: holdId, // hold seleccionado
            }),
            });

            const text = await response.text(); // 👈 siempre obtenemos texto, no JSON

            if (!response.ok) {
            //  Si el backend lanza un IllegalStateException, llega aquí como texto plano
            console.warn(" Move response:", text);
            setErrorMessage(text);       // mensaje para el modal
            setErrorVisible(true);       // abre el modal
            return;
            }

            console.log(" Player moved successfully:", text);
            // Opcional: refrescar estado del juego si quieres ver el cambio visual
            // await fetchMatch();

        } catch (error) {
            console.error(" Unexpected error:", error);
            setErrorMessage("Unexpected error moving player.");
            setErrorVisible(true);
        }
    };









    const onAddCarabiner = async (color) => {
        try {
            const response = await fetch(`/api/v1/matches/${code}/addCarabiner/${color}`, {
                method: "PUT",
                headers: {
                    Authorization: `Bearer ${jwt}`,
                    "Content-Type": "application/json"
                }
            });

            if (!response.ok) {
                const errorText = await response.text();
                setErrorMessage(errorText || "Error adding carabiner");
                setErrorVisible(true);
                return;
            }

            const updatedRope = await response.json();
            console.log("Carabiner added to rope:", updatedRope);
        } catch (error) {
            setErrorMessage("Unexpected error adding carabiner.");
            setErrorVisible(true);
        }
    };




    const onStick = async () => {
        try {
            const response = await fetch(`/api/v1/matches/${code}/stick`, {
            method: "PUT",
            headers: {
                Authorization: `Bearer ${jwt}`,
                "Content-Type": "application/json",
            },
            });

            if (!response.ok) {
            // Si el backend devuelve error -> procesamos el JSON con mensaje
            const errorData = await response.json().catch(() => ({}));
            const errorMsg = errorData.error || "Error while sticking.";
            setErrorMessage(errorMsg);
            setErrorVisible(true);
            return;
            }

            // ✅ Si la respuesta es correcta, ahora devuelve un objeto Match
            const updatedMatch = await response.json();
            setMatch(updatedMatch);

        } catch (error) {
            console.error("Unexpected error while sticking:", error);
            setErrorMessage("Unexpected error while trying to stick.");
            setErrorVisible(true);
        }
    };





    



    


    return (    
        <div>
            <div style={{ display: "flex", flexDirection: "column", alignItems: "center", margin: "30px 0" }}>
                <h1>Rocodromo</h1>
               <div style={{ display: "flex", alignItems: "center", gap: "10px" }}>
                    <span>Match Code:</span>
                    <span className="match-code-box">{code}</span>
                </div>
                <p>Current turn: <span style={{ color: getPlayerColor(currentTurn, match?.players || []), fontWeight: 'bold' }}>{currentTurn}</span></p>
            </div>
            
            {/* BARRA ROJA: muestra el jugador del último turno y el número de turno (current player's numberTurns) */}
            {match?.isFinalRound && (
                <div className="final-turn-line" role="status" aria-live="polite">
                    Last turn: <strong style={{textTransform: 'none'}}>{currentTurn || (currentPlayer?.username)}</strong>
                </div>
            )}
            <PlayerArea
                match={match}
                players={match?.players || []}
                visible={playersVisible}
                onToggle={() => setPlayersVisible(!playersVisible)}
                currentUserUsername={username} 
            />

            {/* BOTÓN PARA PLANTARSE */}
            <div style={{ display: "flex", justifyContent: "center", margin: "10px 0" }}>
                <button
                    onClick={onStick}
                    className="stick-button"
                    title="To stick: you should be on a stage of level 3 holds to stick."
                >
                    🏁To stick
                </button>
            </div>

            <div style={{ display: "flex", justifyContent: "center", margin: "30px 0" }}>
                {gameboard?.sections && <GameboardView
                                sections={gameboard.sections}
                                onHoldClick={movePlayer}
                                currentPlayer={currentPlayer}
                                match= {match}
                                />}
            </div>

            <div>
                <RopeBoard
                ropesByColor={ropesByColor}
                onTakeRope={onTakeRope}
                onAddCarabiner={onAddCarabiner}
                onDeleteShortestRope={onDeleteShortestRope}
                onTakeNextRope={onTakeNextRope}  
                />
            </div>
            {getStateChoiceModal(setStateModalVisible, stateModalVisible, onChooseState)}
            {getErrorModal(setErrorVisible, errorVisible, errorMessage)}
        </div>
    );
}
