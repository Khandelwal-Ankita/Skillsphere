document.addEventListener('DOMContentLoaded', async () => {
  const token = localStorage.getItem('token');
  const userId = localStorage.getItem('userId');

  if (!token || !userId) {
    alert('Session expired. Please log in again.');
    window.location.href = '/login.html';
    return;
  }

  const exchangeSelect = document.getElementById('exchange');
  const ratingInput = document.getElementById('rating');
  const commentInput = document.getElementById('comment');

  let exchangeMap = {};

  try {
    const res = await fetch(`/api/exchanges/user/${userId}/summary`, {

      headers: { 'Authorization': 'Bearer ' + token }
    });

    const exchanges = await res.json();
    console.log('Loaded exchanges:', exchanges);

    if (exchanges.length === 0) {
      alert('No completed exchanges found. You must complete an exchange before reviewing.');
      return;
    }

    exchanges.forEach(ex => {
      exchangeMap[ex.exchangeId] = ex;
      const option = document.createElement('option');
      option.value = ex.exchangeId;
      option.textContent = `${ex.skillTitle} with ${ex.providerName}`;
      exchangeSelect.appendChild(option);
    });

  } catch (err) {
    console.error('Error loading exchanges:', err);
    alert('Failed to load exchanges. Please try again.');
  }

  document.getElementById('review-form').addEventListener('submit', async (e) => {
    e.preventDefault();

    const exchangeId = exchangeSelect.value;
    const rating = parseInt(ratingInput.value);
    const comment = commentInput.value;

    const exchange = exchangeMap[exchangeId];
    if (!exchange) {
      alert('Invalid exchange selected.');
      return;
    }

    const payload = {
      exchangeId: exchangeId,
      reviewerId: userId,
      revieweeId: exchange.providerId,
      rating: rating,
      reviewComment: comment
    };

    console.log('Submitting review:', payload);

    try {
      const res = await fetch('/reviews', {
        method: 'POST',
        headers: {
          'Content-Type': 'application/json',
          'Authorization': 'Bearer ' + token
        },
        body: JSON.stringify(payload)
      });

      if (!res.ok) {
        const errorText = await res.text();
        throw new Error(errorText || 'Review submission failed');
      }

      alert('Review submitted successfully!');
      window.location.href = '/dashboard.html';

    } catch (err) {
      console.error('Error submitting review:', err);
      alert(err.message.includes('already submitted')
        ? 'You’ve already reviewed this exchange.'
        : 'Failed to submit review. Please try again.');
    }
  });
});
