
import jwtDecode from "jwt-decode";
import { useEffect, useMemo, useState } from "react";
import tokenService from "../../services/token.service";
import getErrorModal from "../../util/getErrorModal";
import getIdFromUrl from "../../util/getIdFromUrl";
import useAutoFetchState from "../../util/useAutoFetchState";
import PlayerArea from "./components/players/PlayerArea";
import RopeBoard from "./components/ropes/RopeBoard";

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
    
    //Errores
    const [errorVisible, setVisible] = useState(false);
    const [errorMessage, setMessage] = useState("");
    const [playersVisible, setPlayersVisible] = useState(true);




    useEffect(() => {
    setCurrentTurn(match?.currentTurnPlayer?.username);
    }, [match]);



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
            <h1>Play Game</h1>
            <p>Match code: {code}</p>
            <p>Current turn: {currentTurn}</p>
            <p>Sections in board: {gameboard?.sections?.length || 0}</p>

            
            {/* Jugadores en la derecha */}
            <PlayerArea
                players={match?.players || []}
                visible={playersVisible}
                onToggle={() => setPlayersVisible(!playersVisible)}
            />
            <div>
                <RopeBoard
                ropesByColor={ropesByColor}
                onTakeRope={onTakeRope}
                onAddCarabiner={onAddCarabiner}
                />
            </div>
            {getErrorModal(setVisible, errorVisible, errorMessage)}
        </div>
    );
}
