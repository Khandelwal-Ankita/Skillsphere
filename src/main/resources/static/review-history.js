document.addEventListener('DOMContentLoaded', () => {
  const token = localStorage.getItem('token');
  const userId = localStorage.getItem('userId');

  if (!token || !userId) {
    alert('Session expired. Please log in again.');
    window.location.href = '/login.html';
    return;
  }

  const reviewList = document.getElementById('review-list');
  const receivedTab = document.getElementById('received-tab');
  const givenTab = document.getElementById('given-tab');

  async function loadReviews(type) {
    reviewList.innerHTML = '<p>Loading reviews...</p>';
    const endpoint = type === 'received' ? `/reviews/received/${userId}` : `/reviews/given/${userId}`;

    try {
      const res = await fetch(endpoint, {
        headers: { 'Authorization': 'Bearer ' + token }
      });
      const reviews = await res.json();

      if (reviews.length === 0) {
        reviewList.innerHTML = `<p>No ${type} reviews found.</p>`;
        return;
      }

      reviewList.innerHTML = reviews.map(r => `
        <div class="review-card">
          <p><strong>${type === 'received' ? 'From' : 'To'}:</strong> ${type === 'received' ? r.reviewerName : r.revieweeName}</p>
          <p><strong>Rating:</strong> ${r.rating} ⭐</p>
          <p><strong>Comment:</strong> ${r.reviewComment}</p>
          <p><em>${new Date(r.timestamp).toLocaleString()}</em></p>
        </div>
      `).join('');

    } catch (err) {
      console.error('Error loading reviews:', err);
      reviewList.innerHTML = `<p>Failed to load ${type} reviews.</p>`;
    }
  }

  receivedTab.addEventListener('click', () => loadReviews('received'));
  givenTab.addEventListener('click', () => loadReviews('given'));

  loadReviews('received'); // default tab
});
