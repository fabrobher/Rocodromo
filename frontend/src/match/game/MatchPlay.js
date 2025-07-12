
import tokenService from "../../services/token.service";
import { useEffect, useState } from "react";
import useAutoFetchState from "../../util/useAutoFetchState";
import getIdFromUrl from "../../util/getIdFromUrl";




export default function MatchPlay() {
    
    // Extract the match code from the URL
    const code = getIdFromUrl(2);

    // Get the JWT token from the token service
    const jwt = tokenService.getLocalAccessToken();


    // Use the custom hook to fetch match and gameboard data
    const [match, setMatch] = useAutoFetchState(null, `/api/v1/matches/code/${code}`, jwt);
    const [gameboard, setGameboard] = useAutoFetchState(null, `/api/v1/matches/code/${code}/gameboard`, jwt);

    return (
        <div>
            <h1>Play Game</h1>
            <p>Match code: {match?.code}</p>
            <p>Current turn: {match?.currentTurnPlayer?.username}</p>
            <p>Sections in board: {gameboard?.sections?.length || 0}</p>
        </div>
    );
}
