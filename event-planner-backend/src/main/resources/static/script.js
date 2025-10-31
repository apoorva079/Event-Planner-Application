
const API_BASE_URL = 'http://localhost:8080/api';
const authService = new AuthService();

// --- 1. Utility Functions ---

function displayMessage(message, type) {
    const responseDiv = document.getElementById('response-message');
    responseDiv.textContent = message;
    responseDiv.className = type;
    // Clear message after 5 seconds
    setTimeout(() => {
        responseDiv.textContent = '';
        responseDiv.className = '';
    }, 5000);
}

// --- 2. Authentication Service ---

function AuthService() {
    
    // Stores username and Basic Auth header for secured API calls
    this.authData = {
        username: localStorage.getItem('username') || '',
        token: localStorage.getItem('authToken') || '' 
    };

    // Sets the token and saves to local storage
    this.setAuth = function(username, password) {
        // Creates the base64 encoded string: "username:password"
        const token = btoa(`${username}:${password}`);
        this.authData.username = username;
        this.authData.token = `Basic ${token}`;
        
        localStorage.setItem('username', username);
        localStorage.setItem('authToken', this.authData.token);
    };

    // Clears stored data and redirects to login page
    this.logout = function() {
        localStorage.clear();
        this.authData = { username: '', token: '' };
        window.location.href = 'index.html';
    };

    // Gets the Basic Auth header string
    this.getToken = function() {
        return this.authData.token;
    };

    // Gets the role from local storage (set during successful login/redirect)
    this.getRole = function() {
        return localStorage.getItem('role');
    };
    
    // Checks if user is authenticated
    this.isAuthenticated = function() {
        return this.authData.token !== '';
    };

    // Tries to determine where the user should be redirected
    this.redirect = function() {
        const role = this.getRole();
        if (role === 'ADMIN') {
            window.location.href = 'admin.html';
        } else if (role === 'USER') {
            window.location.href = 'user.html';
        } else if (this.isAuthenticated()) {
             // If authenticated but role not set (shouldn't happen with our backend logic)
             window.location.href = 'user.html'; 
        } else if (window.location.pathname.endsWith('index.html')) {
             // Stay on login page
             return;
        } else {
             // Not authenticated, redirect to login
             window.location.href = 'index.html';
        }
    };
}


// --- 3. Login and Signup Logic (Event Handlers) ---

document.addEventListener('DOMContentLoaded', () => {
    // Check authentication status and redirect immediately if needed
    if (authService.isAuthenticated() && !window.location.pathname.endsWith('index.html')) {
        // Only redirect if we are not already on the index page
        authService.redirect();
        return; 
    }

    const loginForm = document.getElementById('login-form');
    const signupForm = document.getElementById('signup-form');
    const showSignupLink = document.getElementById('show-signup');
    const showLoginLink = document.getElementById('show-login');
    const loginSection = document.getElementById('login-section');
    const signupSection = document.getElementById('signup-section');
    
    // Initial check for non-auth pages (admin.html, user.html)
    if (!loginForm && !signupForm) {
        authService.redirect();
        return; 
    }

    // Toggle between login and signup forms
    if(showSignupLink) {
        showSignupLink.addEventListener('click', (e) => {
            e.preventDefault();
            loginSection.style.display = 'none';
            signupSection.style.display = 'block';
        });
    }

    if(showLoginLink) {
        showLoginLink.addEventListener('click', (e) => {
            e.preventDefault();
            signupSection.style.display = 'none';
            loginSection.style.display = 'block';
        });
    }


    // --- Signup Submission ---
    if (signupForm) {
        signupForm.addEventListener('submit', async (e) => {
            e.preventDefault();
            const username = document.getElementById('signup-username').value;
            const password = document.getElementById('signup-password').value;

            try {
                const response = await fetch(`${API_BASE_URL}/auth/signup`, {
                    method: 'POST',
                    headers: { 'Content-Type': 'application/json' },
                    body: JSON.stringify({ username, password })
                });

                const result = await response.text();
                
                if (response.ok) {
                    displayMessage(`Success! ${result}. Please log in.`, 'success');
                    // Automatically switch to login form
                    signupSection.style.display = 'none';
                    loginSection.style.display = 'block';
                    document.getElementById('login-username').value = username;
                    document.getElementById('login-password').focus();
                } else {
                    displayMessage(`Signup Failed: ${result}`, 'error');
                }
            } catch (error) {
                displayMessage('Network error during signup.', 'error');
            }
        });
    }


    // --- Login Submission ---
    if (loginForm) {
        loginForm.addEventListener('submit', async (e) => {
            e.preventDefault();
            const username = document.getElementById('login-username').value;
            const password = document.getElementById('login-password').value;

            // 1. Set Auth Token (Basic Auth header)
            authService.setAuth(username, password);
            
            try {
                // 2. Call the Login API (Spring Security intercepts this)
                const response = await fetch(`${API_BASE_URL}/auth/login`, {
                    method: 'POST',
                    headers: {
                        'Content-Type': 'application/json',
                        'Authorization': authService.getToken() // Send credentials
                    },
                    body: JSON.stringify({ username, password })
                });

                if (response.ok) {
                    const result = await response.text();
                    displayMessage('Login successful! Redirecting...', 'success');
                    
                    // 3. Find the user's role by trying to access a restricted Admin path
                    const role = await checkUserRole();
                    localStorage.setItem('role', role);

                    // 4. Redirect based on role
                    authService.redirect(); 

                } else {
                    displayMessage('Login Failed: Invalid credentials.', 'error');
                    authService.logout(); // Clear bad token
                }
            } catch (error) {
                displayMessage('Network or Server Error during login.', 'error');
                authService.logout();
            }
        });
    }

    // Helper function to determine the user's role after successful login
    async function checkUserRole() {
        // Try accessing an admin-only endpoint
        const adminResponse = await fetch(`${API_BASE_URL}/admin/events`, {
            headers: { 'Authorization': authService.getToken() }
        });
        
        if (adminResponse.status === 200) {
            return 'ADMIN';
        } else if (adminResponse.status === 403) {
            // 403 Forbidden means they are logged in but do not have ADMIN role
            return 'USER';
        }
        return 'USER'; // Default to USER if status is unexpected (e.g. 404 but authenticated)
    }

    // Make utility logout function available globally for admin/user pages
    window.logout = authService.logout;
});