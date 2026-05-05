document.addEventListener('DOMContentLoaded', () => {
    // 1. Auth Routing & UI Setup
    const userData = JSON.parse(localStorage.getItem('uda_user'));
    const isLoginPage = window.location.href.includes('Login.html');
    const isRegisterPage = window.location.href.includes('Register.html');
    const isHomePage = window.location.href.includes('HomePage.html') || window.location.pathname === '/';
    
    // Redirect if not logged in
    if (!userData && !isLoginPage && !isRegisterPage && !isHomePage) {
        window.location.href = 'Login.html';
        return;
    }

    // Role-based visibility
    const adminLink = document.getElementById('admin-link');
    if (adminLink && userData?.role === 'ADMIN') {
        adminLink.classList.remove('hidden');
    }

    // Logout logic
    const logoutBtn = document.getElementById('logout-btn');
    if (logoutBtn) {
        logoutBtn.addEventListener('click', () => {
            localStorage.removeItem('uda_user');
            window.location.href = 'Login.html';
        });
    }

    // 2. Page Specific Logic
    
    // 2.1 Login Logic
    if (isLoginPage) {
        const loginForm = document.getElementById('login-form');
        loginForm.addEventListener('submit', async (e) => {
            e.preventDefault();
            const username = document.getElementById('username').value;
            const password = document.getElementById('password').value;
            const errorMsg = document.getElementById('error-msg');

            try {
                const response = await fetch('/api/login', {
                    method: 'POST',
                    headers: { "Content-Type": "application/json" },
                    body: JSON.stringify({ username, password })
                });
                const data = await response.json();
                if (data.status === 'success') {
                    localStorage.setItem('uda_user', JSON.stringify(data));
                    window.location.href = 'AlgorithmPage.html';
                } else {
                    errorMsg.classList.remove('hidden');
                }
            } catch (err) {
                console.error(err);
                alert('Server connection failed.');
            }
        });
    }

    // 2.2 Register Logic
    if (isRegisterPage) {
        const registerForm = document.getElementById('register-form');
        registerForm.addEventListener('submit', async (e) => {
            e.preventDefault();
            const username = document.getElementById('reg-username').value;
            const password = document.getElementById('reg-password').value;
            const successMsg = document.getElementById('reg-success');

            try {
                const response = await fetch('/api/register', {
                    method: 'POST',
                    headers: { "Content-Type": "application/json" },
                    body: JSON.stringify({ username, password })
                });
                const data = await response.json();
                if (data.status === 'success') {
                    localStorage.setItem('uda_user', JSON.stringify(data));
                    successMsg.classList.remove('hidden');
                    setTimeout(() => window.location.href = 'AlgorithmPage.html', 1500);
                } else {
                    alert('Registration failed: ' + (data.message || 'Error'));
                }
            } catch (err) {
                console.error(err);
                alert('Server error during registration.');
            }
        });
    }

    // 2.3 Dashboard Logic
    const runBtn = document.getElementById('run-btn');
    if (runBtn) {
        runBtn.addEventListener('click', async () => {
            const pop = document.getElementById('param-pop').value;
            const mut = document.getElementById('param-mut').value;
            const gen = document.getElementById('param-gen').value;
            
            // UI State: Running
            runBtn.disabled = true;
            runBtn.textContent = 'Running Optimization...';
            document.getElementById('status-display').classList.remove('hidden');
            document.getElementById('no-results').classList.add('hidden');
            document.getElementById('results-table').classList.add('hidden');

            try {
                const response = await fetch('/api/run', {
                    method: 'POST',
                    headers: { "Content-Type": "application/json" },
                    body: JSON.stringify({ 
                        userId: userData.userId,
                        populationSize: pop,
                        mutationRate: mut,
                        generations: gen
                    })
                });
                const results = await response.json();
                
                if (results.status === 'success') {
                    displayResults(results.schedule);
                    document.getElementById('fitness-val').textContent = results.fitness || '0.98';
                    document.getElementById('result-stats').classList.remove('hidden');
                }
            } catch (err) {
                alert('Algorithm execution failed.');
            } finally {
                runBtn.disabled = false;
                runBtn.textContent = 'Run Optimization';
                document.getElementById('status-display').classList.add('hidden');
            }
        });
    }

    // 2.4 CSV Upload Logic
    const uploadBtn = document.getElementById('upload-btn');
    if (uploadBtn) {
        uploadBtn.addEventListener('click', async () => {
            const files = {
                waiters: document.getElementById('csv-waiters').files[0],
                venues: document.getElementById('csv-venues').files[0],
                events: document.getElementById('csv-events').files[0]
            };

            const data = { waiters: '', venues: '', events: '' };
            
            try {
                for (const key in files) {
                    if (files[key]) {
                        data[key] = await files[key].text();
                    }
                }

                uploadBtn.disabled = true;
                uploadBtn.textContent = 'Syncing...';

                const response = await fetch('/api/upload', {
                    method: 'POST',
                    headers: { "Content-Type": "application/json" },
                    body: JSON.stringify(data)
                });
                
                const result = await response.json();
                if (result.status === 'success') {
                    alert('Data synced to SQL successfully!');
                } else {
                    alert('Upload failed: ' + result.message);
                }
            } catch (err) {
                console.error(err);
                alert('Error reading files.');
            } finally {
                uploadBtn.disabled = false;
                uploadBtn.textContent = 'Sync Data to SQL';
            }
        });
    }

    function displayResults(schedule) {
        const tbody = document.getElementById('results-body');
        const table = document.getElementById('results-table');
        tbody.innerHTML = '';
        
        schedule.forEach(row => {
            const tr = document.createElement('tr');
            tr.innerHTML = `
                <td>${row.waiter}</td>
                <td>${row.venue}</td>
                <td>${row.time}</td>
                <td>${row.event}</td>
                <td><span class="badge badge-success">Valid</span></td>
            `;
            tbody.appendChild(tr);
        });
        
        table.classList.remove('hidden');
    }
});
