import { Fragment, useLayoutEffect } from "react";
import { Link, useLocation, useSearchParams } from "react-router-dom";
import climbingPhoto from "../static/images/Rocodromo-img02.jpg";
import manualTranslations from "./gameManualTranslations";
import "../static/css/matches/gameManual.css";

const languages = Object.entries(manualTranslations);

function ManualChapter({ id, title, children }) {
  return (
    <section aria-labelledby={id}>
      <h2 id={id} tabIndex={-1}>{title}</h2>
      {children}
    </section>
  );
}

function ManualList({ items, ordered = false }) {
  const List = ordered ? "ol" : "ul";
  return <List>{items.map((item, index) => <li key={index}>{item}</li>)}</List>;
}

export default function GameManual({ signedIn }) {
  const [searchParams] = useSearchParams();
  const { hash } = useLocation();
  const requestedLanguage = searchParams.get("lang");
  const language = languages.some(([id]) => id === requestedLanguage) ? requestedLanguage : "es";
  const guide = manualTranslations[language];

  useLayoutEffect(() => {
    if (hash) {
      document.getElementById(hash.slice(1))?.scrollIntoView();
    } else {
      window.scrollTo(0, 0);
    }
  }, [hash, language]);

  return (
    <main className="game-manual" lang={language}>
      <div className="game-manual-shell">
        <header className="game-manual-hero">
          <div className="game-manual-intro">
            <nav className="game-manual-languages" aria-label={guide.languageLabel}>
              {languages.map(([id, translation]) => (
                <Link
                  key={id}
                  to={{ search: `?lang=${id}`, hash }}
                  lang={id}
                  hrefLang={id}
                  aria-current={language === id ? "true" : undefined}
                >
                  {translation.name}
                </Link>
              ))}
            </nav>
            <h1>{guide.title}</h1>
            <p>{guide.intro}</p>
            <Link className="game-manual-play" to={signedIn ? "/matches" : "/login"}>
              {signedIn ? guide.matchesLink : guide.loginLink}
            </Link>
          </div>
          <img className="game-manual-photo" src={climbingPhoto} alt="" />
        </header>

        <div className="game-manual-layout">
          <nav className="game-manual-index" aria-label={guide.indexLabel}>
            <ul>
              {Object.entries(guide.chapters).map(([id, title]) => (
                <li key={id}><a href={`#${id}`}>{title}</a></li>
              ))}
            </ul>
          </nav>

          <div className="game-manual-chapters">
            <ManualChapter id="empezar" title={guide.chapters.empezar}>
              <ManualList items={guide.startSteps} ordered />
              <p>{guide.startingGear}</p>
            </ManualChapter>

            <ManualChapter id="turno" title={guide.chapters.turno}>
              <p>{guide.turn}</p>
              <p>{guide.playerPanel}</p>
            </ManualChapter>

            <ManualChapter id="preparar" title={guide.chapters.preparar}>
              <p>{guide.ropeSupply}</p>
              <dl className="game-manual-actions">
                {Object.entries(guide.ropeActions).map(([label, explanation]) => (
                  <Fragment key={label}>
                    <dt lang="en">{label}</dt>
                    <dd>{explanation}</dd>
                  </Fragment>
                ))}
              </dl>
              <p>{guide.endPreparing}</p>
            </ManualChapter>

            <ManualChapter id="escalar" title={guide.chapters.escalar}>
              <ManualList items={guide.climbSteps} ordered />
            </ManualChapter>

            <ManualChapter id="fallos" title={guide.chapters.fallos}>
              <ManualList items={guide.failures} />
            </ManualChapter>

            <ManualChapter id="ronda-final" title={guide.chapters["ronda-final"]}>
              <p>{guide.finalRound}</p>
              <p>{guide.winner}</p>
            </ManualChapter>
          </div>
        </div>
      </div>
    </main>
  );
}
