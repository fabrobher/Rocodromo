import jwt_decode from "jwt-decode";
import { ErrorBoundary } from "react-error-boundary";
import { Route, Routes } from "react-router-dom";
import UserEditAdmin from "./admin/users/UserEditAdmin";
import UserListAdmin from "./admin/users/UserListAdmin";
import AppNavbar from "./AppNavbar";
import Login from "./auth/login";
import Logout from "./auth/logout";
import Register from "./auth/register";
import Home from "./home";
import CurrentUser from "./home/currentuser";
import CreateMatch from "./match/CreateMatch";
import MatchPlay from "./match/game/MatchPlay.js";
import MatchListing from "./match/MatchListing";
import MatchLobby from "./match/MatchLobby";
import GameManual from "./match/GameManual";
import PrivateRoute from "./privateRoute";
import SwaggerDocs from "./public/swagger";
import tokenService from "./services/token.service";
import VictoryPage from "./match/game/components/endGame/VictoryPage";
import ProfilePage from "./profile/ProfilePage.js"; 
import ProfileEdit from "./profile/ProfileEdit";
import EditMatch from "./match/EditMatch";


function ErrorFallback({ error, resetErrorBoundary }) {
  return (
    <div role="alert">
      <p>Something went wrong:</p>
      <pre>{error.message}</pre>
      <button onClick={resetErrorBoundary}>Try again</button>
    </div>
  )
}

function App() {
  const jwt = tokenService.getLocalAccessToken();
  let roles = []
  if (jwt) {
    roles = getRolesFromJWT(jwt);
  }

  function getRolesFromJWT(jwt) {
    return jwt_decode(jwt).authorities;
  }

  let adminRoutes = <></>;
  let playerRoutes = <></>;
  let userRoutes = <></>;
  let vetRoutes = <></>;
  let publicRoutes = <></>;

  roles.forEach((role) => {
    if (role === "ADMIN") {
      adminRoutes = (
        <>
          <Route path="/users" exact={true} element={<PrivateRoute><UserListAdmin /></PrivateRoute>} />
          <Route path="/users/:username" exact={true} element={<PrivateRoute><UserEditAdmin /></PrivateRoute>} />
          <Route path="/profile" element={<PrivateRoute><ProfilePage /></PrivateRoute>} />
          <Route path="/profile/:id" element={<PrivateRoute><ProfileEdit /></PrivateRoute>} />


          <Route path="/matches/create" element={<PrivateRoute><CreateMatch /></PrivateRoute>} />
          <Route path="/matches/:code/edit" element={<PrivateRoute><EditMatch /></PrivateRoute>} />
          <Route path="/matches/:code/lobby" element={<PrivateRoute><MatchLobby /></PrivateRoute>} />
          <Route path="/matches/:code/play" element={<PrivateRoute><MatchPlay /></PrivateRoute>} />
          <Route path="/matches/:code/victory" element={<PrivateRoute><VictoryPage /></PrivateRoute>} />

        </>)
    }
    if (role === "PLAYER") {
      playerRoutes = (
        <>
          <Route path="/profile" element={<PrivateRoute><ProfilePage /></PrivateRoute>} />
          <Route path="/profile/:id" element={<PrivateRoute><ProfileEdit /></PrivateRoute>} />

          <Route path="/matches" element={<MatchListing />} />
          <Route path="/matches/create" element={<PrivateRoute><CreateMatch /></PrivateRoute>} />
          <Route path="/matches/:code/lobby" element={<PrivateRoute><MatchLobby /></PrivateRoute>} />
          <Route path="/matches/:code/play" element={<PrivateRoute><MatchPlay /></PrivateRoute>} />
          <Route path="/matches/:code/victory" element={<PrivateRoute><VictoryPage /></PrivateRoute>} />



        </>)
    }    
  })
  if (!jwt) {
    publicRoutes = (
      <>        
        <Route path="/register" element={<Register />} />
        <Route path="/login" element={<Login />} />
      </>
    )
  } else {
    userRoutes = (
      <>
        {/* <Route path="/dashboard" element={<PrivateRoute><Dashboard /></PrivateRoute>} /> */}        
        <Route path="/logout" element={<Logout />} />
        <Route path="/login" element={<Login />} />
        {/*<Route path="/matches" element={<MatchListing />} />*/}

      </>
    )
  }

  return (
    <div>
      <ErrorBoundary FallbackComponent={ErrorFallback} >
        <AppNavbar />
        <Routes>
          <Route path="/" exact={true} element={<Home />} />
          <Route path="/docs" element={<SwaggerDocs />} />
          <Route path="/currentuser" element={<CurrentUser />} />
          <Route path="/matches" element={<MatchListing />} />
          <Route path="/manual" element={<GameManual signedIn={Boolean(jwt)} />} />

          
          {publicRoutes}
          {userRoutes}
          {adminRoutes}
          {playerRoutes}
          {vetRoutes}
        </Routes>
      </ErrorBoundary>
    </div>
  );
}

export default App;
