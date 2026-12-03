const BASE = import.meta.env.VITE_API_BASE_URL || 'https://keystone-porject-of-zidio-development-db-developed-by-jayanta.joyjagatbondu.com';
export function getToken(){ return localStorage.getItem('keystone_token'); }
export function setToken(token){ if(token) localStorage.setItem('keystone_token', token); else localStorage.removeItem('keystone_token'); }
export async function api(path, options={}) {
  const headers = { ...(options.body && !(options.body instanceof FormData) ? {'Content-Type':'application/json'} : {}), ...(getToken()?{Authorization:`Bearer ${getToken()}`} : {}), ...options.headers };
  const response = await fetch(`${BASE}${path}`, { ...options, headers });
  const text = await response.text();
  let data; try { data = text ? JSON.parse(text) : null; } catch { data = text; }
  if(!response.ok) throw new Error((typeof data === 'string' && data) || data?.message || `Request failed (${response.status})`);
  return data;
}
export const endpoints = {
  customers:'/api/customers', sites:'/sites', technicians:'/api/technician', workOrders:'/api/work-orders', auth:'/api/user_auth'
};
