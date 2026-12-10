import { useCallback, useEffect, useRef, useState } from "react";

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
 * @returns {[any, Function, Function]} - State, setter, and immediate refresh.
 */
export default function useAutoFetchState(initialValue, url, jwt, setMessage, setVisible, id = null, intervalMs = 1000) {
  const [data, setData] = useState(initialValue);
  const refreshRef = useRef(null);
  const refresh = useCallback(() => refreshRef.current?.(), []);

  useEffect(() => {
    if (!url || id === "new") return;

    let pendingRequest;
    const load = async (refreshNow = false) => {
      if (pendingRequest && !refreshNow) return;
      pendingRequest?.abort();

      const request = new AbortController();
      pendingRequest = request;
      try {
        const response = await fetch(url, {
          headers: jwt ? { Authorization: `Bearer ${jwt}` } : undefined,
          signal: request.signal,
        });
        const json = await response.json();
        if (request.signal.aborted) return;
        if (!response.ok || json?.message) {
          setMessage?.(json?.message || "Could not load game data.");
          setVisible?.(true);
        } else {
          setData(json);
        }
      } catch (error) {
        if (request.signal.aborted) return;
        console.error("Fetching failed:", error);
        if (!navigator.onLine) {
          setMessage?.("Connection lost. Trying to reconnect...");
        }
      } finally {
        if (pendingRequest === request) pendingRequest = null;
      }
    };

    refreshRef.current = () => load(true);
    const idInterval = setInterval(() => load(), intervalMs);
    load();

    return () => {
      refreshRef.current = null;
      pendingRequest?.abort();
      clearInterval(idInterval);
    };
  }, [url, id, jwt, setMessage, setVisible, intervalMs]);

  return [data, setData, refresh];
}
