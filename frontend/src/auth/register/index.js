import { useRef, useState } from "react";
import FormGenerator from "../../components/formGenerator/formGenerator";
import tokenService from "../../services/token.service";
import "../../static/css/auth/authButton.css";
import "../../static/css/auth/authPage.css";
import { registerFormUserInputs } from "./form/registerFormUserInputs";

export default function Register() {
  let [type, setType] = useState(null);
  let [authority, setAuthority] = useState(null);
  let [clinics, setClinics] = useState([]);

  const registerFormRef = useRef();

  function handleButtonClick(event) {
    const target = event.target;
    let value = target.value;
    if (value === "Back") value = null;
    else setAuthority(value);
    console.log("strAuth:", value);
    setType(value);
  }

  async function handleSubmit({ values }) {
    console.log("Data sent to backend:", values); // <-- Verifica que no tenga "statistics"
  
    if (!values || Object.keys(values).length === 0) {
      alert("Form data is empty.");
      return;
    }
  
    if (!authority) {
      alert("Please select a user type before registering.");
      return;
    }
  
    const request = { ...values, authority };
  
    try {
      console.log("REQUEST:", request);
      const response = await fetch("/api/v1/auth/signup", {
        headers: { "Content-Type": "application/json" },
        method: "POST",
        body: JSON.stringify(request),
      });
  
      const responseData = await response.json(); // Obtener el mensaje de error del backend
  
      if (!response.ok) {
        console.error("Server response:", responseData);
        console.error("ERROR:", responseData.message);
        alert(responseData.message || "Registration failed.");
        return;
      }
  
      // Lógica de login después del registro
      const loginRequest = {
        username: request.username,
        password: request.password,
      };
  
      const loginResponse = await fetch("/api/v1/auth/signin", {
        headers: { "Content-Type": "application/json" },
        method: "POST",
        body: JSON.stringify(loginRequest),
      });
  
      if (!loginResponse.ok) {
        alert("Login after registration failed.");
        return;
      }
  
      const data = await loginResponse.json();
      tokenService.setUser(data);
      tokenService.updateLocalAccessToken(data.token);
      window.location.href = "/matches";
  
    } catch (error) {
      console.error("Error during request:", error);
      alert("An error occurred: " + error.message);
    }
  }

  if (type) {
    return (
      <div className="auth-page-container">
        <h1>Register</h1>
        <div className="auth-form-container">
          <FormGenerator
            ref={registerFormRef}
            inputs={registerFormUserInputs}
            onSubmit={handleSubmit}
            numberOfColumns={1}
            listenEnterKey
            buttonText="Save"
            buttonClassName="auth-button"
          />
        </div>
      </div>
    );
  } else {
    return (
      <div className="auth-page-container">
        <div className="auth-form-container">
          <h1>Register</h1>
          <h2 className="text-center text-md">
            What type of user will you be?
          </h2>
          <div className="options-row">
            <button
              className="auth-button"
              value="Player"
              onClick={handleButtonClick}
            >
              Player
            </button>
            <button
              className="auth-button"
              value="Admin"
              onClick={handleButtonClick}
            >
              Admin
            </button>
          </div>
        </div>
      </div>
    );
  }
}