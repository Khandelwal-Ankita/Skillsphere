document.addEventListener('DOMContentLoaded', async () => {
  const token = localStorage.getItem('token');
  const userId = localStorage.getItem('userId');

  if (!token || !userId) {
    alert('Session expired. Please log in again.');
    window.location.href = '/login.html';
    return;
  }

  const skillList = document.getElementById('skill-list');
  const searchInput = document.getElementById('search');
  const categoryFilter = document.getElementById('category-filter');

  let allSkills = [];

  try {

    const res = await fetch('/api/skills', {
      headers: { 'Authorization': 'Bearer ' + token }
    });
    allSkills = await res.json();
    renderSkills(allSkills);


    const catRes = await fetch('/api/categories/summary', {
      headers: { 'Authorization': 'Bearer ' + token }
    });
    const categories = await catRes.json();
    categories.forEach(cat => {
      const opt = document.createElement('option');
      opt.value = cat.categoryName;
      opt.textContent = cat.categoryName;
      categoryFilter.appendChild(opt);
    });

  } catch (err) {
    console.error('Error loading skills or categories:', err);
    alert('Failed to load skills. Please try again.');
  }


  searchInput.addEventListener('input', () => {
    const keyword = searchInput.value.toLowerCase();
    const filtered = allSkills.filter(s =>
      s.skillName.toLowerCase().includes(keyword) ||
      s.description.toLowerCase().includes(keyword)
    );
    renderSkills(filtered);
  });


  categoryFilter.addEventListener('change', () => {
    const selected = categoryFilter.value;
    const filtered = selected
      ? allSkills.filter(s => s.categoryName === selected)
      : allSkills;
    renderSkills(filtered);
  });

  function renderSkills(skills) {
    skillList.innerHTML = '';
    skills.forEach(skill => {
      const li = document.createElement('li');
      li.innerHTML = `
        <strong>${skill.skillName}</strong> - ${skill.description}<br/>
        <em>Category:</em> ${skill.categoryName}<br/>
        <em>Provider:</em> ${skill.providerName}
        <button onclick="requestExchange(${skill.skillId}, ${skill.providerId})">Request</button>
      `;
      skillList.appendChild(li);
    });
  }
});

function requestExchange(skillId, providerId) {
  localStorage.setItem('selectedSkillId', skillId);
  localStorage.setItem('selectedProviderId', providerId);
  window.location.href = '/request.html';
}

function logout() {
  localStorage.clear();
  window.location.href = '/login.html';
}
