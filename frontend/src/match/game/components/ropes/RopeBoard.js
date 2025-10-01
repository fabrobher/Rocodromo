import './ropeboard.css';

const COLORS = ['red', 'blue', 'green', 'purple', 'orange'];

export default function RopeBoard({ ropesByColor, onTakeRope, onAddCarabiner, onDeleteShortestRope}) {
  return (
    <div className="board">
      {COLORS.map((color) => (
        <div className="color-group" key={color}>
          <h2 className={`color-title ${color}`}>{color.toUpperCase()}</h2>
          <div className="rope-stack">
            {ropesByColor[color]?.map((rope, index) => (
              <div className="rope" key={index}>
                {rope.name}  |   {rope.length -0.5} m |  Carabiners: {rope.numberCarabiners} 
              </div>
            ))}
          </div>
          <div className="buttons">
            <button onClick={() => onTakeRope(color)}>Take rope</button>
            <button onClick={() => onAddCarabiner(color)}>+ Carabiner Shortest Rope</button>
            <button onClick={() => onDeleteShortestRope(color)}> 🗑 Delete Shortest Rope</button>
          </div>
        </div>
      ))}
    </div>
  );
}
