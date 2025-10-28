import React, { useEffect, useState } from "react";
import { useParams, useNavigate } from "react-router-dom";
import tokenService from "../../../../services/token.service";
import "./victory.css";

export default function VictoryPage() {
  const { code } = useParams();
  const navigate = useNavigate();
  const [match, setMatch] = useState(null);
  const [error, setError] = useState(null);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    (async () => {
      setLoading(true);
      try {
        const token = tokenService?.getLocalAccessToken?.() || localStorage.getItem("token");
        if (!token) {
          setError("No authentication token. Please log in.");
          setLoading(false);
          return;
        }

        const res = await fetch(`/api/v1/matches/code/${code}`, {
          headers: { Authorization: `Bearer ${token}` },
        });

        if (res.status === 401) {
          setError("Unauthorized. Please log in.");
          setLoading(false);
          return;
        }

        if (!res.ok) {
          const txt = await res.text().catch(() => "");
          throw new Error(`${res.status} ${res.statusText} ${txt}`);
        }

        const data = await res.json();
        setMatch(data);
      } catch (err) {
        console.error("VictoryPage fetch error:", err);
        setError(err.message || "Failed to load match data.");
      } finally {
        setLoading(false);
      }
    })();
  }, [code, navigate]);

  if (loading) {
    return <div className="victory-loading">Loading match results...</div>;
  }

  if (error) {
    return (
      <div className="victory-error">
        ❌ {error}
        <div style={{ marginTop: 12 }}>
          <button onClick={() => navigate("/login")}>Go to Login</button>
        </div>
      </div>
    );
  }

  if (!match) {
    return <div className="victory-loading">No match data available.</div>;
  }

  const winners = match.winners ?? match.winnerNames ?? [];
  const players = match.players ?? [];

  const getPlayerName = (p) => p?.user?.username ?? p?.username ?? "unknown";

  return (
    <div className="victory-container">
      <h1 className="victory-title">END GAME</h1>
      <h3 className="victory-subtitle">Match Code: {code}</h3>

      {/* winner box */}
      <div className="winner-box">
        <div className="winner-label">{winners.length > 1 ? "Winners" : "Winner"}</div>
        <div className="winner-names">
          {winners.length > 0 ? winners.join(", ") : "No winners recorded"} 🥇
        </div>
      </div>

      <table className="victory-table" style={{ width: "100%", maxWidth: 900, borderCollapse: "collapse" }}>
        <thead>
          <tr>
            <th style={{ textAlign: "left", padding: "8px", borderBottom: "2px solid #ddd" }}>Player</th>
            <th style={{ padding: "8px", borderBottom: "2px solid #ddd" }}>Turns</th>
            <th style={{ padding: "8px", borderBottom: "2px solid #ddd" }}>Carabiners</th>
            <th style={{ padding: "8px", borderBottom: "2px solid #ddd" }}>Stuck</th>
          </tr>
        </thead>
        <tbody>
          {players.map((p, i) => {
            const name = getPlayerName(p);
            const isWinner = winners.includes(name);
            return (
              <tr key={p.id ?? i} style={{ background: isWinner ? "rgba(255,235,205,0.9)" : "transparent" }}>
                <td style={{ padding: "8px", borderBottom: "1px solid #f0f0f0", fontWeight: isWinner ? 700 : 400 }}>
                  {name} {isWinner ? "🥇" : ""}
                </td>
                <td style={{ padding: "8px", borderBottom: "1px solid #f0f0f0" }}>{p.numberTurns ?? p.number_turns ?? "—"}</td>
                <td style={{ padding: "8px", borderBottom: "1px solid #f0f0f0" }}>{p.numberCarabiners ?? p.number_carabiners ?? 0}</td>
                <td style={{ padding: "8px", borderBottom: "1px solid #f0f0f0" }}>{p.sticked ?? p.is_sticked ?? p.isSticked ? "Sí" : "No"}</td>
              </tr>
            );
          })}
        </tbody>
      </table>

      <div style={{ marginTop: 18 }}>
        <p>Match finished on: {match.endDate ? new Date(match.endDate).toLocaleString() : "desconocida"}</p>
        <button className="return-button" onClick={() => navigate("/")}>Return to Main Menu</button>
      </div>
    </div>
  );
}
