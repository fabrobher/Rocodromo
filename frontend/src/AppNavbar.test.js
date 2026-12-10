import AppNavbar from "./AppNavbar";
import { render, screen } from "./test-utils";

describe('AppNavbar', () => {
    afterEach(() => {
        localStorage.removeItem("jwt");
    });

    test('renders public links correctly', () => {
        render(<AppNavbar />);

        expect(screen.getByRole("link", { name: "Manual" })).toHaveAttribute("href", "/manual");
        expect(screen.getByRole("link", { name: /Rocodromo/ })).toHaveAttribute("href", "/");
        expect(screen.getByRole("link", { name: "Register" })).toBeInTheDocument();
        expect(screen.getByRole("link", { name: "Login" })).toBeInTheDocument();
    });

    test('shows the manual next to matches for signed-in players', () => {
        const payload = btoa(JSON.stringify({ sub: "Climber", authorities: ["PLAYER"] }));
        localStorage.setItem("jwt", JSON.stringify(`e30.${payload}.dGVzdA`));
        render(<AppNavbar />);

        const matches = screen.getByRole("link", { name: "Matches" });
        const manual = screen.getByRole("link", { name: "Manual" });
        expect(matches.closest("li").nextElementSibling).toBe(manual.closest("li"));
    });

});
