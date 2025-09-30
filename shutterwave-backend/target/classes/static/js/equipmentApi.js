import { fetchJson } from './common.js';
export const listEquipment = () => fetchJson('/equipment'); // GET /api/equipment
