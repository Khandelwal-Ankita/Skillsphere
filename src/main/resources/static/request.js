document.addEventListener('DOMContentLoaded', async () => {
  const token = localStorage.getItem('token');
  const userId = localStorage.getItem('userId');

  console.log('Token:', token);
  console.log('User ID:', userId);

  if (!token || !userId) {
    alert('Session expired. Please log in again.');
    window.location.href = '/login.html';
    return;
  }

  const skillSelect = document.getElementById('skill');
  const providerSelect = document.getElementById('provider');
  const previewDiv = document.getElementById('request-preview');
  let requestMap = {};

  try {
    const skillRes = await fetch(`/api/requests/user/${userId}`, {
      headers: { 'Authorization': 'Bearer ' + token }
    });

    const requests = await skillRes.json();
    console.log('Loaded requests:', requests);

    if (requests.length === 0) {
      alert('No requests found. Please create one first.');
    }

    requests.forEach(req => {
      requestMap[req.requestId] = req;
      const option = document.createElement('option');
      option.value = req.requestId;
      option.textContent = `${req.title} (Requested by you)`;
      option.title = req.description;
      skillSelect.appendChild(option);
    });

    skillSelect.addEventListener('change', () => {
      const selected = requestMap[skillSelect.value];
      if (!selected) return;

      const skills = selected.skillNames?.join(', ') || '—';
      previewDiv.innerHTML = `
        <strong>${selected.title}</strong><br/>
        <em>${selected.description}</em><br/>
        <span><strong>Skills:</strong> ${skills}</span>
      `;
    });

    const providerRes = await fetch('/api/users/providers', {
      headers: { 'Authorization': 'Bearer ' + token }
    });

    const providers = await providerRes.json();
    console.log('Loaded providers:', providers);

    providers.forEach(user => {
      const option = document.createElement('option');
      option.value = user.userId;
      option.textContent = user.name;
      providerSelect.appendChild(option);
    });

  } catch (err) {
    console.error('Error loading form:', err);
    alert('Failed to load data. Please try again.');
  }

  document.getElementById('request-form').addEventListener('submit', async (e) => {
    e.preventDefault();

    const payload = {
      requestId: skillSelect.value,
      providerId: providerSelect.value,
      receiverId: userId,
      startDate: document.getElementById('start').value,
      endDate: document.getElementById('end').value
    };

    console.log('Submitting payload:', payload);

    try {
      const res = await fetch('/api/exchanges', {
        method: 'POST',
        headers: {
          'Content-Type': 'application/json',
          'Authorization': 'Bearer ' + token
        },
        body: JSON.stringify(payload)
      });

      if (!res.ok) throw new Error('Request failed');
      alert('Exchange request submitted!');
      window.location.href = '/dashboard.html';

    } catch (err) {
      console.error('Error submitting request:', err);
      alert('Failed to submit request. Please try again.');
    }
  });
});
