const applications = [
  { company: 'Demo Tech', role: 'Java Developer', location: 'Bengaluru', status: 'Interview', appliedDate: '2026-12-18', interviewDate: '2026-12-28' },
  { company: 'CloudNine', role: 'Software Engineer', location: 'Remote', status: 'Assessment', appliedDate: '2026-12-19', interviewDate: '' },
  { company: 'DataWorks', role: 'Associate Developer', location: 'Hyderabad', status: 'Applied', appliedDate: '2026-12-20', interviewDate: '' }
];

const list = document.querySelector('#applications');
const stats = document.querySelector('#stats');
const search = document.querySelector('#search');
const filter = document.querySelector('#statusFilter');

function render() {
  const query = search.value.toLowerCase();
  const visible = applications.filter(item =>
    (!filter.value || item.status === filter.value) &&
    (`${item.company} ${item.role}`.toLowerCase().includes(query)));
  stats.innerHTML = `<div class="card"><h2>${applications.length}</h2><p>Total applications</p></div>
    <div class="card"><h2>${applications.filter(a => a.status === 'Interview').length}</h2><p>Interviews</p></div>
    <div class="card"><h2>${applications.filter(a => a.status === 'Offer').length}</h2><p>Offers</p></div>`;
  list.innerHTML = visible.map(item => `<article class="card">
    <span class="badge">${item.status}</span><h3>${item.company}</h3>
    <p>${item.role} · ${item.location}</p><p>Applied: ${item.appliedDate}</p>
    ${item.interviewDate ? `<p>Interview: ${item.interviewDate}</p>` : ''}</article>`).join('');
}
search.addEventListener('input', render);
filter.addEventListener('change', render);
render();
