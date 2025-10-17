
import jwtDecode from "jwt-decode";
import { useEffect, useMemo, useState } from "react";
import tokenService from "../../services/token.service";
import getErrorModal from "../../util/getErrorModal";
import getIdFromUrl from "../../util/getIdFromUrl";
import useAutoFetchState from "../../util/useAutoFetchState";
import GameboardView from "./components/gameboard/GameboardView";
import PlayerArea from "./components/players/PlayerArea";
import RopeBoard from "./components/ropes/RopeBoard";
import getStateChoiceModal from "../../util/getStateChoiceModal";

export default function MatchPlay() {
    
    // Extract the match code from the URL
    const code = getIdFromUrl(2);

    // Get the JWT token from the token service
    const jwt = tokenService.getLocalAccessToken(); 

    //playeUsername
    const username = useMemo(() => jwtDecode(jwt)?.sub, [jwt]);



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
    const [errorVisible, setVisible] = useState(false);
    const [errorMessage, setMessage] = useState("");
    const [playersVisible, setPlayersVisible] = useState(true);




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
            setMessage(error);
            setVisible(true);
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
            setMessage("Unexpected error setting player state.");
            setVisible(true);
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
            setMessage(errorMessage);
            setVisible(true);
            return;
            }

            const rope = await response.json();
            console.log("Rope assigned:", rope);

        } catch (error) {
            setMessage("Unexpected error assigning rope.");
            setVisible(true);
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
            setMessage(errorMessage);
            setVisible(true);
            return;
            }

            const rope = await response.json();
            console.log("Next shortest rope assigned:", rope);

        } catch (error) {
            setMessage("Unexpected error assigning next rope.");
            setVisible(true);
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
            setMessage(errorText || "Error deleting rope");
            setVisible(true);
            return;
            }

            const deletedRope = await response.json();
            console.log("Deleted shortest rope:", deletedRope);
        } catch (error) {
            setMessage("Unexpected error deleting rope.");
            setVisible(true);
        }
    };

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

            if (!response.ok) {
            const error = await response.text();
            console.error("Error moving player:", error);
            alert(error);
            return;
            }

            const updatedPlayer = await response.json();
            console.log("Player moved successfully:", updatedPlayer);
            // aquí puedes refrescar el estado del juego
        } catch (error) {
            console.error("Unexpected error:", error);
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
                setMessage(errorText || "Error adding carabiner");
                setVisible(true);
                return;
            }

            const updatedRope = await response.json();
            console.log("Carabiner added to rope:", updatedRope);
        } catch (error) {
            setMessage("Unexpected error adding carabiner.");
            setVisible(true);
        }
    };


    return (    
        <div>
            <div style={{ display: "flex", flexDirection: "column", alignItems: "center", margin: "30px 0" }}>
                <h1>Rocodromo</h1>
                <p>Match code: {code}</p>
                <p>Current turn: {currentTurn}</p>
                <p>Sections in board: {gameboard?.sections?.length || 0}</p>
            </div>
            
            {/* Jugadores en la derecha */}
            <PlayerArea
                players={match?.players || []}
                visible={playersVisible}
                onToggle={() => setPlayersVisible(!playersVisible)}
            />

            <div style={{ display: "flex", justifyContent: "center", margin: "30px 0" }}>
                {gameboard?.sections && <GameboardView
                                sections={gameboard.sections}
                                onHoldClick={movePlayer}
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
            {getErrorModal(setVisible, errorVisible, errorMessage)}
        </div>
    );
}
