export default function TurnActionChoice({ onChoose, disabled }) {
    return (
        <div className="d-flex flex-wrap justify-content-center gap-2" role="group" aria-label="Choose your action for this turn">
            <button type="button" className="btn btn-warning btn-sm" onClick={() => onChoose("PREPARING")} disabled={disabled}>
                🧰 Preparing
            </button>
            <button type="button" className="btn btn-primary btn-sm" onClick={() => onChoose("CLIMBING")} disabled={disabled}>
                🧗‍♂️ Climbing
            </button>
        </div>
    );
}
