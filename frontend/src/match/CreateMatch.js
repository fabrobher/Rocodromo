import jwt_decode from "jwt-decode";
import { useEffect, useState } from "react";
import { Link, useNavigate } from "react-router-dom";
import { Form, Input, Label, Alert, Spinner } from "reactstrap";
import tokenService from "../services/token.service";
import "../static/css/matches/editMatch.css";
import getErrorModal from "../util/getErrorModal";

const jwt = tokenService.getLocalAccessToken();

export default function CreateMatch() {
  const navigate = useNavigate();
  const [formMatch, setFormMatch] = useState({
    name: "",
    code: "",
    isPublic: false,
  });
  const [saving, setSaving] = useState(false);
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState(null);
  const [message, setMessage] = useState(null);
  const [visible, setVisible] = useState(false);
  const modal = getErrorModal(setVisible, visible, message);

  useEffect(() => {
    if (jwt) {
      // nothing required now, kept for future role-based logic
      try {
        jwt_decode(jwt);
      } catch (e) {
        // ignore
      }
    }
  }, []);

  const handleChange = (e) => {
    const { name, value, type, checked } = e.target;
    setError(null);
    setFormMatch((prev) => ({ ...prev, [name]: type === "checkbox" ? checked : value }));
  };

  const handleSubmit = async (e) => {
    e.preventDefault();
    setError(null);

    if (!formMatch.name || formMatch.name.trim() === "") {
      setError("Match name is required.");
      return;
    }
    if (!formMatch.isPublic && (!formMatch.code || formMatch.code.trim().length < 4)) {
      setError("Private matches must have a code of at least 4 characters.");
      return;
    }
    // auto-generate code for public matches if empty
    const payload = { ...formMatch };
    if (payload.isPublic && (!payload.code || payload.code.trim() === "")) {
      payload.code = Math.random().toString(36).substring(2, 8);
    }

    setSaving(true);
    try {
      const res = await fetch("/api/v1/matches/create", {
        method: "POST",
        headers: {
          Authorization: `Bearer ${jwt}`,
          Accept: "application/json",
          "Content-Type": "application/json",
        },
        body: JSON.stringify(payload),
      });

      const text = await res.text().catch(() => "");
      let json = null;
      try {
        json = text ? JSON.parse(text) : null;
      } catch {
        json = null;
      }

      if (!res.ok) {
        const msg = (json && (json.message || JSON.stringify(json))) || text || `Error ${res.status}`;
        setMessage(msg);
        setVisible(true);
        setSaving(false);
        return;
      }

      navigate("/matches");
    } catch (err) {
      setError("Unexpected error: " + err.message);
    } finally {
      setSaving(false);
    }
  };

  if (loading)
    return (
      <div className="edit-loading">
        <Spinner color="primary" />
        <p>Loading...</p>
      </div>
    );

  return (
    <div className="edit-page-container">
      <div className="edit-card">
        <header className="edit-card-header">
          <div>
            <h1 className="edit-title">Create Match</h1>
            <p className="edit-subtitle">Fill the form to create a new match.</p>
          </div>
        </header>

        <div className="edit-card-body">
          {modal}
          {error && <Alert color="danger" className="edit-alert">{error}</Alert>}

          <Form onSubmit={handleSubmit}>
            <div className="form-row">
              <Label for="name" className="form-label">Name *</Label>
              <Input
                type="text"
                name="name"
                id="name"
                value={formMatch.name || ""}
                onChange={handleChange}
                className="form-input"
                placeholder="Match title"
                required
              />
            </div>

            <div className="form-row">
              <Label for="isPublic" className="form-label-inline">
                <Input
                  type="checkbox"
                  name="isPublic"
                  id="isPublic"
                  checked={formMatch.isPublic === true}
                  onChange={handleChange}
                  className="form-checkbox"
                />{" "}
                Public
              </Label>
            </div>

            {!formMatch.isPublic && (
              <div className="form-row">
                <Label for="code" className="form-label">Code *</Label>
                <Input
                  type="text"
                  name="code"
                  id="code"
                  value={formMatch.code || ""}
                  onChange={handleChange}
                  className="form-input"
                  placeholder="Secret join code"
                />
                <small className="form-hint">Choose a code players will use to join (min 4 chars).</small>
              </div>
            )}

            <div className="edit-actions">
              <button className="btn-save" type="submit" disabled={saving}>
                {saving ? "Creating..." : "Save"}
              </button>
              <Link to={`/matches`} className="btn-cancel">Cancel</Link>
            </div>
          </Form>
        </div>
      </div>
    </div>
  );
}
