export let API_BASE_URL = '';

export const loadConfig = async () => {
    if (API_BASE_URL) return API_BASE_URL;
    const res = await fetch('/config.json', { cache: 'no-store' });
    if (!res.ok) throw new Error('Cannot load config.json');
    const cfg = await res.json();
    API_BASE_URL = (cfg.apiBaseUrl || '').replace(/\/$/, '');
    window.API_BASE_URL = API_BASE_URL; // convenience for non-module usage
    return API_BASE_URL;

    // loads config.json early
    async function loadConfig() {
        const res = await fetch('/config.json');
        window._CFG = await res.json();
        window.API_BASE_URL = window._CFG.apiBaseUrl;
    }

};
