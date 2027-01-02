
    let lastKnownNotificationId = window.cakeLightConfig.lastKnownNotificationId;

    function showBanner(message, orderId) {
    const banner = document.getElementById('notification-banner');
    const text = document.getElementById('notification-banner-text');
    const link = document.getElementById('notification-banner-link');
    if (!banner || !text || !link) return;
    text.textContent = message;
    link.href = '#order-' + orderId;
    link.onclick = function() {
    banner.style.display = 'none';
    highlightOrder(orderId);
};
    banner.style.display = 'flex';
    setTimeout(dismissBanner, 6000);
}

    function dismissBanner() {
    const banner = document.getElementById('notification-banner');
    if (banner) banner.style.display = 'none';
}

    function highlightOrder(orderId) {
    const row = document.getElementById('order-' + orderId);
    if (row) {
    row.scrollIntoView({ behavior: 'smooth', block: 'center' });
    row.classList.remove('highlighted-row');
    void row.offsetWidth; // trigger reflow
    row.classList.add('highlighted-row');
}
}

    function updateNotificationsUI(data) {
    if (!data) return;
    const badge = document.getElementById('bell-badge');
    const badgeMobile = document.getElementById('bell-badge-mobile');
    const count = data.unreadCount || 0;

    if (badge) {
    badge.textContent = count;
    badge.style.display = count > 0 ? 'inline-block' : 'none';
}
    if (badgeMobile) {
    badgeMobile.textContent = count;
    badgeMobile.style.display = count > 0 ? 'inline-block' : 'none';
}

    const list = document.getElementById('notifications-list');
    if (list && Array.isArray(data.items)) {
    if (data.items.length === 0) {
    list.innerHTML = '<li class="notifications-empty">No notifications yet.</li>';
} else {
    let html = '';
    for (const item of data.items) {
    const unreadClass = item.read ? '' : 'unread';
    html += '<li class="notifications-item" id="notif-item-' + item.id + '">' +
    '<a class="notifications-link ' + unreadClass + '" href="/orders/notifications/' + item.id + '/open">' +
    '<div>' + escapeHtml(item.message) + '</div>' +
    '<div class="notifications-meta">' +
    '<span>' + escapeHtml(item.event) + '</span>' +
    '<span>' + escapeHtml(item.timeAgo) + '</span>' +
    '</div></a></li>';
}
    list.innerHTML = html;

    // Check if there are brand new notifications to show banner
    const latest = data.items[0];
    if (latest && latest.id > lastKnownNotificationId && !latest.read) {
    showBanner(latest.message, latest.orderId);
    lastKnownNotificationId = latest.id;
} else if (latest && latest.id > lastKnownNotificationId) {
    lastKnownNotificationId = latest.id;
}
}
}
}

    function escapeHtml(str) {
    if (!str) return '';
    const div = document.createElement('div');
    div.textContent = str;
    return div.innerHTML;
}

    function fetchNotifications() {
    fetch('/orders/notifications', { credentials: 'same-origin' })
        .then(res => res.ok ? res.json() : null)
        .then(data => updateNotificationsUI(data))
        .catch(() => {});
}

    function markAllNotificationsRead() {
    const csrfInput = document.querySelector('input[name="_csrf"]');
    const csrfToken = csrfInput ? csrfInput.value : '';
    const csrfParam = csrfInput ? csrfInput.name : '_csrf';
    const headers = { 'Content-Type': 'application/x-www-form-urlencoded' };
    let body = '';

    if (csrfToken) {
    body = encodeURIComponent(csrfParam) + '=' + encodeURIComponent(csrfToken);
}
    fetch('/orders/notifications/mark-all-read', {
    method: 'POST',
    headers: headers,
    body: body,
    credentials: 'same-origin'
}).then(() => fetchNotifications());
}

    // Check URL for order highlight hash or param
    document.addEventListener('DOMContentLoaded', function() {
    const urlParams = new URLSearchParams(window.location.search);
    const highlightId = urlParams.get('highlight');
    if (highlightId) {
    highlightOrder(highlightId);
} else if (window.location.hash.startsWith('#order-')) {
    const id = window.location.hash.replace('#order-', '');
    highlightOrder(id);
}
    // Start polling every 6 seconds
    setInterval(fetchNotifications, 6000);
});
