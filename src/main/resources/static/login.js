document.getElementById('login-form').addEventListener('submit', async function (e) {
  e.preventDefault();

  const email = document.getElementById('email').value.trim();
  const password = document.getElementById('password').value.trim();

  try {
    const response = await fetch('/auth/login', {
      method: 'POST',
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify({ email, password })
    });

    const result = await response.json();
    console.log('Login response:', result);

    if (response.ok && result.token && result.userId) {

      localStorage.setItem('token', result.token);
      localStorage.setItem('userId', result.userId);

      console.log('Stored token:', localStorage.getItem('token'));
      console.log('Stored userId:', localStorage.getItem('userId'));

      document.getElementById('message').style.color = 'green';
      document.getElementById('message').textContent = result.message || 'Login successful';


      setTimeout(() => window.location.href = '/dashboard.html', 1000);
    } else {
      document.getElementById('message').style.color = 'red';
      document.getElementById('message').textContent = result.message || 'Login failed';
    }
  } catch (err) {
    console.error('Login error:', err);
    document.getElementById('message').style.color = 'red';
    document.getElementById('message').textContent = 'Something went wrong. Please try again.';
  }
});
