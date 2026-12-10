import jwtDecode from "jwt-decode";
import { useEffect, useMemo, useRef, useState } from "react";
import { useNavigate } from "react-router-dom";
import tokenService from "../../services/token.service";
import getErrorModal from "../../util/getErrorModal";
import getIdFromUrl from "../../util/getIdFromUrl";
import useAutoFetchState from "../../util/useAutoFetchState";
import TurnActionChoice from "./components/TurnActionChoice";
import GameboardView from "./components/gameboard/GameboardView";
import PlayerArea from "./components/players/PlayerArea";
import RopeBoard from "./components/ropes/RopeBoard";
import "./matchPlay.css";

const MAX_CLIMBS_PER_TURN = 3;

export default function MatchPlay() {
    const code = getIdFromUrl(2);
    const jwt = tokenService.getLocalAccessToken();
    const username = useMemo(() => jwtDecode(jwt)?.sub, [jwt]);
    const navigate = useNavigate();

    const matchUrl = `/api/v1/matches/code/${code}`;
    const [match, , refreshMatch] = useAutoFetchState(null, matchUrl, jwt);
    const [gameboard, , refreshGameboard] = useAutoFetchState(null, `${matchUrl}/gameboard`, jwt);
    const [ropes, , refreshRopes] = useAutoFetchState([], `${matchUrl}/ropes`, jwt);

    const turnPlayer = match?.currentTurnPlayer;
    const currentTurn = turnPlayer?.username;
    const currentPlayer = match?.players?.find((player) => player.username === username);
    const matchInProgress = match?.statusGame === "IN_PROGRESS";
    const isYourTurn = matchInProgress && currentTurn === username;
    const canChooseTurnAction = isYourTurn && turnPlayer?.playerState === "ACTIVE";
    const isYourPreparingTurn = isYourTurn && turnPlayer?.playerState === "PREPARING";
    const isClimbingTurn = turnPlayer?.playerState === "CLIMBING";
    const climbsThisTurn = turnPlayer?.climbsThisTurn ?? 0;
    const canEndTurn = isYourPreparingTurn || (isYourTurn && isClimbingTurn && climbsThisTurn > 0);
    const actionInFlight = useRef(false);

    const [actionPending, setActionPending] = useState(false);
    const [errorVisible, setErrorVisible] = useState(false);
    const [errorMessage, setErrorMessage] = useState("");
    const [playersVisible, setPlayersVisible] = useState(true);

    useEffect(() => {
        document.body.style.overflow = errorVisible ? "hidden" : "auto";
        return () => {
            document.body.style.overflow = "auto";
        };
    }, [errorVisible]);

    useEffect(() => {
        if (match?.isFinalRound) {
            setErrorMessage("Final round activated! Last turn before the match ends.");
            setErrorVisible(true);
        }
    }, [match?.isFinalRound]);

    useEffect(() => {
        if (match?.statusGame === "FINISHED" || match?.result === true) {
            navigate(`/matches/${code}/victory`);
        }
    }, [match, code, navigate]);

    const ropesByColor = useMemo(() => {
        const grouped = { red: [], blue: [], green: [], purple: [], orange: [] };
        ropes.forEach((rope) => {
            const color = rope.ropeColor.toLowerCase();
            grouped[color]?.push(rope);
        });
        return grouped;
    }, [ropes]);

    const runGameAction = async (action, fallbackError, { body, boardChanged, reserveChanged } = {}) => {
        if (actionInFlight.current) return;
        actionInFlight.current = true;
        setActionPending(true);

        try {
            const response = await fetch(`/api/v1/matches/${code}/${action}`, {
                method: "PUT",
                headers: {
                    Authorization: `Bearer ${jwt}`,
                    "Content-Type": "application/json",
                },
                body: body && JSON.stringify(body),
            });

            const text = await response.text();
            if (!response.ok) {
                const isJson = response.headers.get("content-type")?.includes("application/json");
                const error = isJson && text ? JSON.parse(text) : null;
                setErrorMessage(error?.message || error?.error || text || fallbackError);
                setErrorVisible(true);
            }
        } catch {
            setErrorMessage(fallbackError);
            setErrorVisible(true);
        } finally {
            // A rejected move can still return a rope to the reserve or end the turn.
            await Promise.all([
                refreshMatch(),
                boardChanged && refreshGameboard(),
                reserveChanged && refreshRopes(),
            ]);
            actionInFlight.current = false;
            setActionPending(false);
        }
    };

    const onChooseState = (state) => runGameAction(`setState/${state}`, "Could not select an action.");
    const onEndTurn = () => runGameAction("changeTurn", "Could not end the turn.");
    const onStick = () => runGameAction("stick", "Error while sticking.");
    const movePlayer = (holdId) => runGameAction("move", "Could not move the player.", {
        body: { username, holdId },
        boardChanged: true,
        reserveChanged: true,
    });

    const onTakeRope = (color) => runGameAction(`assignRope/${color}`, "Could not take the rope.", {
        reserveChanged: true,
    });
    const onTakeNextRope = (color) => runGameAction(`assignNextRope/${color}`, "Could not take the longer rope.", {
        reserveChanged: true,
    });
    const onDeleteShortestRope = (color) => runGameAction(`deleteRope/${color}`, "Could not return the rope.", {
        reserveChanged: true,
    });
    const onAddCarabiner = (color) => runGameAction(`addCarabiner/${color}`, "Could not add the carabiner.", {
        reserveChanged: true,
    });

    const endTurnButton = canEndTurn && (
        <button type="button" className="btn btn-danger fw-bold shadow-sm" onClick={onEndTurn} disabled={actionPending}>
            End turn
        </button>
    );

    return (
        <div>
            {matchInProgress && currentTurn && (
                <div className="sticky-top d-flex justify-content-center p-2 pe-none">
                    <div className="d-flex flex-wrap align-items-center justify-content-center gap-2 mw-100 px-3 py-2 rounded-3 text-bg-dark shadow-sm pe-auto">
                        <div className="fw-bold text-break" role="status" aria-atomic="true">
                            {isYourTurn ? "Your turn" : `${currentTurn}'s turn`}
                        </div>
                        {canChooseTurnAction && <TurnActionChoice onChoose={onChooseState} disabled={actionPending} />}
                    </div>
                </div>
            )}
            <div style={{ display: "flex", flexDirection: "column", alignItems: "center", margin: "30px 0" }}>
                <h1>Rocodromo</h1>
                <div style={{ display: "flex", alignItems: "center", gap: "10px" }}>
                    <span>Match Code:</span>
                    <span className="match-code-box">{code}</span>
                </div>
                {isClimbingTurn && (
                    <p role="status">Climbs: {climbsThisTurn}/{MAX_CLIMBS_PER_TURN}</p>
                )}
            </div>

            {match?.isFinalRound && (
                <div className="final-turn-line" role="status" aria-live="polite">
                    Last turn: <strong style={{ textTransform: "none" }}>{currentTurn || currentPlayer?.username}</strong>
                </div>
            )}
            <PlayerArea
                match={match}
                players={match?.players || []}
                visible={playersVisible}
                onToggle={() => setPlayersVisible(!playersVisible)}
                currentUserUsername={username}
                turnAction={endTurnButton}
            />

            <div style={{ display: "flex", justifyContent: "center", gap: "12px", margin: "10px 0" }}>
                {endTurnButton}
                <button
                    type="button"
                    onClick={onStick}
                    className="stick-button"
                    title="To stick: you should be on a stage of level 3 holds to stick."
                    disabled={actionPending}
                >
                    🏁To stick
                </button>
            </div>

            <div style={{ display: "flex", justifyContent: "center", margin: "30px 0" }}>
                {gameboard?.sections && (
                    <GameboardView
                        sections={gameboard.sections}
                        onHoldClick={isYourTurn && isClimbingTurn && !actionPending ? movePlayer : undefined}
                        currentPlayer={currentPlayer}
                        match={match}
                    />
                )}
            </div>

            <div className="rope-supply-layout">
                <RopeBoard
                    ropesByColor={ropesByColor}
                    inventory={currentPlayer?.ropesInventory}
                    onTakeRope={onTakeRope}
                    onAddCarabiner={onAddCarabiner}
                    onDeleteShortestRope={onDeleteShortestRope}
                    onTakeNextRope={onTakeNextRope}
                    isPreparingTurn={isYourPreparingTurn}
                    actionPending={actionPending}
                />
            </div>
            {getErrorModal(setErrorVisible, errorVisible, errorMessage)}
        </div>
    );
}
