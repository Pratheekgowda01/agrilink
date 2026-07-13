// ============================================
// AgriLink - Charts JavaScript (Chart.js)
// ============================================

const CHART_COLORS = {
  green: '#1a6b3c',
  lightGreen: '#2d9e5f',
  accent: '#4caf50',
  accentLight: '#81c784',
  emerald: '#00c853',
  blue: '#2196f3',
  orange: '#ff9800',
  red: '#f44336',
  purple: '#9c27b0',
  teal: '#009688'
};

const PALETTE = [
  '#1a6b3c', '#2d9e5f', '#4caf50', '#81c784', '#00c853',
  '#009688', '#2196f3', '#ff9800', '#9c27b0', '#f44336'
];

// Default Chart.js global settings
Chart.defaults.font.family = "'Segoe UI', system-ui, sans-serif";
Chart.defaults.color = '#6b7c6e';

function renderRevenueChart(canvasId, labels, data) {
  const ctx = document.getElementById(canvasId);
  if (!ctx) return;

  // Destroy existing chart
  const existing = Chart.getChart(ctx);
  if (existing) existing.destroy();

  new Chart(ctx, {
    type: 'bar',
    data: {
      labels,
      datasets: [{
        label: 'Revenue (₹)',
        data,
        backgroundColor: 'rgba(26, 107, 60, 0.15)',
        borderColor: CHART_COLORS.green,
        borderWidth: 2,
        borderRadius: 6,
        borderSkipped: false,
        fill: true
      }, {
        label: 'Trend',
        data,
        type: 'line',
        borderColor: CHART_COLORS.accent,
        borderWidth: 2,
        pointBackgroundColor: CHART_COLORS.accent,
        pointRadius: 4,
        tension: 0.4,
        fill: false
      }]
    },
    options: {
      responsive: true,
      interaction: { mode: 'index', intersect: false },
      plugins: {
        legend: { display: false },
        tooltip: {
          backgroundColor: 'white',
          titleColor: '#1a2e1f',
          bodyColor: '#6b7c6e',
          borderColor: '#d4e8d9',
          borderWidth: 1,
          padding: 12,
          callbacks: {
            label: ctx => `Revenue: ₹${ctx.raw.toLocaleString('en-IN')}`
          }
        }
      },
      scales: {
        x: { grid: { display: false }, ticks: { font: { size: 11 } } },
        y: {
          grid: { color: 'rgba(0,0,0,0.05)' },
          ticks: {
            callback: val => '₹' + (val >= 1000 ? (val/1000).toFixed(0) + 'K' : val)
          }
        }
      }
    }
  });
}

function renderDoughnutChart(canvasId, labels, data) {
  const ctx = document.getElementById(canvasId);
  if (!ctx) return;

  const existing = Chart.getChart(ctx);
  if (existing) existing.destroy();

  new Chart(ctx, {
    type: 'doughnut',
    data: {
      labels,
      datasets: [{
        data,
        backgroundColor: PALETTE,
        borderWidth: 2,
        borderColor: 'white',
        hoverOffset: 8
      }]
    },
    options: {
      responsive: true,
      cutout: '65%',
      plugins: {
        legend: {
          position: 'bottom',
          labels: { padding: 12, font: { size: 11 }, usePointStyle: true }
        },
        tooltip: {
          backgroundColor: 'white',
          titleColor: '#1a2e1f',
          bodyColor: '#6b7c6e',
          borderColor: '#d4e8d9',
          borderWidth: 1,
          padding: 10
        }
      }
    }
  });
}

function renderLineChart(canvasId, labels, datasets) {
  const ctx = document.getElementById(canvasId);
  if (!ctx) return;

  const existing = Chart.getChart(ctx);
  if (existing) existing.destroy();

  new Chart(ctx, {
    type: 'line',
    data: {
      labels,
      datasets: datasets.map((d, i) => ({
        label: d.label,
        data: d.data,
        borderColor: PALETTE[i],
        backgroundColor: PALETTE[i] + '20',
        borderWidth: 2,
        pointRadius: 4,
        tension: 0.4,
        fill: true
      }))
    },
    options: {
      responsive: true,
      interaction: { mode: 'index', intersect: false },
      plugins: {
        legend: { position: 'top', labels: { usePointStyle: true } },
        tooltip: {
          backgroundColor: 'white',
          titleColor: '#1a2e1f',
          bodyColor: '#6b7c6e',
          borderColor: '#d4e8d9',
          borderWidth: 1,
          padding: 12
        }
      },
      scales: {
        x: { grid: { display: false } },
        y: { grid: { color: 'rgba(0,0,0,0.05)' } }
      }
    }
  });
}

function renderBarChart(canvasId, labels, data, label = 'Value') {
  const ctx = document.getElementById(canvasId);
  if (!ctx) return;

  const existing = Chart.getChart(ctx);
  if (existing) existing.destroy();

  new Chart(ctx, {
    type: 'bar',
    data: {
      labels,
      datasets: [{
        label,
        data,
        backgroundColor: PALETTE,
        borderRadius: 6,
        borderSkipped: false
      }]
    },
    options: {
      responsive: true,
      plugins: {
        legend: { display: false },
        tooltip: {
          backgroundColor: 'white',
          titleColor: '#1a2e1f',
          bodyColor: '#6b7c6e',
          borderColor: '#d4e8d9',
          borderWidth: 1,
          padding: 10
        }
      },
      scales: {
        x: { grid: { display: false } },
        y: { grid: { color: 'rgba(0,0,0,0.05)' } }
      }
    }
  });
}

function renderPieChart(canvasId, labels, data) {
  const ctx = document.getElementById(canvasId);
  if (!ctx) return;

  const existing = Chart.getChart(ctx);
  if (existing) existing.destroy();

  new Chart(ctx, {
    type: 'pie',
    data: {
      labels,
      datasets: [{
        data,
        backgroundColor: PALETTE,
        borderWidth: 2,
        borderColor: 'white',
        hoverOffset: 8
      }]
    },
    options: {
      responsive: true,
      plugins: {
        legend: {
          position: 'bottom',
          labels: { padding: 12, font: { size: 11 }, usePointStyle: true }
        }
      }
    }
  });
}
