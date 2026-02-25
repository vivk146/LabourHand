// LabourHand Application JavaScript

const API_BASE_URL = '/labourhand/api';

// User Authentication
class AuthAPI {
    static async register(userData) {
        try {
            const response = await fetch(`${API_BASE_URL}/auth/register`, {
                method: 'POST',
                headers: { 'Content-Type': 'application/json' },
                body: JSON.stringify(userData)
            });
            return await response.json();
        } catch (error) {
            console.error('Registration error:', error);
            throw error;
        }
    }

    static async login(email, password) {
        try {
            const response = await fetch(`${API_BASE_URL}/auth/login`, {
                method: 'POST',
                headers: { 'Content-Type': 'application/json' },
                body: JSON.stringify({ email, password })
            });
            return await response.json();
        } catch (error) {
            console.error('Login error:', error);
            throw error;
        }
    }

    static async updateProfile(userId, userData) {
        try {
            const response = await fetch(`${API_BASE_URL}/auth/profile/${userId}`, {
                method: 'PUT',
                headers: { 'Content-Type': 'application/json' },
                body: JSON.stringify(userData)
            });
            return await response.json();
        } catch (error) {
            console.error('Profile update error:', error);
            throw error;
        }
    }
}

// Project Management
class ProjectAPI {
    static async createProject(projectData, ownerId) {
        try {
            const response = await fetch(`${API_BASE_URL}/projects?ownerId=${ownerId}`, {
                method: 'POST',
                headers: { 'Content-Type': 'application/json' },
                body: JSON.stringify(projectData)
            });
            return await response.json();
        } catch (error) {
            console.error('Project creation error:', error);
            throw error;
        }
    }

    static async getOpenProjects() {
        try {
            const response = await fetch(`${API_BASE_URL}/projects/open`);
            return await response.json();
        } catch (error) {
            console.error('Error fetching open projects:', error);
            throw error;
        }
    }

    static async getProjectsByLocation(location) {
        try {
            const response = await fetch(`${API_BASE_URL}/projects/location/${location}`);
            return await response.json();
        } catch (error) {
            console.error('Error fetching projects by location:', error);
            throw error;
        }
    }

    static async getProjectById(projectId) {
        try {
            const response = await fetch(`${API_BASE_URL}/projects/${projectId}`);
            return await response.json();
        } catch (error) {
            console.error('Error fetching project:', error);
            throw error;
        }
    }

    static async getProjectsByOwner(ownerId) {
        try {
            const response = await fetch(`${API_BASE_URL}/projects/owner/${ownerId}`);
            return await response.json();
        } catch (error) {
            console.error('Error fetching owner projects:', error);
            throw error;
        }
    }

    static async selectWorker(projectId, workerId, ownerId) {
        try {
            const response = await fetch(`${API_BASE_URL}/projects/${projectId}/select-worker?workerId=${workerId}&ownerId=${ownerId}`, {
                method: 'PUT',
                headers: { 'Content-Type': 'application/json' }
            });
            return await response.json();
        } catch (error) {
            console.error('Error selecting worker:', error);
            throw error;
        }
    }
}

// Bid Management
class BidAPI {
    static async submitBid(bidData, workerId) {
        try {
            const response = await fetch(`${API_BASE_URL}/bids?workerId=${workerId}`, {
                method: 'POST',
                headers: { 'Content-Type': 'application/json' },
                body: JSON.stringify(bidData)
            });
            return await response.json();
        } catch (error) {
            console.error('Bid submission error:', error);
            throw error;
        }
    }

    static async getBidsByProject(projectId) {
        try {
            const response = await fetch(`${API_BASE_URL}/bids/project/${projectId}`);
            return await response.json();
        } catch (error) {
            console.error('Error fetching project bids:', error);
            throw error;
        }
    }

    static async getBidsByWorker(workerId) {
        try {
            const response = await fetch(`${API_BASE_URL}/bids/worker/${workerId}`);
            return await response.json();
        } catch (error) {
            console.error('Error fetching worker bids:', error);
            throw error;
        }
    }

    static async acceptBid(bidId, ownerId) {
        try {
            const response = await fetch(`${API_BASE_URL}/bids/${bidId}/accept?ownerId=${ownerId}`, {
                method: 'PUT',
                headers: { 'Content-Type': 'application/json' }
            });
            return await response.json();
        } catch (error) {
            console.error('Error accepting bid:', error);
            throw error;
        }
    }

    static async rejectBid(bidId, ownerId) {
        try {
            const response = await fetch(`${API_BASE_URL}/bids/${bidId}/reject?ownerId=${ownerId}`, {
                method: 'PUT',
                headers: { 'Content-Type': 'application/json' }
            });
            return await response.json();
        } catch (error) {
            console.error('Error rejecting bid:', error);
            throw error;
        }
    }
}

// Worker Management
class WorkerAPI {
    static async getAllWorkers() {
        try {
            const response = await fetch(`${API_BASE_URL}/workers`);
            return await response.json();
        } catch (error) {
            console.error('Error fetching workers:', error);
            throw error;
        }
    }

    static async getWorkersByLocation(location) {
        try {
            const response = await fetch(`${API_BASE_URL}/workers/location/${location}`);
            return await response.json();
        } catch (error) {
            console.error('Error fetching workers by location:', error);
            throw error;
        }
    }

    static async getWorkerById(workerId) {
        try {
            const response = await fetch(`${API_BASE_URL}/workers/${workerId}`);
            return await response.json();
        } catch (error) {
            console.error('Error fetching worker:', error);
            throw error;
        }
    }
}

// Rating Management
class RatingAPI {
    static async rateWorker(ratingData, ownerId) {
        try {
            const response = await fetch(`${API_BASE_URL}/ratings?ownerId=${ownerId}`, {
                method: 'POST',
                headers: { 'Content-Type': 'application/json' },
                body: JSON.stringify(ratingData)
            });
            return await response.json();
        } catch (error) {
            console.error('Error submitting rating:', error);
            throw error;
        }
    }

    static async getWorkerRatings(workerId) {
        try {
            const response = await fetch(`${API_BASE_URL}/ratings/worker/${workerId}`);
            return await response.json();
        } catch (error) {
            console.error('Error fetching worker ratings:', error);
            throw error;
        }
    }

    static async getWorkerAverageRating(workerId) {
        try {
            const response = await fetch(`${API_BASE_URL}/ratings/worker/${workerId}/average`);
            return await response.json();
        } catch (error) {
            console.error('Error fetching average rating:', error);
            throw error;
        }
    }
}

// Utility Functions
function showAlert(message, type = 'info') {
    const alertContainer = document.getElementById('alertContainer');
    if (alertContainer) {
        const alertDiv = document.createElement('div');
        alertDiv.className = `alert alert-${type}`;
        alertDiv.textContent = message;
        alertContainer.appendChild(alertDiv);
        
        setTimeout(() => alertDiv.remove(), 5000);
    }
}

function formatCurrency(amount) {
    return new Intl.NumberFormat('en-US', {
        style: 'currency',
        currency: 'USD'
    }).format(amount);
}

function formatDate(dateString) {
    return new Date(dateString).toLocaleDateString('en-US', {
        year: 'numeric',
        month: 'short',
        day: 'numeric'
    });
}

function generateStarRating(rating) {
    let stars = '';
    for (let i = 1; i <= 5; i++) {
        stars += `<span class="star ${i <= rating ? '' : 'empty'}">★</span>`;
    }
    return stars;
}

// Export for use
window.AuthAPI = AuthAPI;
window.ProjectAPI = ProjectAPI;
window.BidAPI = BidAPI;
window.WorkerAPI = WorkerAPI;
window.RatingAPI = RatingAPI;
window.showAlert = showAlert;
window.formatCurrency = formatCurrency;
window.formatDate = formatDate;
window.generateStarRating = generateStarRating;