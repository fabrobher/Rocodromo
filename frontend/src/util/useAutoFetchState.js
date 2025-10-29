import { useEffect, useState } from "react";

/**
 * useAutoFetchState - Custom hook to periodically fetch data from a URL.
 *
 * @param {any} initialValue - Initial state value.
 * @param {string} url - Endpoint to call.
 * @param {string|null} jwt - Authorization token.
 * @param {function|null} setMessage - Message handler.
 * @param {function} setVisible - Visibility toggle.
 * @param {string|null} id - Optional identifier. If "new", skip fetch.
 * @param {number} intervalMs - Polling frequency in ms (default: 1000).
 *
 * @returns {[any, Function]} - State and setter function.
 */
export default function useAutoFetchState(initialValue, url, jwt, setMessage, setVisible, id = null, intervalMs = 1000) {
  const [data, setData] = useState(initialValue);

  useEffect(() => {
    if (!url || id === "new") return;

    let active = true;

    const load = () => {
      fetch(url, jwt ? {
        headers: { Authorization: `Bearer ${jwt}` },
      } : {})
        .then(res => res.json())
        .then(json => {
          if (!active) return;
          if (json.message) {
            setMessage?.(json.message);
            setVisible(true);
          } else {
            setData(json);
          }
        })
        .catch(err => {
          console.error("Fetching failed:", err);
          // Evitar mostrar error fugaz por cortes temporales de fetch
          if (!navigator.onLine) {
            setMessage?.("Connection lost. Trying to reconnect...");
          } else {
            console.warn("Temporary fetch issue (ignored).");
          }
        });

    };

    const idInterval = setInterval(load, intervalMs);
    load();

    return () => {
      active = false;
      clearInterval(idInterval);
    };
  }, [url, id, jwt, setMessage, setVisible, intervalMs]);

  return [data, setData];
}