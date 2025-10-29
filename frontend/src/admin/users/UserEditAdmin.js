import { useState } from "react";
import { Link } from "react-router-dom";
import { Form, Input, Label } from "reactstrap";
import tokenService from "../../services/token.service";
import "../../static/css/admin/adminPage.css";
import getErrorModal from "../../util/getErrorModal";
import getIdFromUrl from "../../util/getIdFromUrl";
import useFetchData from "../../util/useFetchData";
import useFetchState from "../../util/useFetchState";

const jwt = tokenService.getLocalAccessToken();

export default function UserEditAdmin() {
  const emptyItem = {
    id: null,
    username: "",
    password: "",
    email: "",
    phone: "",
    authority: null,
  };
  const id = getIdFromUrl(2);
  const [message, setMessage] = useState(null);
  const [visible, setVisible] = useState(false);
  const [user, setUser] = useFetchState(
    emptyItem,
    `/api/v1/users/${id}`,
    jwt,
    setMessage,
    setVisible,
    id
  );
  const auths = useFetchData(`/api/v1/users/authorities`, jwt);

  // ✅ limpiar error al cambiar campos
  function handleChange(event) {
    const target = event.target;
    const value = target.value;
    const name = target.name;
    if (visible) setVisible(false);
    if (name === "authority") {
      const auth = auths.find((a) => a.id === Number(value));
      setUser({ ...user, authority: auth });
    } else setUser({ ...user, [name]: value });
  }

  async function handleSubmit(event) {
    event.preventDefault();

    try {
      const response = await fetch("/api/v1/users" + (user.id ? "/" + user.id : ""), {
        method: user.id ? "PUT" : "POST",
        headers: {
          Authorization: `Bearer ${jwt}`,
          Accept: "application/json",
          "Content-Type": "application/json",
        },
        body: JSON.stringify(user),
      });

      const text = await response.text(); // ⚠️ puede no ser JSON
      let data;
      try {
        data = JSON.parse(text);
      } catch {
        data = text; // si no es JSON, lo tratamos como texto
      }

      if (!response.ok) {
        let msg =
          typeof data === "string"
            ? data
            : data?.message || JSON.stringify(data);

        // 🔍 filtramos errores comunes
        if (/constraint|unique|duplicate|clave|index/i.test(msg)) {
        if (/USERNAME/i.test(msg))
          msg = "Username is already in use. Please choose another.";
        else if (/EMAIL/i.test(msg))
          msg = "Email is already in use. Please choose another.";
        else if (/PHONE|NUMBER/i.test(msg))
          msg = "Phone number is already in use. Please choose another.";
        else
          msg = "A unique field (username, email or phone) is already in use.";
      }


        setMessage(msg);
        setVisible(true);
        return;
      }

      // ✅ éxito → limpiar mensaje y redirigir
      setMessage(null);
      window.location.href = "/users";
    } catch (err) {
      setMessage("Unexpected error: " + err.message);
      setVisible(true);
    }
  }

  const modal = getErrorModal(setVisible, visible, message);
  const authOptions = auths.map((auth) => (
    <option key={auth.id} value={auth.id}>
      {auth.authority}
    </option>
  ));

  return (
    <div className="auth-page-container">
      <h2>{user.id ? "Edit User" : "Add User"}</h2>
      {modal}
      <div className="auth-form-container">
        <Form onSubmit={handleSubmit}>
          <div className="custom-form-input">
            <Label for="username" className="custom-form-input-label-required">
              Username
            </Label>
            <Input
              type="text"
              required
              name="username"
              id="username"
              value={user.username || ""}
              onChange={handleChange}
              className="custom-input"
            />
          </div>

          <div className="custom-form-input">
            <Label for="email" className="custom-form-input-label">
              Email
            </Label>
            <Input
              type="text"
              name="email"
              id="email"
              value={user.email || ""}
              onChange={handleChange}
              className="custom-input"
            />
          </div>

          <div className="custom-form-input">
            <Label for="number" className="custom-form-input-label">
              Number
            </Label>
            <Input
              type="text"
              name="number"
              id="number"
              value={user.number || ""}
              onChange={handleChange}
              pattern="[0-9]{9}"
              title="Must contain exactly 9 numeric digits"
              className="custom-input"
            />
          </div>

          <div className="custom-form-input">
            <Label for="password" className="custom-form-input-label-required">
              Password
            </Label>
            <Input
              type="password"
              required
              name="password"
              id="password"
              value={user.password || ""}
              onChange={handleChange}
              className="custom-input"
            />
          </div>

          <Label for="authority" className="custom-form-input-label-required">
            Authority
          </Label>
          <div className="custom-form-input">
            <Input
              type="select"
              required
              name="authority"
              id="authority"
              value={user.authority?.id || ""}
              onChange={handleChange}
              className="custom-input"
            >
              <option value="">None</option>
              {authOptions}
            </Input>
          </div>

          <div className="custom-button-row">
            <button className="auth-button" type="submit">
              Save
            </button>
            <Link
              to={`/users`}
              className="auth-button"
              style={{ textDecoration: "none" }}
            >
              Cancel
            </Link>
          </div>
        </Form>
      </div>
    </div>
  );
}
