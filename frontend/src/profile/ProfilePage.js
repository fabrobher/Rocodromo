import { useEffect, useState } from "react";
import { Link } from "react-router-dom";
import tokenService from "../services/token.service";
import "../static/css/profile/profile.css";

export default function ProfilePage() {
  const [loading, setLoading] = useState(true);
  const [message, setMessage] = useState(null);
  const [userId, setUserId] = useState(null);
  const [currentUser, setCurrentUser] = useState(null);

  useEffect(() => {
    (async () => {
      setLoading(true);
      setMessage(null);
      try {
        const jwt = tokenService.getLocalAccessToken();

        const resId = await fetch("/api/v1/profile", {
          method: "GET",
          headers: jwt ? { Authorization: `Bearer ${jwt}`, "Content-Type": "application/json" } : { "Content-Type": "application/json" },
          credentials: "include",
        });
        const textId = await resId.text().catch(() => "");
        if (!resId.ok) {
          let parsed = null;
          try { parsed = JSON.parse(textId); } catch {}
          const serverMsg = parsed?.message ?? textId ?? `status ${resId.status}`;
          setMessage(String(serverMsg));
          setLoading(false);
          return;
        }

        let idRaw = null;
        try {
          const json = textId ? JSON.parse(textId) : null;
          idRaw = json?.message ?? json?.id ?? textId;
        } catch {
          idRaw = textId;
        }
        if (!idRaw || !/^\d+$/.test(String(idRaw).trim())) {
          const human = String(idRaw ?? "").trim();
          setMessage(human || "Respuesta inesperada del servidor al pedir id de perfil");
          setLoading(false);
          return;
        }
        const id = String(idRaw).trim();
        setUserId(id);

        const resUser = await fetch(`/api/v1/profile/${id}`, {
          method: "GET",
          headers: jwt ? { Authorization: `Bearer ${jwt}`, "Content-Type": "application/json" } : { "Content-Type": "application/json" },
          credentials: "include",
        });
        const textUser = await resUser.text().catch(() => "");
        if (!resUser.ok) {
          let parsed = null;
          try { parsed = JSON.parse(textUser); } catch {}
          const serverMsg = parsed?.message ?? textUser ?? `status ${resUser.status}`;
          setMessage(String(serverMsg));
          setLoading(false);
          return;
        }

        let userObj = null;
        try { userObj = textUser ? JSON.parse(textUser) : null; } catch (e) { userObj = null; }
        if (!userObj || !userObj.username) {
          setMessage("Servidor devolvió usuario inválido");
          setLoading(false);
          return;
        }
        setCurrentUser(userObj);
        setMessage(null);
      } catch (err) {
        console.error("ProfilePage error:", err);
        setMessage(String(err.message || err));
      } finally {
        setLoading(false);
      }
    })();
  }, []);

  const initials = (name = "") =>
    name
      .split(" ")
      .map((s) => s.charAt(0) + s.charAt(1))
      .filter(Boolean)
      .slice(0, 2)
      .join("")
      .toUpperCase();

  if (loading)
    return (
      <div className="profile-page">
        <div className="profile-container">
          <div className="profile-card loading">
            <div className="loader" />
            <p>Loading profile...</p>
          </div>
        </div>
      </div>
    );

  if (message)
    return (
      <div className="profile-page">
        <div className="profile-container">
          <div className="profile-card error">
            <p>{message}</p>
            <Link to="/" className="outline-button">Go home</Link>
          </div>
        </div>
      </div>
    );

  return (
    <div className="profile-page">
      <div className="profile-container">
        <div className="profile-card">
          <div className="profile-left">
            <div className="avatar">{initials(currentUser.username)}</div>
            <h2 className="username">{currentUser.username}</h2>
            <div className="role-badge">{currentUser.authority?.authority || "ROLE_USER"}</div>
          </div>

          <div className="profile-right">
            <div className="info-row">
              <div className="label">Email</div>
              <div className="value">{currentUser.email || "—"}</div>
            </div>
            <div className="info-row">
              <div className="label">Phone</div>
              <div className="value">{currentUser.number || "—"}</div>
            </div>

            <div className="actions">
              <Link to={`/profile/${currentUser.id}`} className="primary-button">Edit profile</Link>
              <Link to="/" className="outline-button">Back</Link>
            </div>
          </div>
        </div>
      </div>
    </div>
  );
}