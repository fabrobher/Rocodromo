import jwt_decode from "jwt-decode";
import { useEffect, useState } from "react";
import { Link, useNavigate } from "react-router-dom";
import { Form, Input, Label } from "reactstrap";
import tokenService from "../services/token.service";
import '../static/css/auth/authButton.css';
import getErrorModal from "../util/getErrorModal";

const jwt = tokenService.getLocalAccessToken();

export default function CreateMatch() {
    const [matches, setMatches] = useState({
            name: "",
            code: "",
            isPublic: false
    });
    const [message, setMessage] = useState(null);
    const [visible, setVisible] = useState(false);
    const navigate = useNavigate();
    const [role, setRole] = useState("");
    const [username, setUsername] = useState("");
    const modal = getErrorModal(setVisible, visible, message);

    useEffect(() => {
    if (jwt) {
        setRole(jwt_decode(jwt).authorities[0]);
        setUsername(jwt_decode(jwt).sub);
    }
    }, [jwt]);

    
    function getRandomCode() {
        return Math.random()*550050+Math.random()*110010
    }

    function handleSubmit(event) {
        event.preventDefault();

        

        // Validación de contraseña para partidas privadas
    if (!matches.isPublic) {
        if (!matches.code || matches.code.trim().length < 4) {
            setMessage("La partida privada debe tener una contraseña de al menos 4 caracteres.");
            setVisible(true);
            return; // No continuar con el envío
        }
    } else {
        // Si es pública y no tiene código, lo generamos automáticamente
        matches.code = Math.random().toString(36).substring(2, 8);
    }


        fetch(
            "/api/v1/matches/create",
            {
                method: "POST",
                headers: {
                    Authorization: `Bearer ${jwt}`,
                    Accept: "application/json",
                    "Content-Type": "application/json",
                },
                body: JSON.stringify(matches),
            }
        )
        .then((response) => {
            if (response.status === 201) {
                return response.json();
        }})
        .then((data) => {
        console.log("Parsed JSON:", data); // Ver los datos convertidos a JSON
        if (data.message) {
            setMessage(data.message);
            setVisible(true);
        } else {
            navigate("/matches");
        }
    })
        .catch((message) => alert(message));
    }

    
    function handleChange(event) {
        const target = event.target;
        const value = target.value;
        const name = target.name;
        setMatches({ ...matches, [name]: value });
    }

    return (
        <div className="auth-page-container" style={{height: "100vh"}}>
            <h1 className="text-center" style={{ textAlign: "center", color: "green" }}>
                {matches.id ? "Edit Match" : "Create Match"}
            </h1>
            <div  className="custom-form-input">
                {modal}
                <Form onSubmit={handleSubmit}>
                    <div  className="custom-form-input">
                        <Label for="name" className="custom-form-input-label"> Name </Label>
                        <Input
                            type="text"
                            required
                            name="name"
                            id="name"
                            value={matches.name || ""}
                            onChange={handleChange}
                            className="custom-input"
                        />
                    </div>
                    {
                        !matches.isPublic &&
                        <div  className="custom-form-input">
                            <Label for="code" className="custom-form-input-label"> Code </Label>
                            <Input
                                type="text"
                                name="code"
                                id="code"
                                value={matches.code || ""}
                                onChange={(e) => setMatches({ ...matches, code: e.target.value, isPublic: false }) }
                                className="custom-input"
                            />
                        </div>
                    }
                    <div className="custom-form-input">
                        <Label for="isPublic" className="custom-form-input-label">Public</Label>
                        <Input
                            type="checkbox"
                            name="isPublic"
                            checked={matches.isPublic === true}
                            unselectable="on"
                            onChange={(e) => setMatches({ ...matches, isPublic: e.target.checked })}
                        />
                    </div>

                    <br></br>
                    <div className="custom-button-row">
                    <button className="auth-button">Save</button>
                        <Link to={`/matches`} className="auth-button" style={{ textDecoration: "none" }}> Cancel </Link>
                    </div>
                </Form>
            </div>
        </div>
    );
}