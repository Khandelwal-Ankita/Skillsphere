document.addEventListener('DOMContentLoaded', async () => {
    const token = localStorage.getItem('token');
    const userId = localStorage.getItem('userId');

    if (!token || !userId) {
      alert('Session expired. Please log in again.');
      window.location.href = '/login.html';
      return;
    }

    const creditList = document.getElementById('credit-list');

    try {
      const res = await fetch(`/api/credits/user/${userId}/history`, {
        headers: { 'Authorization': 'Bearer ' + token }
      });

      if (!res.ok) throw new Error('Failed to fetch credit history');

      const transactions = await res.json();
      console.log('Credit transactions:', transactions); // ✅ Debug log

      transactions.forEach(tx => {
        const li = document.createElement('li');
        const label = tx.type === 'EARN' ? 'Earned' : tx.type === 'SPEND' ? 'Spent' : 'Adjusted';
        const exchangeInfo = tx.exchange?.exchangeId ? `Exchange #${tx.exchange.exchangeId}` : '—';
        const exchangeStatus = tx.exchange?.status || '—';
        const exchangeStart = tx.exchange?.startDate || '—';
        const timestamp = tx.timestamp ? new Date(tx.timestamp).toLocaleString() : '—';

        li.innerHTML = `
          <strong>${label}:</strong> ${tx.amount} credits<br/>
          <em>Exchange:</em> ${exchangeInfo}<br/>
          <em>Status:</em> ${exchangeStatus}<br/>
          <em>Start Date:</em> ${exchangeStart}<br/>
          <em>Type:</em> ${tx.type}<br/>
          <em>Timestamp:</em> ${timestamp}
        `;
        creditList.appendChild(li);
      });
    } catch (err) {
      console.error('Error loading credit history:', err);
      alert('Unable to load credit history.');
    }
  });

  function logout() {
    localStorage.clear();
    window.location.href = '/login.html';
  }
