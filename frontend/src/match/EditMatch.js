import React, { useState, useEffect } from "react";
import { Link, useNavigate } from "react-router-dom";
import { Form, Input, Label, Alert, Spinner } from "reactstrap";
import tokenService from "../services/token.service";
import getIdFromUrl from "../util/getIdFromUrl";
import "../static/css/matches/editMatch.css";

const jwt = tokenService.getLocalAccessToken();

function isNumeric(value) {
  return /^-?\d+$/.test(String(value));
}

export default function MatchEdit() {
  // try both URL patterns and avoid taking "edit" as id/code
  const seg2 = getIdFromUrl(2);
  const seg3 = getIdFromUrl(3);
  let routeId = null;
  if (seg3 && seg3 !== "edit") routeId = seg3;
  else if (seg2 && seg2 !== "edit") routeId = seg2;
  else routeId = seg3 || seg2 || null;

  const isNew = routeId === "new" || routeId === "create" || routeId == null;
  const navigate = useNavigate();

  const emptyMatch = {
    id: null,
    name: "",
    code: routeId && !isNumeric(routeId) ? routeId : "",
    start: null,
    finish: null,
    isPublic: false,
    winner_id: null,
    round: 0,
    playerCreator: null,
  };

  // choose GET endpoint: prefer numeric id endpoint if routeId is numeric
  const initialGetEndpoint = (() => {
    if (isNew) return null;
    if (isNumeric(routeId)) return `/api/v1/matches/${routeId}`;
    return `/api/v1/matches/code/${encodeURIComponent(routeId)}`;
  })();

  const [formMatch, setFormMatch] = useState(emptyMatch);
  const [loading, setLoading] = useState(Boolean(initialGetEndpoint));
  const [saving, setSaving] = useState(false);
  const [error, setError] = useState(null);

  // fetch once on mount / when endpoint changes
  useEffect(() => {
    const endpoint = initialGetEndpoint;
    if (!endpoint) {
      setLoading(false);
      return;
    }

    const controller = new AbortController();
    const signal = controller.signal;

    (async function fetchMatch() {
      try {
        const res = await fetch(endpoint, {
          method: "GET",
          headers: {
            Authorization: `Bearer ${jwt}`,
            Accept: "application/json",
          },
          signal,
        });

        if (!res.ok) {
          setError(`Failed to load match (${res.status})`);
          setLoading(false);
          return;
        }

        const data = await res.json();
        // initialize local editable form once
        setFormMatch((prev) => ({ ...prev, ...data }));
      } catch (err) {
        if (err.name !== "AbortError") setError("Error loading match: " + err.message);
      } finally {
        setLoading(false);
      }
    })();

    return () => controller.abort();
    // eslint-disable-next-line react-hooks/exhaustive-deps
  }, [initialGetEndpoint]);

  const handleChange = (e) => {
    const { name, value, type, checked } = e.target;
    if (error) setError(null);
    setFormMatch((prev) => ({
      ...prev,
      [name]: type === "checkbox" ? checked : value,
    }));
  };

  const handleSubmit = async (e) => {
    e.preventDefault();
    setError(null);

    if (!formMatch.name || formMatch.name.trim() === "") {
      setError("Match name is required.");
      return;
    }
    if (!formMatch.isPublic && (!formMatch.code || formMatch.code.trim() === "")) {
      setError("Private matches must have a code.");
      return;
    }

    setSaving(true);

    try {
      const numericId = formMatch.id && isNumeric(formMatch.id) ? formMatch.id : isNumeric(routeId) ? routeId : null;
      const url = isNew
        ? `/api/v1/matches/create`
        : numericId
        ? `/api/v1/matches/code/${numericId}/edit` // controller expects this pattern with numeric id
        : `/api/v1/matches/create`; // fallback, shouldn't happen

      const method = isNew ? "POST" : "PUT";

      const res = await fetch(url, {
        method,
        headers: {
          Authorization: `Bearer ${jwt}`,
          Accept: "application/json",
          "Content-Type": "application/json",
        },
        body: JSON.stringify(formMatch),
      });

      const text = await res.text().catch(() => "");
      let json = null;
      try {
        json = text ? JSON.parse(text) : null;
      } catch {
        json = null;
      }

      if (!res.ok) {
        let msg =
          (json && (json.message || (json.errors ? JSON.stringify(json.errors) : JSON.stringify(json)))) ||
          text ||
          `Error ${res.status}`;

        if (/invalid.*code/i.test(msg)) msg = "Invalid match code.";
        if (/constraint|unique|duplicate|clave|index/i.test(msg))
          msg = "A match with this name or code already exists.";
        if (/permission|unauthorized/i.test(msg)) msg = "You don't have permission to edit this match.";

        setError(msg);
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

  const handleDelete = async () => {
    if (isNew) return;
    if (!window.confirm("Are you sure you want to delete this match? This action cannot be undone.")) return;

    setSaving(true);
    setError(null);

    try {
      const numericId = formMatch.id && isNumeric(formMatch.id) ? formMatch.id : isNumeric(routeId) ? routeId : null;
      const url = numericId ? `/api/v1/matches/${numericId}` : `/api/v1/matches/code/${encodeURIComponent(routeId)}`;

      const res = await fetch(url, {
        method: "DELETE",
        headers: {
          Authorization: `Bearer ${jwt}`,
          Accept: "application/json",
        },
      });

      if (res.status === 204 || res.ok) {
        navigate("/matches");
        return;
      }

      const text = await res.text().catch(() => "");
      let msg = text || `Delete failed (${res.status})`;
      if (res.status === 404) msg = "Match not found.";
      if (res.status === 405) msg = "Delete not allowed on this endpoint.";
      setError(msg);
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
        <p>Loading match...</p>
      </div>
    );

  return (
    <div className="edit-page-container">
      <div className="edit-card">
        <header className="edit-card-header">
          <div>
            <h1 className="edit-title">{isNew ? "Create Match" : `Edit Match`}</h1>
            <p className="edit-subtitle">Fill the form to {isNew ? "create a new" : "update the"} match.</p>
          </div>
        </header>

        <div className="edit-card-body">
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
                  disabled={Boolean(formMatch.id)} // disable if match has numeric id (can't change)
                />
                <small className="form-hint">{isNew ? "Choose a code players will use to join." : formMatch.id ? "Code cannot be changed when editing." : "Choose code"}</small>
              </div>
            )}

            <div className="edit-actions">
              <button className="btn-save" type="submit" disabled={saving}>
                {saving ? "Saving..." : "Save"}
              </button>

              {!isNew && (
                <button
                  type="button"
                  onClick={handleDelete}
                  disabled={saving}
                  style={{
                    background: "#e74c3c",
                    color: "#fff",
                    border: "none",
                    padding: "10px 14px",
                    borderRadius: 8,
                    fontWeight: 700,
                    cursor: "pointer",
                  }}
                >
                  {saving ? "Deleting..." : "Delete"}
                </button>
              )}

              <Link to={`/matches`} className="btn-cancel">Cancel</Link>
            </div>
          </Form>
        </div>
      </div>
    </div>
  );
}