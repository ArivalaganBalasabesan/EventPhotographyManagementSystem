import { fetchJson, fetchBlob } from './common.js';
export const listInvoices = () => fetchJson('/api/invoices');                     // GET
export const createInvoice = (payload) =>                                         // POST
    fetchJson('/api/invoices', { method:'POST', body: JSON.stringify(payload) });
export const downloadInvoicePdf = (id) => fetchBlob(`/api/invoices/${id}/pdf`);   // GET (pdf)
