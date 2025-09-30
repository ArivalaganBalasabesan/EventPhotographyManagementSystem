export const header = `
<nav style="display:flex;gap:14px;align-items:center;padding:12px 16px;border-bottom:1px solid #eee;background:#0f172a;color:#e2e8f0">
  <strong style="letter-spacing:.3px">ShutterWave</strong>
  <a data-role="*" href="/dashboard.html" style="color:#93c5fd">Dashboard</a>
  <a data-role="admin" href="/event-schedule.html" style="color:#93c5fd">Schedule</a>
  <a data-role="admin" href="/bookings.html" style="color:#93c5fd">Bookings</a>
  <a data-role="admin,photographer" href="/shoots.html" style="color:#93c5fd">Shoots</a>
  <a data-role="photographer" href="/photographer-dashboard.html" style="color:#93c5fd">Photographer</a>
  <a data-role="admin" href="/invoices.html" style="color:#93c5fd">Invoices</a>
  <a data-role="admin,technical-support" href="/vendors.html" style="color:#93c5fd">Vendors</a>
  <a data-role="admin,photo-editor" href="/photos.html" style="color:#93c5fd">Photos</a>
  <a data-role="client" href="/client-dashboard.html" style="color:#93c5fd">My Bookings</a>
  <span style="margin-left:auto"></span>
  <a id="auth-link" href="/login.html" style="color:#e2e8f0;text-decoration:underline">Login</a>

</nav>`;

export const footer = `
<footer style="text-align:center;padding:14px;border-top:1px solid #eee;color:#64748b">
  © 2025 ShutterWave • Capture • Create • Celebrate
</footer>`;

export const mountChrome = () => {
    const top = document.createElement('div'); top.innerHTML = header;
    const bottom = document.createElement('div'); bottom.innerHTML = footer;
    document.body.prepend(top); document.body.append(bottom);

    // inject theme css once
    if (!document.getElementById('theme-css')) {
        const link = document.createElement('link');
        link.id = 'theme-css';
        link.rel = 'stylesheet';
        link.href = '/assets/css/theme.css';
        document.head.appendChild(link);
    }

    const link = document.getElementById('auth-link');
    if (localStorage.getItem('token')) {
        link.textContent = 'Logout';
        link.href = '#';
        link.onclick = (e) => { e.preventDefault(); localStorage.clear(); location.href='/login.html'; };
    }

    const role = (localStorage.getItem('role') || '').toLowerCase();
    document.querySelectorAll('nav a[data-role]')
      .forEach(a => {
        const allow = a.getAttribute('data-role');
        if (allow !== '*') {
          const roles = allow.split(',').map(s => s.trim());
          if (!roles.includes(role)) a.style.display = 'none';
        }
      });
};
