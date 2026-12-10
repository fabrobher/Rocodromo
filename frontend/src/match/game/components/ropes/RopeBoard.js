import "./ropeboard.css";

const COLORS = ["red", "blue", "green", "purple", "orange"];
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
  const help = isPreparingTurn && inventoryFull
    ? "Return a rope to make room in your inventory."
    : isPreparingTurn ? null : "You can manage ropes during Preparing on your turn.";

  return (
    <section className="rope-supply" aria-labelledby="rope-supply-title">
      <header className="rope-supply-header">
        <div>
          <h2 id="rope-supply-title">Rope supply</h2>
          {help && <p>{help}</p>}
        </div>
        <span className="rope-supply-inventory">Inventory {carriedRopes.length} / {MAX_ROPES_PER_PLAYER}</span>
      </header>

      <div className="rope-supply-grid">
        {COLORS.map((color) => {
          const ropes = [...(ropesByColor[color] ?? [])].sort((a, b) => a.length - b.length);
          const shortest = ropes[0];
          const skippedRopes = Math.min(shortest?.numberCarabiners ?? 0, ropes.length - 1);
          const longerRope = skippedRopes > 0 ? ropes[skippedRopes] : null;
          const hasRopeOfColor = carriedRopes.some((rope) => rope.ropeColor?.toLowerCase() === color);
          const highlightReturn = isPreparingTurn && inventoryFull && hasRopeOfColor;

          return (
            <article className={`rope-supply-card rope-supply-card--${color}`} key={color}>
              <h3><span aria-hidden="true" />{color}</h3>
              {shortest ? (
                <table className="rope-supply-table" aria-label={`${color} ropes in the supply`}>
                  <thead>
                    <tr><th scope="col">Rope</th><th scope="col">Length</th><th scope="col">Carabiners</th></tr>
                  </thead>
                  <tbody>
                    {ropes.map((rope) => {
                      const name = rope.name?.toLowerCase().startsWith(`${color} `)
                        ? rope.name.slice(color.length + 1) : rope.name;
                      return (
                        <tr key={rope.id ?? rope.name}>
                          <td><span className="rope-supply-name">{name}</span></td>
                          <td>{rope.length} m</td><td>{rope.numberCarabiners ?? 0}</td>
                        </tr>
                      );
                    })}
                  </tbody>
                </table>
              ) : <p className="rope-supply-empty">No ropes in the supply</p>}

              <div className="rope-supply-actions">
                <button type="button" className="rope-supply-button rope-supply-button--take"
                  aria-label={`Take shortest ${color} rope`}
                  onClick={() => onTakeRope(color)} disabled={disabled || inventoryFull || !shortest}>
                  Take shortest
                </button>
                {longerRope && (
                  <button type="button" className="rope-supply-button"
                    aria-label={`Take ${longerRope.length} m, skip ${skippedRopes} (${color})`}
                    onClick={() => onTakeNextRope(color)} disabled={disabled || inventoryFull}>
                    Take {longerRope.length} m <span>· Skip {skippedRopes}</span>
                  </button>
                )}
                <div className="rope-supply-tools">
                  <button type="button" className="rope-supply-button"
                    aria-label={`Add carabiner to the shortest ${color} rope`}
                    onClick={() => onAddCarabiner(color)} disabled={disabled || ropes.length < 2}>
                    Add carabiner
                  </button>
                  <button type="button" className={`rope-supply-button${highlightReturn ? " rope-supply-button--return" : ""}`}
                    aria-label={`Return rope (${color}, shortest in your inventory)`}
                    onClick={() => onDeleteShortestRope(color)} disabled={disabled || !hasRopeOfColor}>
                    Return rope
                  </button>
                </div>
              </div>
            </article>
          );
        })}
      </div>
    </section>
  );
}
