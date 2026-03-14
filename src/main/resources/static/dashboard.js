document.addEventListener('DOMContentLoaded', async () => {
  const token = localStorage.getItem('token');
  if (!token) {
    console.warn('No token found, redirecting to login...');
    window.location.href = '/login.html';
    return;
  }

  try {
    // Fetch user info
    console.log('Fetching user info...');
    const userRes = await fetch('/api/users/me', {
      headers: { 'Authorization': 'Bearer ' + token }
    });
    if (!userRes.ok) throw new Error('User fetch failed');
    const user = await userRes.json();
    console.log('User response:', user);

    //  Validate userId
    if (!user.userId) throw new Error('User ID missing in response');
    document.getElementById('user-name').textContent = user.name;

    //  Fetch credit balance
    console.log('Fetching credit balance...');
    const creditRes = await fetch(`/api/credits/user/${user.userId}/balance`, {
      headers: { 'Authorization': 'Bearer ' + token }
    });
    if (!creditRes.ok) throw new Error('Credit fetch failed');
    const credit = await creditRes.json();
    console.log('Credit response:', credit);
    document.getElementById('credit-balance').textContent = credit;

    //  Fetch recent exchanges
    console.log('Fetching recent exchanges...');
    const exchangeRes = await fetch(`/api/exchanges/user/${user.userId}`, {
      headers: { 'Authorization': 'Bearer ' + token }
    });
    if (!exchangeRes.ok) throw new Error('Exchange fetch failed');
    const exchanges = await exchangeRes.json();
    console.log('Exchanges response:', exchanges);

    //  Validate and render exchanges
    const list = document.getElementById('exchange-list');
    if (Array.isArray(exchanges)) {
      exchanges.slice(0, 5).forEach(ex => {
        const li = document.createElement('li');
        li.textContent = `${ex.status} - ${ex.startDate} to ${ex.endDate}`;
        list.appendChild(li);
      });
    } else {
      throw new Error('Exchanges response is not an array');
    }

  } catch (err) {
    console.error('Error loading dashboard:', err);
    document.body.innerHTML = '<h2>Error loading dashboard. Please log in again.</h2>';
  }
});

function logout() {
  localStorage.removeItem('token');
  localStorage.removeItem('userId');
  window.location.href = '/login.html';
}
