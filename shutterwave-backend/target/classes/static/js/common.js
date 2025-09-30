import { loadConfig } from './config.js';

export const qs  = (s, el=document) => el.querySelector(s);
export const html = (el, s) => (el.innerHTML = s);

export const authGuard = () => {
    if (!localStorage.getItem('token')) location.href = '/login.html';
};

const buildHeaders = () => {
    const h = { 'Content-Type': 'application/json' };
    const t = localStorage.getItem('token');
    if (t) h.Authorization = `Bearer ${t}`;
    return h;
};

export const fetchJson = async (path, opts = {}) => {
    const base = await loadConfig();
    const res = await fetch(`${base}${path}`, {
        ...opts,
        headers: { ...buildHeaders(), ...(opts.headers || {}) }
    });
    if (!res.ok) throw new Error(await res.text());
    return res.json();
};

export const fetchBlob = async (path, opts = {}) => {
    const base = await loadConfig();
    const res = await fetch(`${base}${path}`, {
        ...opts,
        headers: { ...(opts.headers || {}), ...buildHeaders() }
    });
    if (!res.ok) throw new Error(await res.text());
    return res.blob();
};

export const toast = (msg, type='info') => {
    let el = document.getElementById('toast');
    if (!el) {
        el = document.createElement('div');
        el.id = 'toast';
        el.style.cssText = `
      position: fixed; right: 16px; bottom: 16px; padding: 12px 14px;
      border-radius: 8px; color: #fff; z-index: 9999; font-family: system-ui, sans-serif;
      box-shadow: 0 8px 24px rgba(0,0,0,.15); transition: opacity .2s ease;
    `;
        document.body.appendChild(el);
    }
    el.style.background = type === 'error' ? '#e11d48' : type === 'success' ? '#16a34a' : '#2563eb';
    el.textContent = msg;
    el.style.opacity = '1';
    setTimeout(() => el.style.opacity = '0', 2200);
};
