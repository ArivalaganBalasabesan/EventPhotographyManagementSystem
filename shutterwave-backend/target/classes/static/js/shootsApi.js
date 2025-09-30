import { fetchJson } from './common.js';

export const listShoots   = () => fetchJson('/api/shoots');              // GET /api/shoots
export const getShoot     = (id) => fetchJson(`/api/shoots/${id}`);      // GET /api/shoots/{id}
export const updateStatus = (id, status) =>
    fetchJson(`/api/shoots/${id}`, { method:'PUT', body: JSON.stringify({ status }) });
export const listAssignments = (photographerId) =>
    fetchJson(`/api/shoots/photographers/${encodeURIComponent(photographerId)}/assignments`);
