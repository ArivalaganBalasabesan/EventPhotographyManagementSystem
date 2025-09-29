async function getShoots() {
    return await fetchWrapper(`${API_BASE_URL}/shoots`);
}

async function getShootById(id) {
    return await fetchWrapper(`${API_BASE_URL}/shoots/${id}`);
}

async function createShoot(shoot) {
    return await fetchWrapper(`${API_BASE_URL}/shoots`, {
        method: 'POST',
        body: JSON.stringify(shoot)
    });
}

async function updateShoot(id, shoot) {
    return await fetchWrapper(`${API_BASE_URL}/shoots/${id}`, {
        method: 'PUT',
        body: JSON.stringify(shoot)
    });
}

async function deleteShoot(id) {
    return await fetchWrapper(`${API_BASE_URL}/shoots/${id}`, {
        method: 'DELETE'
    });
}

async function getEquipment() {
    return await fetchWrapper(`${API_BASE_URL}/equipment`);
}

async function createEquipment(equipment) {
    return await fetchWrapper(`${API_BASE_URL}/equipment`, {
        method: 'POST',
        body: JSON.stringify(equipment)
    });
}

async function deleteEquipment(id) {
    return await fetchWrapper(`${API_BASE_URL}/equipment/${id}`, {
        method: 'DELETE'
    });
}

async function getPhotos() {
    return await fetchWrapper(`${API_BASE_URL}/photos`);
}

async function createPhoto(photo) {
    return await fetchWrapper(`${API_BASE_URL}/photos`, {
        method: 'POST',
        body: JSON.stringify(photo)
    });
}

async function deletePhoto(id) {
    return await fetchWrapper(`${API_BASE_URL}/photos/${id}`, {
        method: 'DELETE'
    });
}

function toggleTheme() {
    const html = document.getElementById('theme');
    html.classList.toggle('dark');
    localStorage.setItem('theme', html.classList.contains('dark') ? 'dark' : 'light');
    playShutterSound();
}

async function switchSection(section, id = null) {
    const role = getRole();
    if (!role) return redirectToApp();
    const content = document.getElementById('app-content');
    content.innerHTML = '';
    document.getElementById('app-title').textContent = section === 'dashboard' ? (role === 'photographer' ? 'Photographer Dashboard' : 'Admin Dashboard') : section.charAt(0).toUpperCase() + section.slice(1);
    document.querySelectorAll('.nav-button').forEach(btn => btn.classList.remove('active'));
    document.querySelector(`button[onclick="switchSection('${section}')"]`)?.classList.add('active');
    document.querySelectorAll('.photographer-only').forEach(el => el.classList.toggle('hidden', role !== 'photographer'));
    document.querySelectorAll('.admin-only').forEach(el => el.classList.toggle('hidden', role !== 'admin'));

    try {
        if (section === 'dashboard') {
            const shoots = await getShoots();
            content.innerHTML += `<h2 class="text-xl font-poppins font-semibold mb-4">Recent Shoots</h2>`;
            const shootsContainer = document.createElement('div');
            shootsContainer.id = 'shoots-list';
            shootsContainer.className = 'grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-4';
            content.appendChild(shootsContainer);
            renderCards('shoots-list', shoots, [
                { key: 'id', label: 'ID' },
                { key: 'location', label: 'Location' },
                { key: 'eventDate', label: 'Date', format: d => new Date(d).toLocaleString() },
                { key: 'status', label: 'Status' }
            ], { link: { key: 'id', url: 'shoot-details' } });

            if (role === 'photographer') {
                const equipment = await getEquipment();
                content.innerHTML += `<h2 class="text-xl font-poppins font-semibold mb-4">Equipment Availability</h2>`;
                const equipmentContainer = document.createElement('div');
                equipmentContainer.id = 'equipment-list';
                equipmentContainer.className = 'grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-4';
                content.appendChild(equipmentContainer);
                renderCards('equipment-list', equipment, [
                    { key: 'name', label: 'Name' },
                    { key: 'type', label: 'Type' },
                    { key: 'status', label: 'Status' }
                ]);
            } else {
                const invoices = [
                    { id: 1, shootId: 1, amount: 500, status: 'Paid' },
                    { id: 2, shootId: 2, amount: 750, status: 'Pending' }
                ];
                content.innerHTML += `<h2 class="text-xl font-poppins font-semibold mb-4">Recent Invoices</h2>`;
                const invoicesContainer = document.createElement('div');
                invoicesContainer.id = 'invoices-list';
                invoicesContainer.className = 'grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-4';
                content.appendChild(invoicesContainer);
                renderCards('invoices-list', invoices, [
                    { key: 'id', label: 'ID' },
                    { key: 'shootId', label: 'Shoot ID' },
                    { key: 'amount', label: 'Amount' },
                    { key: 'status', label: 'Status' }
                ]);
            }
        } else if (section === 'shoots') {
            const shoots = await getShoots();
            const container = document.createElement('div');
            container.id = 'shoots-list';
            container.className = 'grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-4';
            content.appendChild(container);
            const columns = role === 'admin' ? [
                { key: 'id', label: 'ID' },
                { key: 'photographerId', label: 'Photographer ID' },
                { key: 'location', label: 'Location' },
                { key: 'eventDate', label: 'Date', format: d => new Date(d).toLocaleString() },
                { key: 'status', label: 'Status' }
            ] : [
                { key: 'id', label: 'ID' },
                { key: 'location', label: 'Location' },
                { key: 'eventDate', label: 'Date', format: d => new Date(d).toLocaleString() },
                { key: 'status', label: 'Status' }
            ];
            const options = role === 'admin' ? {
                link: { key: 'id', url: 'shoot-details' },
                actions: [{ label: 'Delete', action: `async id => { await deleteShoot(id); switchSection('shoots'); }` }]
            } : { link: { key: 'id', url: 'shoot-details' } };
            renderCards('shoots-list', shoots, columns, options);

            if (role === 'admin') {
                content.innerHTML += `<button onclick="showShootForm();playShutterSound()" class="form-button mt-4 lens-flare">Create Shoot</button>`;
            }
        } else if (section === 'equipment') {
            const equipment = await getEquipment();
            const container = document.createElement('div');
            container.id = 'equipment-list';
            container.className = 'grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-4';
            content.appendChild(container);
            const options = role === 'admin' ? {
                actions: [{ label: 'Delete', action: `async id => { await deleteEquipment(id); switchSection('equipment'); }` }]
            } : {};
            renderCards('equipment-list', equipment, [
                { key: 'name', label: 'Name' },
                { key: 'type', label: 'Type' },
                { key: 'status', label: 'Status' }
            ], options);

            if (role === 'admin') {
                content.innerHTML += `<button onclick="showEquipmentForm();playShutterSound()" class="form-button mt-4 lens-flare">Add Equipment</button>`;
            }
        } else if (section === 'photos' && role === 'admin') {
            const photos = await getPhotos();
            const container = document.createElement('div');
            container.id = 'photos-list';
            container.className = 'grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-4';
            content.appendChild(container);
            renderCards('photos-list', photos, [
                { key: 'id', label: 'ID' },
                { key: 'shootId', label: 'Shoot ID' },
                { key: 'fileName', label: 'URL' },
                { key: 'uploadedAt', label: 'Uploaded', format: d => new Date(d).toLocaleString() }
            ], { actions: [{ label: 'Delete', action: `async id => { await deletePhoto(id); switchSection('photos'); }` }] });
        } else if (section === 'upload' && role === 'photographer') {
            content.innerHTML = `<button onclick="showUploadForm();playShutterSound()" class="form-button lens-flare">Upload Photos</button>`;
        } else if (section === 'shoot-details' && id) {
            const shoot = await getShootById(id);
            const container = document.createElement('div');
            container.id = 'shoot-details';
            container.className = 'card';
            container.innerHTML = `
                <p><strong>ID:</strong> ${shoot.id}</p>
                <p><strong>Location:</strong> ${shoot.location}</p>
                <p><strong>Details:</strong> ${shoot.details}</p>
                <p><strong>Date:</strong> ${new Date(shoot.eventDate).toLocaleString()}</p>
                <p><strong>Status:</strong> ${shoot.status}</p>
            `;
            content.appendChild(container);
            if (role === 'photographer') {
                content.innerHTML += `<button onclick="showStatusForm(${id});playShutterSound()" class="form-button mt-4 lens-flare">Update Status</button>`;
            }
        } else if (section === 'rules' && role === 'admin') {
            content.innerHTML = `
                <div class="card">
                    <h2 class="text-xl font-poppins font-semibold mb-4">System Rules</h2>
                    <button onclick="showRulesForm();playShutterSound()" class="form-button mb-4 lens-flare">Configure Rules</button>
                    <h3 class="text-lg font-semibold mb-2">Financial Report</h3>
                    <p>Simulated: Total revenue $1250 from 2 shoots.</p>
                    <h3 class="text-lg font-semibold mt-4 mb-2">Audit Logs</h3>
                    <p>Simulated: Shoot 1 created on ${new Date().toLocaleString()}</p>
                </div>
            `;
        }
    } catch (error) {
        showToast(`Error loading ${section}`, 'error');
    }
}

function showShootForm() {
    showModal(`
        <h2 class="text-xl font-poppins font-semibold mb-4">Create Shoot</h2>
        <form id="shoot-form" class="space-y-4">
            <div>
                <label for="photographer-id" class="block text-sm">Photographer ID</label>
                <input id="photographer-id" type="text" class="form-input" required>
            </div>
            <div>
                <label for="location" class="block text-sm">Location</label>
                <input id="location" type="text" class="form-input" required>
            </div>
            <div>
                <label for="details" class="block text-sm">Details</label>
                <textarea id="details" class="form-input" required></textarea>
            </div>
            <div>
                <label for="event-date" class="block text-sm">Event Date</label>
                <input id="event-date" type="datetime-local" class="form-input" required>
            </div>
            <div class="flex justify-end space-x-2">
                <button type="button" class="close-modal bg-gray-300 text-gray-900 px-4 py-2 rounded-lg">Cancel</button>
                <button type="submit" class="form-button lens-flare" onclick="playShutterSound()">Create</button>
            </div>
        </form>
    `, async (e) => {
        e.preventDefault();
        const shoot = {
            photographerId: document.getElementById('photographer-id').value,
            location: document.getElementById('location').value,
            details: document.getElementById('details').value,
            eventDate: document.getElementById('event-date').value
        };
        try {
            await createShoot(shoot);
            showToast('Shoot created', 'success');
            document.getElementById('modal').classList.add('hidden');
            switchSection('shoots');
        } catch (error) {
            showToast('Error creating shoot', 'error');
        }
    });
}

function showEquipmentForm() {
    showModal(`
        <h2 class="text-xl font-poppins font-semibold mb-4">Add Equipment</h2>
        <form id="equipment-form" class="space-y-4">
            <div>
                <label for="name" class="block text-sm">Equipment Name</label>
                <input id="name" type="text" class="form-input" required>
            </div>
            <div>
                <label for="type" class="block text-sm">Type</label>
                <input id="type" type="text" class="form-input" required>
            </div>
            <div>
                <label for="status" class="block text-sm">Status</label>
                <select id="status" class="form-input">
                    <option value="Available">Available</option>
                    <option value="Unavailable">Unavailable</option>
                </select>
            </div>
            <div class="flex justify-end space-x-2">
                <button type="button" class="close-modal bg-gray-300 text-gray-900 px-4 py-2 rounded-lg">Cancel</button>
                <button type="submit" class="form-button lens-flare" onclick="playShutterSound()">Add</button>
            </div>
        </form>
    `, async (e) => {
        e.preventDefault();
        const equipment = {
            name: document.getElementById('name').value,
            type: document.getElementById('type').value,
            status: document.getElementById('status').value
        };
        try {
            await createEquipment(equipment);
            showToast('Equipment added', 'success');
            document.getElementById('modal').classList.add('hidden');
            switchSection('equipment');
        } catch (error) {
            showToast('Error adding equipment', 'error');
        }
    });
}

function showUploadForm() {
    showModal(`
        <h2 class="text-xl font-poppins font-semibold mb-4">Upload Photos</h2>
        <form id="photo-form" class="space-y-4">
            <div>
                <label for="shoot-id" class="block text-sm">Shoot ID</label>
                <input id="shoot-id" type="number" class="form-input" required>
            </div>
            <div>
                <label for="photo-urls" class="block text-sm">Photo URLs (comma-separated)</label>
                <textarea id="photo-urls" class="form-input" placeholder="https://example.com/photo1.jpg,https://example.com/photo2.jpg" required></textarea>
            </div>
            <div class="flex justify-end space-x-2">
                <button type="button" class="close-modal bg-gray-300 text-gray-900 px-4 py-2 rounded-lg">Cancel</button>
                <button type="submit" class="form-button lens-flare" onclick="playShutterSound()">Upload</button>
            </div>
        </form>
    `, async (e) => {
        e.preventDefault();
        const shootId = document.getElementById('shoot-id').value;
        const photoUrls = document.getElementById('photo-urls').value.split(',').map(url => url.trim());
        try {
            for (const url of photoUrls) {
                await createPhoto({ shootId, fileName: url, metadata: 'Uploaded via URL' });
            }
            showToast('Photos uploaded', 'success');
            document.getElementById('modal').classList.add('hidden');
            switchSection('upload');
        } catch (error) {
            showToast('Error uploading photos', 'error');
        }
    });
}

function showStatusForm(id) {
    showModal(`
        <h2 class="text-xl font-poppins font-semibold mb-4">Update Status</h2>
        <form id="status-form" class="space-y-4">
            <div>
                <label for="status" class="block text-sm">Status</label>
                <select id="status" class="form-input">
                    <option value="Scheduled">Scheduled</option>
                    <option value="In Progress">In Progress</option>
                    <option value="Completed">Completed</option>
                </select>
            </div>
            <div class="flex justify-end space-x-2">
                <button type="button" class="close-modal bg-gray-300 text-gray-900 px-4 py-2 rounded-lg">Cancel</button>
                <button type="submit" class="form-button lens-flare" onclick="playShutterSound()">Update</button>
            </div>
        </form>
    `, async (e) => {
        e.preventDefault();
        const status = document.getElementById('status').value;
        try {
            await updateShoot(id, { status });
            showToast('Status updated', 'success');
            document.getElementById('modal').classList.add('hidden');
            switchSection('shoot-details', id);
        } catch (error) {
            showToast('Error updating status', 'error');
        }
    });
}

function showRulesForm() {
    showModal(`
        <h2 class="text-xl font-poppins font-semibold mb-4">Configure System Rules</h2>
        <form id="rules-form" class="space-y-4">
            <div>
                <label for="pricing" class="block text-sm">Pricing Rules</label>
                <textarea id="pricing" class="form-input" placeholder="e.g., $100 per hour"></textarea>
            </div>
            <div>
                <label for="cancellations" class="block text-sm">Cancellation Policy</label>
                <textarea id="cancellations" class="form-input" placeholder="e.g., 50% refund within 24 hours"></textarea>
            </div>
            <div class="flex justify-end space-x-2">
                <button type="button" class="close-modal bg-gray-300 text-gray-900 px-4 py-2 rounded-lg">Cancel</button>
                <button type="submit" class="form-button lens-flare" onclick="playShutterSound()">Save</button>
            </div>
        </form>
    `, (e) => {
        e.preventDefault();
        showToast('Rules saved (simulated)', 'success');
        document.getElementById('modal').classList.add('hidden');
    });
}

document.addEventListener('DOMContentLoaded', () => {
    if (localStorage.getItem('theme') === 'dark') document.getElementById('theme').classList.add('dark');
    if (window.location.pathname.includes('login.html')) {
        const form = document.getElementById('login-form');
        if (form) {
            form.addEventListener('submit', async (e) => {
                e.preventDefault();
                const username = document.getElementById('username').value;
                const password = document.getElementById('password').value;
                const role = document.getElementById('role').value;

                if ((username === 'arshad' && role === 'photographer') || (username === 'kavindya' && role === 'admin')) {
                    if (password === 'bala@05') {
                        localStorage.setItem('token', 'fake-jwt-token');
                        localStorage.setItem('role', role);
                        showToast('Login successful', 'success');
                        playShutterSound();
                        redirectToApp();
                    } else {
                        showToast('Invalid password', 'error');
                    }
                } else {
                    showToast('Invalid username or role', 'error');
                }
            });
        }
    } else if (window.location.pathname.includes('app.html')) {
        switchSection('dashboard');
    }
});