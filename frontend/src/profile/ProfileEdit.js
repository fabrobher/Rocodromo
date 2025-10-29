import React, { useEffect, useState } from "react";
import { useParams, useNavigate } from "react-router-dom";
import tokenService from "../services/token.service";
import "../static/css/profile/profile.css";

export default function ProfileEdit() {
  const { id } = useParams();
  const navigate = useNavigate();
  const [loading, setLoading] = useState(true);
  const [originalUser, setOriginalUser] = useState(null);
  const [form, setForm] = useState({ username: "", email: "", number: "" });
  const [error, setError] = useState(null);
  const jwt = tokenService.getLocalAccessToken();

  useEffect(() => {
    if (!id) return;
    const load = async () => {
      try {
        setLoading(true);
        setError(null);
        const res = await fetch(`/api/v1/profile/${id}`, {
          headers: jwt ? { Authorization: `Bearer ${jwt}` } : {},
          credentials: "include",
        });
        if (!res.ok) throw new Error(await res.text().catch(() => res.status));
        const user = await res.json();
        setOriginalUser(user);
        setForm({
          username: user.username || "",
          email: user.email || "",
          number: user.number || "",
        });
      } catch (e) {
        setError("No se pudo cargar el perfil. Inténtalo de nuevo más tarde.");
      } finally {
        setLoading(false);
      }
    };
    load();
  }, [id, jwt]);

  const onChange = (e) => setForm((s) => ({ ...s, [e.target.name]: e.target.value }));

  const validateEmail = (email) => /^[^\s@]+@[^\s@]+\.[^\s@]+$/.test(email);

  const validatePhone = (number) => /^[0-9]{9}$/.test(number);

  const onSave = async (e) => {
    e.preventDefault();
    setError(null);

    // Validaciones previas
    const missing = ["username", "email"].filter((k) => !form[k] || !String(form[k]).trim());
    if (missing.length) {
      setError("Faltan campos: " + missing.join(", "));
      return;
    }
    if (!validateEmail(form.email)) {
      setError("El email introducido no es válido. Ejemplo: usuario@correo.com");
      return;
    }
    if (form.number && !validatePhone(form.number)) {
      setError("El número de teléfono debe contener exactamente 9 dígitos numéricos.");
      return;
    }

    try {
      const payload = {
        ...originalUser,
        ...form,
        authority: originalUser?.authority ?? null,
      };

      const res = await fetch(`/api/v1/profile/${id}`, {
        method: "PUT",
        headers: {
          "Content-Type": "application/json",
          ...(jwt ? { Authorization: `Bearer ${jwt}` } : {}),
        },
        credentials: "include",
        body: JSON.stringify(payload),
      });

      const text = await res.text().catch(() => "");
      if (!res.ok) {
        let msg = text || `Error ${res.status}`;
        try {
          const j = JSON.parse(text);
          if (j?.message) msg = j.message;
          else if (j?.errors) msg = Object.values(j.errors).join("; ");
        } catch {}
        // Limpieza de mensajes comunes
        if (/deserialize/i.test(msg)) msg = "Error en los datos enviados. Verifica el formato de los campos.";
        if (/Integer|Overflow/i.test(msg)) msg = "El número de teléfono es demasiado largo o no válido.";
        if (/email/i.test(msg)) msg = "El email no cumple el formato correcto.";
        throw new Error(msg);
      }

      // Si cambia el username → forzar logout
      if (form.username && originalUser && form.username !== originalUser.username) {
        alert("Has cambiado el nombre de usuario. Es necesario volver a iniciar sesión.");
        navigate("/logout");
        return;
      }

      navigate("/profile");
    } catch (err) {
      setError(err.message || "Error al guardar los cambios. Inténtalo más tarde.");
    }
  };

  if (loading)
    return (
      <div className="profile-page">
        <div className="profile-container">
          <div className="profile-card loading">
            <div className="loader" />
            <p>Cargando perfil...</p>
          </div>
        </div>
      </div>
    );

  return (
    <div className="profile-page">
      <div className="profile-container" style={{ maxWidth: 920 }}>
        <div className="profile-card">
          <div className="profile-left">
            <div className="avatar">{(form.username || "U").slice(0, 2).toUpperCase()}</div>
            <h2 className="username">{form.username || "Usuario"}</h2>
            <div className="role-badge">Editar perfil</div>
          </div>

          <div className="profile-right">
            {error && (
              <div
                style={{
                  background: "#ffecec",
                  border: "1px solid #f5c2c2",
                  color: "#a94442",
                  padding: "10px",
                  borderRadius: "8px",
                  marginBottom: "12px",
                }}
              >
                {error}
              </div>
            )}

            <form onSubmit={onSave}>
              <div className="info-row">
                <div className="label">Username</div>
                <div className="value">
                  <input
                    name="username"
                    value={form.username}
                    onChange={onChange}
                    required
                    style={{ width: "100%", padding: 8, borderRadius: 8, border: "1px solid #e6eef9" }}
                  />
                </div>
              </div>

              <div className="info-row">
                <div className="label">Email</div>
                <div className="value">
                  <input
                    name="email"
                    type="email"
                    value={form.email}
                    onChange={onChange}
                    required
                    pattern="[^\s@]+@[^\s@]+\.[^\s@]+"
                    title="Debe ser un email válido. Ejemplo: usuario@correo.com"
                    style={{ width: "100%", padding: 8, borderRadius: 8, border: "1px solid #e6eef9" }}
                  />
                </div>
              </div>

              <div className="info-row">
                <div className="label">Teléfono</div>
                <div className="value">
                  <input
                    name="number"
                    value={form.number}
                    onChange={onChange}
                    pattern="[0-9]{9}"
                    title="Debe contener exactamente 9 dígitos numéricos"
                    style={{ width: "100%", padding: 8, borderRadius: 8, border: "1px solid #e6eef9" }}
                  />
                </div>
              </div>

              <div className="actions" style={{ marginTop: 18 }}>
                <button type="submit" className="primary-button">
                  Guardar
                </button>
                <button type="button" className="outline-button" onClick={() => navigate(-1)}>
                  Cancelar
                </button>
              </div>
            </form>
          </div>
        </div>
      </div>
    </div>
  );
}
