import jwt_decode from "jwt-decode";
import { useEffect, useState } from "react";
import { useNavigate } from "react-router-dom";
import {
  Button,
  ButtonGroup,
  Pagination,
  PaginationItem,
  PaginationLink,
  Card,
  CardBody,
  CardTitle,
  Badge,
  Row,
  Col,
} from "reactstrap";
import JoinModal from "../components/modal/JoinModal";
import tokenService from "../services/token.service";
import "../static/css/auth/authPage.css";
import "../static/css/matches/matchListing.css";

import getErrorModal from "../util/getErrorModal";

const jwt = tokenService.getLocalAccessToken();

const statusLabels = {
  NOT_STARTED: "Not started",
  IN_PROGRESS: "In progress",
  PLAYING: "In progress",
  FINISHED: "Finished",
};

export default function MatchListing() {
  const [matches, setMatches] = useState([]);
  const [message, setMessage] = useState(null);
  const [visible, setVisible] = useState(false);
  const navigate = useNavigate();
  const [username, setUsername] = useState("");
  const [isModalOpen, setIsModalOpen] = useState(false);
  const [selectedMatch, setSelectedMatch] = useState(null);
  const [role, setRole] = useState("");
  const [currentPage, setCurrentPage] = useState(1);
  const itemsPerPage = 6;

  const modal = getErrorModal(setVisible, visible, message);

  useEffect(() => {
    if (jwt) {
      const decoded = jwt_decode(jwt);
      setRole(Array.isArray(decoded.authorities) ? decoded.authorities[0] : decoded.authorities);
      setUsername(decoded.sub);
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
        if (Array.isArray(data)) setMatches(data);
        else {
          console.error("Expected an array but got:", data);
          setMatches([]);
        }
      })
      .catch((error) => {
        console.error("Error fetching matches:", error);
        setMatches([]);
      });
  };

  useEffect(() => {
    fetchMatches();
    const interval = setInterval(fetchMatches, 2000);
    return () => clearInterval(interval);
  }, [jwt]);

  const toggleModal = () => setIsModalOpen(!isModalOpen);

  const handleJoinClick = (match) => {
    if (!match) return;
    const status = (match.statusGame || "").toUpperCase() || "UNKNOWN";

    if (match.isPublic) {
      handleJoin(match);
      if (status === "IN_PROGRESS") navigate(`/matches/${match.code}/play`);
      else if (status === "NOT_STARTED") navigate(`/matches/${match.code}/lobby`);
      else if (status === "FINISHED") navigate(`/matches/${match.code}/victory`);
      else navigate(`/matches/${match.code}/lobby`);
    } else {
      setSelectedMatch(match);
      toggleModal();
    }
  };

  const handleJoin = (match) => {
    const alreadyJoined = match.users?.some((u) => u.username === username);
    if (alreadyJoined) {
      navigate(`/matches/${match.code}/lobby`);
      return;
    }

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
        localStorage.setItem("actualMatch", JSON.stringify(data));
        navigate(`/matches/${match.code}/lobby`);
      })
      .catch((error) => {
        console.error("Error joining match:", error);
        setMessage(error.message);
        setVisible(true);
      });
  };

  // pagination logic
  const indexOfLast = currentPage * itemsPerPage;
  const indexOfFirst = indexOfLast - itemsPerPage;
  const currentMatches = matches.slice(indexOfFirst, indexOfLast);
  const totalPages = Math.max(1, Math.ceil(matches.length / itemsPerPage));
  const paginate = (n) => setCurrentPage(Math.min(Math.max(1, n), totalPages));

  return (
    <div className="match-listing-container admin-style-font">
      <div className="match-listing-header">
        <h1 className="match-listing-title">Matches</h1>
        <div className="header-actions">
          <Button color="warning" outline onClick={() => navigate("/matches/create")}>
            Create match
          </Button>
        </div>
      </div>

      {modal}

      {matches.length === 0 ? (
        <div className="empty-state">
          <p>No matches available.</p>
          <Button color="secondary" outline onClick={fetchMatches}>
            Refresh
          </Button>
        </div>
      ) : (
        <>
          <Row className="match-grid">
            {currentMatches.map((match) => {
              const status = (match.statusGame || "UNKNOWN").toUpperCase();
              const isCreator = username === match.playerCreator;
              const playersLabel =
                !match.users || match.users.length === 0
                  ? "No players"
                  : match.users.length <= 4
                  ? match.users.map((u) => u.username).join(", ")
                  : `${match.users.length} players`;

              return (
                <Col key={match.id} md="6" lg="4" className="match-col">
                  <Card className="match-card project-font">
                    <CardBody>
                      <div className="card-top">
                        <CardTitle tag="h5" className="match-name">
                          {match.name}
                        </CardTitle>
                        <div className="badges">
                          <span className={`status-badge status-badge--${status.toLowerCase()}`}>
                            {statusLabels[status] ?? "Unknown"}
                          </span>
                          <Badge color={match.isPublic ? "success" : "secondary"} className="type-badge">
                            {match.isPublic ? "Public" : "Private"}
                          </Badge>
                        </div>
                      </div>

                      <div className="match-meta">
                        <div>
                          <strong>Creator:</strong> {match.creator?.username ?? "N/A"}
                        </div>
                        <div>
                          <strong>Players:</strong> {playersLabel}
                        </div>
                      </div>

                      <div className="match-actions">
                        {(isCreator || role === "ADMIN") && (
                          <ButtonGroup className="mr-2">
                            <Button size="sm" color="warning" outline onClick={() => navigate(`/matches/${match.id}/edit`)}>
                              Edit
                            </Button>
                          </ButtonGroup>
                        )}

                        {match.finish == null && match.winner == null && match.users.length < 4 && status !== "PLAYING" && (
                          <Button size="sm" color="primary" onClick={() => handleJoinClick(match)}>
                            Join
                          </Button>
                        )}
                      </div>
                    </CardBody>
                  </Card>
                </Col>
              );
            })}
          </Row>

          <div className="pagination-wrapper">
            <Pagination aria-label="Page navigation" className="justify-content-center">
              <PaginationItem disabled={currentPage === 1}>
                <PaginationLink previous onClick={() => paginate(currentPage - 1)} />
              </PaginationItem>

              {Array.from({ length: totalPages }, (_, i) => i + 1).map((page) => (
                <PaginationItem key={page} active={page === currentPage}>
                  <PaginationLink onClick={() => paginate(page)}>{page}</PaginationLink>
                </PaginationItem>
              ))}

              <PaginationItem disabled={currentPage === totalPages}>
                <PaginationLink next onClick={() => paginate(currentPage + 1)} />
              </PaginationItem>
            </Pagination>
          </div>
        </>
      )}

      {selectedMatch && (
        <JoinModal isOpen={isModalOpen} toggle={toggleModal} match={selectedMatch} onJoin={handleJoin} />
      )}
    </div>
  );
}
