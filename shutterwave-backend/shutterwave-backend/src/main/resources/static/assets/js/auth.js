document.addEventListener('DOMContentLoaded', () => {
    const form = document.getElementById('login-form');
    if (form) {
        form.addEventListener('submit', async (e) => {
            e.preventDefault();
            const username = document.getElementById('username').value;
            const password = document.getElementById('password').value;
            const role = document.getElementById('role').value;

            if ((username === 'arshad' && role === 'photographer') || (username === 'kavindya' && role === 'admin')) {
                if (password === 'password') {
                    localStorage.setItem('token', 'fake-jwt-token');
                    localStorage.setItem('role', role);
                    showToast('Login successful', 'success');
                    redirectToDashboard();
                } else {
                    showToast('Invalid password', 'error');
                }
            } else {
                showToast('Invalid username or role', 'error');
            }
        });
    }
});