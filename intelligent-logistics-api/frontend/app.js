const API_BASE = 'http://localhost:8080';

async function createOrder() {
    const customerName = document.getElementById('customerName').value;
    const weight = parseFloat(document.getElementById('weight').value);
    const destination = document.getElementById('destination').value;
    const shippingType = document.getElementById('shippingType').value;

    const outputBox = document.getElementById('orderResult');

    // 1) POST order
    const response = await fetch(`${API_BASE}/orders`, {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify({ customerName, weight, destination, shippingType })
    });

    const data = await response.json();

    // Δείξε άμεσα το PENDING (ή ό,τι επέστρεψε)
    outputBox.innerText =
        `Status: ${response.status}\n` + JSON.stringify(data, null, 2);

    // 2) Πάρε το id από την απάντηση
    const id = data.id;
    if (!id) return;

    // 3) Μετά από 3.5s, κάνε GET /orders/{id} και ανανέωσε το κουτί
    setTimeout(async () => {
        try {
            const res = await fetch(`${API_BASE}/orders/${id}`);
            const updated = await res.json();

            outputBox.innerText =
                `Status: ${res.status}\n` + JSON.stringify(updated, null, 2);
        } catch (err) {
            outputBox.innerText += `\n\nError refreshing status: ${err}`;
        }
    }, 3500);
}

async function initVehicles() {
    const response = await fetch(`${API_BASE}/vehicles/init`, { method: 'POST' });
    document.getElementById('vehiclesResult').innerText =
        `Status: ${response.status} (Fleet initialized)`;
}

async function loadAnalytics() {
    const response = await fetch(`${API_BASE}/analytics`);
    const data = await response.json();
    document.getElementById('analyticsResult').innerText =
        `Status: ${response.status}\n` + JSON.stringify(data, null, 2);
}
