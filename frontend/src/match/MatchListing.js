import jwt_decode from 'jwt-decode';
import { useEffect, useState } from 'react';
import { useNavigate } from 'react-router-dom';
import { Button, ButtonGroup, Pagination, PaginationItem, PaginationLink, Table } from 'reactstrap';
import JoinModal from "../components/modal/JoinModal";
import tokenService from "../services/token.service";
import '../static/css/auth/authPage.css';
import '../static/css/matches/matchListing.css';

import getErrorModal from "../util/getErrorModal";

const jwt = tokenService.getLocalAccessToken();

export default function MatchListing() {
    const [matches, setMatches] = useState([]);
    const [message, setMessage] = useState(null);
    const [visible, setVisible] = useState(false);
    const navigate = useNavigate();
    const [username, setUsername] = useState("");
    const [isModalOpen, setIsModalOpen] = useState(false);
    const [selectedMatch, setSelectedMatch] = useState(null);
    const [role, setRole] = useState("");


    const [currentPage, setCurrentPage] = useState(1); // Página actual
    const itemsPerPage = 5; // Número de partidas por página

    const modal = getErrorModal(setVisible, visible, message);

    useEffect(() => {
        if (jwt) {
            setRole(jwt_decode(jwt).authorities[0]);
            setUsername(jwt_decode(jwt).sub);
        }
    }, [jwt]);
    
    
    const fetchMatches = () => {
        fetch(`/api/v1/matches`, {
            headers: {
                Authorization: `Bearer ${jwt}`,
            },
        })
            .then((response) => response.json())
            .then((data) => {
                if (Array.isArray(data)) {
                    setMatches(data);
                } else {
                    console.error("Expected an array but got:", data);
                    setMatches([]); // En caso de error, asignar un arreglo vacío
                }
            })
            .catch((error) => {
                console.error("Error fetching matches:", error);
                setMatches([]); // Manejar errores asignando un arreglo vacío
            });
    };

    useEffect(() => {
        fetchMatches(); // Fetch inicial
        const interval = setInterval(() => {
            fetchMatches();
        }, 1000); // Actualización cada segundo

        return () => clearInterval(interval); // Cleanup en desmontaje
    }, [jwt]);

    const toggleModal = () => setIsModalOpen(!isModalOpen);

    const handleJoinClick = (match) => {
        if (!match) return;

        // Estado actual del match
        const status = match.statusGame?.toUpperCase() ?? "UNKNOWN";

        if (match.isPublic) {
            handleJoin(match);

            // 🔹 Dependiendo del estado, redirige a la vista adecuada
            if (status === "IN_PROGRESS") {
                navigate(`/matches/${match.code}/play`);
            } else if (status === "NOT_STARTED") {
                navigate(`/matches/${match.code}/lobby`);
            } else if (status === "FINISHED") {
                navigate(`/matches/${match.code}/victory`);
            } else {
                navigate(`/matches/${match.code}/lobby`);
            }
        } else {
            // Si es privada → abrir modal de código
            setSelectedMatch(match);
            toggleModal();
        }
    };




    const handleJoin = (match) => {
        const alreadyJoined = match.users?.some((u) => u.username === username);
        // console.log("Estado actual de los usuarios en el match:", match.users);

        if (alreadyJoined) {
            // Ya está unido → solo navegar
            navigate(`/matches/${match.code}/lobby`);
            return;
        }

        // No está unido → llamar al backend
        fetch(`/api/v1/matches/${match.code}/addPlayer`, {
            method: "PUT",
            headers: {
                Authorization: `Bearer ${jwt}`,
                "Content-Type": "application/json",
            },
        })
        .then((response) => {
            if (!response.ok) {
                return response.json().then((err) => {
                    throw new Error(err.message || "Failed to join match");
                });
            }
            return response.json();
        })
        .then((data) => {
            console.log("Player added to match:", data);
    
            localStorage.setItem("actualMatch", JSON.stringify(data));
            navigate(`/matches/${match.code}/lobby`);
        })
        .catch((error) => {
            console.error("Error joining match:", error);
            setMessage(error.message);
            setVisible(true);
        });
    };



    

    // Lógica de paginación
    const indexOfLastMatch = currentPage * itemsPerPage;
    const indexOfFirstMatch = indexOfLastMatch - itemsPerPage;
    const currentMatches = matches.slice(indexOfFirstMatch, indexOfLastMatch);
    const totalPages = Math.ceil(matches.length / itemsPerPage);

    const paginate = (pageNumber) => setCurrentPage(pageNumber);

    return (
        <div className="auth-page-container" >
            <h1 className="custom-title">
                PARTIDAS
            </h1>
            {modal}
            <div className="float-right">
                <Button
                    className="btn btn-dark"   
                    outline
                    color="warning"
                    onClick={() => navigate("/matches/create")}
                >
                    Crear partida
                </Button>

            </div>
            <br />
            <Table aria-label="matches" className="transparent-table">
                <thead>
                    <tr>
                        <th>Name</th>
                        <th>Type</th>
                        <th>Creator</th>
                        <th>State</th>
                        <th>Players</th>
                    </tr>
                </thead>
                <tbody>
                    {currentMatches.map((match) => (
                        <tr key={match.id}>
                            <td className="text-center">{match.name}</td>
                            <td className="text-center">{match.isPublic ? "Público" : "Privado"}</td>
                            <td className="text-center">{match.creator ? match.creator.username : "Sin creador"}</td>
                            <td className="text-center">{match.statusGame}</td>
                            <td className="text-center">
                                {match.users && match.users.length === 0
                                    ? 'No hay jugadores'
                                    : match.users.length <= 4
                                        ? match.users.map(user => user.username).join(', ')
                                        : ''}
                            </td>
                            <td className="text-center">
                            <div className="custom-button-row">
                                {(username === match.playerCreator || role === "ADMIN") && (
                                <ButtonGroup>
                                    <Button
                                    className="btn btn-dark"
                                    outline
                                    color="warning"
                                    size="lg"
                                    onClick={() => { navigate(`/matches/edit/${match.id}`) }}
                                    >
                                    Editar
                                    </Button>
                                </ButtonGroup>
                                )}

                                {/* Mostrar Join si no ha empezado */}
                                {role !== "ADMIN" && match.finish == null && match.winner == null && (
                                <>
                                    {match.users.length < 4 && match.statusGame !== "PLAYING" && (
                                    <Button
                                        className="btn btn-dark"
                                        outline
                                        color="warning"
                                        size="lg"
                                        onClick={() => handleJoinClick(match)}
                                    >
                                        Unirse
                                    </Button>
                                    )}

                                </>
                                )}

                            </div>
                            </td>

                        </tr>
                    ))}
                </tbody>
            </Table>
            <Pagination aria-label="Page navigation" className="justify-content-center">
                <PaginationItem disabled={currentPage === 1}>
                    <PaginationLink previous onClick={() => paginate(currentPage - 1)} />
                </PaginationItem>
                {Array.from({ length: totalPages }, (_, i) => i + 1).map((page) => (
                    <PaginationItem key={page} active={page === currentPage}>
                        <PaginationLink onClick={() => paginate(page)}>
                            {page}
                        </PaginationLink>
                    </PaginationItem>
                ))}
                <PaginationItem disabled={currentPage === totalPages}>
                    <PaginationLink next onClick={() => paginate(currentPage + 1)} />
                </PaginationItem>
            </Pagination>
            {selectedMatch && (
                <JoinModal
                    isOpen={isModalOpen}
                    toggle={toggleModal}
                    match={selectedMatch}
                    onJoin={handleJoin}
                />
            )}
        </div>
    );
}