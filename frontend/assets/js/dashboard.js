// ============================================
// AgriLink - Dashboard Shared JavaScript
// ============================================

// Sidebar toggle for mobile
function toggleSidebar() {
  const sidebar = document.getElementById('sidebar');
  const overlay = document.getElementById('sidebarOverlay');
  if (sidebar) sidebar.classList.toggle('open');
  if (overlay) overlay.classList.toggle('show');
}

// Active sidebar link
function setActiveSidebarLink(sectionName) {
  document.querySelectorAll('.sidebar-link').forEach(link => {
    link.classList.remove('active');
    if (link.getAttribute('onclick') && link.getAttribute('onclick').includes(sectionName)) {
      link.classList.add('active');
    }
  });
}

// Animate counter
function animateCounter(elementId, target, prefix = '', suffix = '') {
  const el = document.getElementById(elementId);
  if (!el) return;
  const duration = 1000;
  const start = 0;
  const increment = target / (duration / 16);
  let current = start;

  const timer = setInterval(() => {
    current += increment;
    if (current >= target) {
      current = target;
      clearInterval(timer);
    }
    el.textContent = prefix + Math.floor(current).toLocaleString('en-IN') + suffix;
  }, 16);
}

// Format file size
function formatFileSize(bytes) {
  if (bytes < 1024) return bytes + ' B';
  if (bytes < 1024 * 1024) return (bytes / 1024).toFixed(1) + ' KB';
  return (bytes / (1024 * 1024)).toFixed(1) + ' MB';
}

// Confirm dialog
function confirmAction(message, callback) {
  if (confirm(message)) callback();
}

// Pagination helper
function renderPagination(containerId, currentPage, totalPages, onPageChange) {
  const container = document.getElementById(containerId);
  if (!container || totalPages <= 1) return;

  let html = '<nav><ul class="pagination justify-content-center">';
  html += `<li class="page-item ${currentPage === 0 ? 'disabled' : ''}">
    <a class="page-link" href="#" onclick="${onPageChange}(${currentPage - 1})">‹</a></li>`;

  for (let i = 0; i < totalPages; i++) {
    if (i === 0 || i === totalPages - 1 || Math.abs(i - currentPage) <= 2) {
      html += `<li class="page-item ${i === currentPage ? 'active' : ''}">
        <a class="page-link" href="#" onclick="${onPageChange}(${i})">${i + 1}</a></li>`;
    } else if (Math.abs(i - currentPage) === 3) {
      html += '<li class="page-item disabled"><span class="page-link">...</span></li>';
    }
  }

  html += `<li class="page-item ${currentPage === totalPages - 1 ? 'disabled' : ''}">
    <a class="page-link" href="#" onclick="${onPageChange}(${currentPage + 1})">›</a></li>`;
  html += '</ul></nav>';
  container.innerHTML = html;
}
