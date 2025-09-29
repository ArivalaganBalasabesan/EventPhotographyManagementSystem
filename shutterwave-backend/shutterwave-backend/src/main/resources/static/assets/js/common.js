async function fetchWrapper(url, options = {}) {
    document.getElementById('loading').classList.remove('hidden');
    const token = localStorage.getItem('token');
    const headers = {
        'Content-Type': 'application/json',
        ...options.headers
    };
    if (token) headers['Authorization'] = `Bearer ${token}`;
    try {
        const response = await fetch(url, { ...options, headers });
        if (!response.ok) throw new Error(`HTTP error! Status: ${response.status}`);
        return await response.json();
    } catch (error) {
        showToast(`Error: ${error.message}`, 'error');
        throw error;
    } finally {
        document.getElementById('loading').classList.add('hidden');
    }
}

function getRole() {
    return localStorage.getItem('role');
}

function redirectToApp() {
    const role = getRole();
    if (role) window.location.href = '/app.html';
    else window.location.href = '/login.html';
}

function showToast(message, type) {
    const toast = document.createElement('div');
    toast.className = `fixed bottom-4 right-4 p-4 rounded-lg shadow-lg ${type === 'success' ? 'bg-green-500' : 'bg-red-500'} text-white font-inter`;
    toast.textContent = message;
    document.body.appendChild(toast);
    setTimeout(() => toast.remove(), 3000);
}

function showModal(content, onSubmit) {
    const modal = document.getElementById('modal');
    const modalContent = document.getElementById('modal-content');
    modalContent.innerHTML = content;
    modal.classList.remove('hidden');
    const form = modalContent.querySelector('form');
    if (form && onSubmit) form.addEventListener('submit', onSubmit);
    modalContent.querySelector('.close-modal')?.addEventListener('click', () => modal.classList.add('hidden'));
}

function renderCards(containerId, data, fields, options = {}) {
    const container = document.getElementById(containerId);
    if (!container || !data) return;

    container.innerHTML = '';
    data.forEach(item => {
        const card = document.createElement('div');
        card.className = 'card';
        let content = '';
        fields.forEach(field => {
            const value = field.format ? field.format(item[field.key]) : item[field.key];
            if (options.link && field.key === options.link.key) {
                content += `<p><strong>${field.label}:</strong> <a href="javascript:switchSection('${options.link.url}', ${item[field.key]})" class="text-yellow-400 hover:underline lens-flare" onclick="playShutterSound()">${value}</a></p>`;
            } else {
                content += `<p><strong>${field.label}:</strong> ${value}</p>`;
            }
        });
        if (options.actions) {
            content += '<div class="mt-2">';
            options.actions.forEach(action => {
                content += `<button onclick="${action.action}(${item.id});playShutterSound()" class="text-red-400 hover:underline mr-2 lens-flare">${action.label}</button>`;
            });
            content += '</div>';
        }
        card.innerHTML = content;
        container.appendChild(card);
    });
}

function toggleSidebar() {
    const sidebar = document.querySelector('aside');
    sidebar.classList.toggle('hidden');
}

function playShutterSound() {
    const audio = document.getElementById('shutter-sound');
    audio.currentTime = 0;
    audio.play();
}