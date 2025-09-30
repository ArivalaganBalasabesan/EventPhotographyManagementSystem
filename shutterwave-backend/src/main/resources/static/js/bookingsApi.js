import { fetchJson } from './common.js';

export const listBookings = () => fetchJson('/api/bookings');
export const createBooking = (payload) => fetchJson('/api/bookings', { method:'POST', body: JSON.stringify(payload) });
export const updateBooking = (id, payload) => fetchJson(`/api/bookings/${id}`, { method:'PUT', body: JSON.stringify(payload) });
export const getAvailability = (date, location) =>
  fetchJson(`/api/bookings/availability?date=${encodeURIComponent(date||'')}&location=${encodeURIComponent(location||'')}`);

