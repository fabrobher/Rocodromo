import jwt_decode from 'jwt-decode';
import { useEffect, useState } from 'react';
import { FiInbox } from "react-icons/fi";
import { useNavigate } from 'react-router-dom';
import { Button, ButtonGroup, Modal, ModalBody, ModalFooter, ModalHeader, Pagination, PaginationItem, PaginationLink, Table } from 'reactstrap';
// import JoinModal from "../components/JoinModal";
import tokenService from "../services/token.service";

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
    const [modalInvitation, setModalInvitation] = useState(false);
    const [invitations, setInvitations] = useState([]);
    const toggleModalInvitation = () => setModalInvitation(!modalInvitation);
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
        if (match.isPublic) {
            handleJoin(match);
            navigate(`/matches/${match.code}/lobby`);
        } else {
            setSelectedMatch(match);
            toggleModal();
        }
    };

    const handleJoinMatch = (matchCode, invitationId) => {
        fetch(`/api/v1/matches/${matchCode}/addUser`, {
            method: "PUT",
            headers: {
                Authorization: `Bearer ${jwt}`,
                "Content-Type": "application/json",
            },
        })
        .then((response) => response.json())
        .then((data) => {
            console.log("User added to match:", data);
            localStorage.setItem("actualMatch", JSON.stringify(data));
            window.location.href = `/matches/${matchCode}/lobby`;
        })
        .then(() => {
            fetch(`/api/v1/social/invite/accept/${invitationId}`, {
                method: "PUT",
                headers: {
                    Authorization: `Bearer ${jwt}`,
                    "Content-Type": "application/json",
                },
            })
            .then((response) => response.json())
            
            .catch((error) => {
                console.error("Error joining match:", error);
            });
        })
        .catch((error) => {
            console.error("Error accepting invitation:", error);
        });
    };


    
    const handleJoinViewerToMatch = (matchCode) => {
        fetch(`/api/v1/matches/${matchCode}/addViewers`, {
            method: "PUT",
            headers: {
                Authorization: `Bearer ${jwt}`,
                "Content-Type": "application/json",
            },
        })
        .then((response) => response.json())
        .then((data) => {
            console.log("Viewer added to match:", data);
            window.location.href = `/matches/${matchCode}/view`;
    }).catch((error) => {
            console.error("Error joining viewer to match:", error);
        });
    }


    const handleJoin = (match) => {
        fetch(`/api/v1/matches/${match.code}/addUser`, {
            method: "PUT",
            headers: {
                Authorization: `Bearer ${jwt}`,
                "Content-Type": "application/json",
            },
        })
            .then((response) => {
                if (!response.ok) {
                    return response.json().then((err) => {
                        throw new Error(err.message);
                    });
                }
                return response.json();
            })
            .then((data) => {
                console.log("User added to match:", data);
                localStorage.setItem("actualMatch", JSON.stringify(match));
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
        <div className="auth-page-container">
            <h1 className="text-center" style={{ color: "darkred" }}>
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
                        <th>Nombre</th>
                        <th>Tipo</th>
                        <th>Creador</th>
                        <th>Estado</th>
                        <th>Resultado</th>
                        <th>Jugadores</th>
                    </tr>
                </thead>
                <tbody>
                    {currentMatches.map((match) => (
                        <tr key={match.id}>
                            <td className="text-center">{match.name}</td>
                            <td className="text-center">{match.isPublic ? "Público" : "Privado"}</td>
                            <td className="text-center">{match.creator ? match.creator.username : "Sin creador"}</td>
                            <td className="text-center">{match.start == null ? 'Esperando' : (match.finish == null ? 'Jugando' : 'Terminado')}</td>
                            <td className="text-center">
                                {match.resultStatus === true
                                    ? "Victoria"
                                    : match.resultStatus === false
                                        ? "Perdida"
                                        : "Pendiente"}
                            </td>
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
                                       // onClick={() => handleJoinClick(match)}
                                    >
                                        Unirse
                                    </Button>
                                    )}

                                </>
                                )}

                                {/* ✅ Mostrar botón de estadísticas si la partida ha terminado */}
                                {match.statusGame === "FINISHED" && (
                                <Button
                                    onClick={() => navigate(`/matches/${match.code}/statistics`)}
                                    style={{
                                    backgroundColor: '#2c3e50',
                                    borderColor: '#ecf0f1',
                                    borderWidth: '2px',
                                    borderStyle: 'solid',
                                    borderRadius: '10px',
                                    width: '300px',
                                    height: '40px',
                                    display: 'flex',
                                    justifyContent: 'center',
                                    alignItems: 'center',
                                    padding: 0,
                                    boxShadow: '0 0 5px #fff',
                                    marginTop: '6px',
                                    }}
                                    title="View statistics"
                                >
                                    Ver estadísticas
                                </Button>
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
            {/*selectedMatch && (
                <JoinModal
                    isOpen={isModalOpen}
                    toggle={toggleModal}
                    match={selectedMatch}
                    onJoin={handleJoin}
                />
             ) */}
        </div>
    );
}