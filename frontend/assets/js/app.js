// ============================================
// AgriLink - Core Application JavaScript
// ============================================

const API_BASE = 'http://localhost:8080/api';

// ===== AUTH HELPERS =====
function getToken() { return localStorage.getItem('agrilink_token'); }
function getUser() {
  const u = localStorage.getItem('agrilink_user');
  return u ? JSON.parse(u) : null;
}
function isLoggedIn() { return !!getToken(); }
function getRole() { return localStorage.getItem('agrilink_role'); }

function saveAuth(data) {
  localStorage.setItem('agrilink_token', data.token);
  localStorage.setItem('agrilink_role', data.role);
  localStorage.setItem('agrilink_user', JSON.stringify({
    id: data.userId, email: data.email, fullName: data.fullName, role: data.role
  }));
}

// ===== PATH HELPER =====
// Detects whether the current page is inside the pages/ subdirectory
function inPagesDir() {
  return window.location.pathname.includes('/pages/');
}
function pageUrl(name) {
  return inPagesDir() ? name : 'pages/' + name;
}

function logout() {
  localStorage.removeItem('agrilink_token');
  localStorage.removeItem('agrilink_role');
  localStorage.removeItem('agrilink_user');
  window.location.href = pageUrl('login.html');
}

// ===== API HELPER =====
async function apiCall(endpoint, method = 'GET', body = null, isFormData = false) {
  const headers = {};
  if (!isFormData) headers['Content-Type'] = 'application/json';
  if (getToken()) headers['Authorization'] = `Bearer ${getToken()}`;

  const options = { method, headers };
  if (body) options.body = isFormData ? body : JSON.stringify(body);

  try {
    const res = await fetch(`${API_BASE}${endpoint}`, options);
    if (res.status === 401) { logout(); return null; }
    // Handle non-JSON responses gracefully
    const text = await res.text();
    if (!text) return { success: false, message: 'Empty response' };
    try { return JSON.parse(text); }
    catch { return { success: false, message: text.substring(0, 200) }; }
  } catch (e) {
    console.error('API call failed:', endpoint, e.message);
    return { success: false, message: 'Network error. Check your connection.' };
  }
}

// ===== TOAST NOTIFICATIONS =====
function showToast(message, type = 'success') {
  let container = document.getElementById('toastContainer');
  if (!container) {
    container = document.createElement('div');
    container.id = 'toastContainer';
    container.className = 'toast-container-agri';
    document.body.appendChild(container);
  }

  const icons = { success: '✅', error: '❌', warning: '⚠️', info: 'ℹ️' };
  const toast = document.createElement('div');
  toast.className = `toast-agri ${type !== 'success' ? type : ''}`;
  toast.innerHTML = `<span>${icons[type] || '✅'}</span><span>${message}</span>`;
  container.appendChild(toast);

  setTimeout(() => {
    toast.style.animation = 'slideInRight 0.3s ease reverse';
    setTimeout(() => toast.remove(), 300);
  }, 3500);
}

// ===== CART =====
async function addToCart(productId, quantity = 1) {
  if (!isLoggedIn()) {
    showToast('Please login to add items to cart', 'warning');
    window.location.href = pageUrl('login.html');
    return;
  }
  if (getRole() !== 'BUYER') {
    showToast('Only buyers can add to cart', 'warning');
    return;
  }
  const data = await apiCall('/buyer/cart/add', 'POST', { productId, quantity });
  if (data && data.success) {
    showToast('Added to cart!');
    updateCartCount();
  } else {
    showToast(data?.message || 'Failed to add to cart', 'error');
  }
}

async function updateCartCount() {
  if (!isLoggedIn() || getRole() !== 'BUYER') return;
  const data = await apiCall('/buyer/cart');
  if (data && data.success) {
    const count = data.data.length;
    document.querySelectorAll('.cart-count').forEach(el => {
      el.textContent = count;
      el.style.display = count > 0 ? 'inline' : 'none';
    });
  }
}

async function toggleWishlist(productId, btn) {
  if (!isLoggedIn()) {
    showToast('Please login to use wishlist', 'warning');
    window.location.href = pageUrl('login.html');
    return;
  }
  if (getRole() !== 'BUYER') {
    showToast('Only buyers can use wishlist', 'warning');
    return;
  }
  const data = await apiCall(`/buyer/cart/wishlist/add/${productId}`, 'POST');
  if (data && data.success) {
    showToast('Added to wishlist!');
    if (btn) btn.style.color = 'red';
  } else {
    showToast(data?.message || 'Failed to add to wishlist', 'error');
  }
}

// ===== NAVBAR AUTH STATE =====
function updateNavbar() {
  const navActions = document.getElementById('navActions');
  if (!navActions) return;

  if (isLoggedIn()) {
    const user = getUser();
    const role = getRole();
    let dashLink = pageUrl('buyer-dashboard.html');
    if (role === 'FARMER') dashLink = pageUrl('farmer-dashboard.html');
    if (role === 'ADMIN') dashLink = pageUrl('admin-dashboard.html');

    navActions.innerHTML = `
      ${role === 'BUYER' ? `
      <a href="${pageUrl('buyer-dashboard.html')}" class="nav-link position-relative" style="font-size:1.3rem" title="Cart">
        🛒
        <span class="cart-count badge bg-danger rounded-pill position-absolute" style="top:-5px;right:-5px;font-size:0.65rem;display:none">0</span>
      </a>` : ''}
      <a href="${dashLink}" class="btn-outline-green" style="padding:0.4rem 1rem">Dashboard</a>
      <div class="dropdown">
        <button class="btn-primary-green dropdown-toggle" data-bs-toggle="dropdown" style="padding:0.4rem 1rem">
          ${user?.fullName?.split(' ')[0] || 'Account'}
        </button>
        <ul class="dropdown-menu dropdown-menu-end shadow border-0 rounded-3 mt-1">
          <li class="px-3 py-2 border-bottom">
            <div class="fw-bold" style="font-size:0.9rem">${user?.fullName || ''}</div>
            <div style="font-size:0.75rem;color:var(--text-muted)">${user?.email || ''}</div>
          </li>
          <li><a class="dropdown-item py-2" href="${dashLink}"><i class="fas fa-tachometer-alt me-2 text-success"></i>Dashboard</a></li>
          <li><a class="dropdown-item py-2" href="${pageUrl('profile.html')}"><i class="fas fa-user me-2 text-primary"></i>My Profile</a></li>
          ${role === 'BUYER' ? `<li><a class="dropdown-item py-2" href="${pageUrl('orders.html')}"><i class="fas fa-box me-2 text-warning"></i>My Orders</a></li>` : ''}
          <li><hr class="dropdown-divider my-1"></li>
          <li><a class="dropdown-item py-2 text-danger" href="#" onclick="logout()"><i class="fas fa-sign-out-alt me-2"></i>Logout</a></li>
        </ul>
      </div>`;
    if (role === 'BUYER') updateCartCount();
  }
}

// ===== FORMAT HELPERS =====
function formatCurrency(amount) {
  return '₹' + parseFloat(amount).toLocaleString('en-IN', { minimumFractionDigits: 2 });
}

function formatDate(dateStr) {
  return new Date(dateStr).toLocaleDateString('en-IN', {
    day: '2-digit', month: 'short', year: 'numeric'
  });
}

function formatDateTime(dateStr) {
  return new Date(dateStr).toLocaleString('en-IN', {
    day: '2-digit', month: 'short', year: 'numeric',
    hour: '2-digit', minute: '2-digit'
  });
}

function getCategoryEmoji(cat) {
  const map = {
    FRUIT: '🍎', VEGETABLE: '🥦', GRAIN: '🌾', SEED: '🌱',
    ORGANIC: '🌿', DAIRY: '🥛', SPICE: '🌶️', OTHER: '📦'
  };
  return map[cat] || '📦';
}

function getStatusBadge(status) {
  const map = {
    PENDING: 'status-pending', ACTIVE: 'status-active', APPROVED: 'status-approved',
    DELIVERED: 'status-delivered', CANCELLED: 'status-cancelled',
    IN_TRANSIT: 'status-in-transit', SUSPENDED: 'status-suspended',
    REJECTED: 'status-rejected', ACCEPTED: 'status-approved'
  };
  return `<span class="status-badge ${map[status] || ''}">${status.replace('_', ' ')}</span>`;
}

function resolveBackendImageUrl(url) {
  if (!url) return '';
  if (/^https?:\/\//.test(url)) return url;           // already absolute (Pexels, Unsplash, etc.)
  if (url.startsWith('/uploads/')) return `http://localhost:8080${url}`;  // local upload
  return '';
}

// ===== REDIRECT GUARDS =====

function requireAuth(allowedRole) {
  if (!isLoggedIn()) {
    window.location.href = pageUrl('login.html');
    return false;
  }
  if (allowedRole && getRole() !== allowedRole) {
    showToast('Access denied', 'error');
    window.location.href = pageUrl('index.html');
    return false;
  }
  return true;
}

// ===== INIT =====
document.addEventListener('DOMContentLoaded', () => {
  updateNavbar();
});
