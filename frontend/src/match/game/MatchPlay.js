
import tokenService from "../../services/token.service";
import { useEffect, useState } from "react";



const jwt = tokenService.getLocalAccessToken();


export default function MatchPlay() {
    
    const [match, setMatch] = useState(null);
    

    return (
        <div>
            {/* Add your game UI here */}
            <h1>Play Game</h1>
        </div>
    );
}
