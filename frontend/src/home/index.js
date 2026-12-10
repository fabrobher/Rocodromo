import { Link } from 'react-router-dom';
import '../App.css';
import '../static/css/home/home.css';

export default function Home() {
    return (
        <main className="home-page-container">
            <header className="hero-div">
                <h1>Rocódromo</h1>
                <Link className="home-matches-link" to="/matches">View matches</Link>
            </header>
        </main>
    );
}
