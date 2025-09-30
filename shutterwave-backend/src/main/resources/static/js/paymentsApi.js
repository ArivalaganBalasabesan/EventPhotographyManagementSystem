import { fetchJson } from './common.js';
export const charge = (payload) => fetchJson('/api/payments', { method:'POST', body: JSON.stringify(payload) });
