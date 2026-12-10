import './ropeboard.css';

const COLORS = ['red', 'blue', 'green', 'purple', 'orange'];
const MAX_ROPES_PER_PLAYER = 3;

export default function RopeBoard({
  ropesByColor,
  inventory,
  onTakeRope,
  onAddCarabiner,
  onDeleteShortestRope,
  onTakeNextRope,
  isPreparingTurn,
  actionPending,
}) {
  const carriedRopes = inventory ?? [];
  const inventoryFull = carriedRopes.length >= MAX_ROPES_PER_PLAYER;
  const disabled = actionPending || !isPreparingTurn;

  return (
    <div className="board">
      {COLORS.map((color) => {
        const ropes = ropesByColor[color] || [];
        const shortest = ropes[0]; // la cuerda más corta
        const hasRopeOfColor = carriedRopes.some((rope) => rope.ropeColor?.toLowerCase() === color);
        const highlightDelete = isPreparingTurn && inventoryFull && hasRopeOfColor;
        return (
          <div className={`color-group color-group--${color}`} key={color}>
            <h2 className="color-title">{color.toUpperCase()}</h2>
            <div className="rope-stack">
              {ropes.map((rope, index) => (
                <div className="rope" key={index}>
                  {rope.name} | {rope.length} m | Carabiners: {rope.numberCarabiners}
                </div>
              ))}
            </div>
            <div className="buttons">
              <button onClick={() => onTakeRope(color)} disabled={disabled || inventoryFull}>Take rope</button>
              <button onClick={() => onAddCarabiner(color)} disabled={disabled}>+ Carabiner Shortest Rope</button>

             {shortest && shortest.numberCarabiners > 0 && ropes.length > 1 && (
              (() => {
                // Calculamos el índice de la cuerda accesible
                const targetIndex = Math.min(shortest.numberCarabiners, ropes.length - 1);
                const targetRope = ropes[targetIndex];

                return (
                  <button onClick={() => onTakeNextRope(color)} disabled={disabled || inventoryFull}>
                    ⬆ Take {targetRope?.name} (skip {shortest.numberCarabiners})
                  </button>
                );
              })()
            )}
              <button
                type="button"
                className={highlightDelete ? 'delete-highlight' : undefined}
                aria-label={`Delete Shortest Rope (${color})`}
                onClick={() => onDeleteShortestRope(color)}
                disabled={disabled || !hasRopeOfColor}
              >
                🗑 Delete Shortest Rope
              </button>
              
            </div>
          </div>
        );
      })}
    </div>
  );
}
