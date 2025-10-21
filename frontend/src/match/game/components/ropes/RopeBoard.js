import './ropeboard.css';

const COLORS = ['red', 'blue', 'green', 'purple', 'orange'];

export default function RopeBoard({ ropesByColor, onTakeRope, onAddCarabiner, onDeleteShortestRope, onTakeNextRope }) {
  return (
    <div className="board">
      {COLORS.map((color) => {
        const ropes = ropesByColor[color] || [];
        const shortest = ropes[0]; // la cuerda más corta
        return (
          <div className="color-group" key={color}>
            <h2 className={`color-title ${color}`}>{color.toUpperCase()}</h2>
            <div className="rope-stack">
              {ropes.map((rope, index) => (
                <div className="rope" key={index}>
                  {rope.name} | {rope.length - 0.5} m | Carabiners: {rope.numberCarabiners}
                </div>
              ))}
            </div>
            <div className="buttons">
              <button onClick={() => onTakeRope(color)}>Take rope</button>
              <button onClick={() => onAddCarabiner(color)}>+ Carabiner Shortest Rope</button>

             {shortest && shortest.numberCarabiners > 0 && ropes.length > 1 && (
              (() => {
                // Calculamos el índice de la cuerda accesible
                const targetIndex = Math.min(shortest.numberCarabiners, ropes.length - 1);
                const targetRope = ropes[targetIndex];

                return (
                  <button onClick={() => onTakeNextRope(color)}>
                    ⬆ Take {targetRope?.name} (skip {shortest.numberCarabiners})
                  </button>
                );
              })()
            )}
              <button onClick={() => onDeleteShortestRope(color)}>🗑 Delete Shortest Rope</button>
              
            </div>
          </div>
        );
      })}
    </div>
  );
}
