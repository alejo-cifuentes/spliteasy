let currentGroupId = 1; // por defecto el seed crea el grupo 1

async function createGroup(){
  const name = document.getElementById('g-name').value.trim();
  const currency = document.getElementById('g-currency').value.trim() || 'COP';
  if(!name) return alert('Nombre requerido');
  const res = await fetch('/api/groups', {method:'POST', headers:{'Content-Type':'application/json'}, body:JSON.stringify({name, currency})});
  if(!res.ok){ return alert('Error creando grupo'); }
  await loadGroups();
}

async function loadGroups(){
  const res = await fetch('/api/groups'); const data = await res.json();
  const div = document.getElementById('groups');
  if(!Array.isArray(data) || data.length===0){ div.innerHTML = '<em>Sin grupos</em>'; return; }
  div.innerHTML = data.map(g => `<div class="grp ${g.id===currentGroupId?'active':''}">
    <strong>#${g.id} ${escapeHtml(g.name)}</strong> (${g.currency})
    <button onclick="setGroup(${g.id})">Usar</button>
  </div>`).join('');
  if(!data.find(g=>g.id===currentGroupId)){ currentGroupId = data[0].id; }
  await listMembers(); await refreshMemberCombos();
}

function setGroup(id){ currentGroupId = id; loadGroups(); }

function escapeHtml(s){ return s?.replace(/[&<>"']/g, ch => ({'&':'&amp;','<':'&lt;','>':'&gt;','"':'&quot;',"'":'&#039;'}[ch])) ?? ''; }

async function addMember(){
  const name = document.getElementById('m-name').value.trim();
  const email = document.getElementById('m-email').value.trim();
  if(!name || !email){ return alert('Nombre y email requeridos'); }
  const body = {members:[{name,email}]};
  const res = await fetch(`/api/groups/${currentGroupId}/members`, {method:'POST', headers:{'Content-Type':'application/json'}, body:JSON.stringify(body)});
  if(!res.ok){ return alert('Error agregando miembro'); }
  document.getElementById('m-name').value=''; document.getElementById('m-email').value='';
  await listMembers(); await refreshMemberCombos();
}

async function listMembers(){
  const res = await fetch(`/api/groups/${currentGroupId}/members`); const data = await res.json();
  const div = document.getElementById('members');
  if(!Array.isArray(data)||data.length===0){ div.innerHTML='<em>Sin miembros</em>'; return; }
  div.innerHTML = `<table><thead><tr><th>ID</th><th>Nombre</th><th>Email</th></tr></thead>
    <tbody>${data.map(m=>`<tr><td>${m.id}</td><td>${escapeHtml(m.name)}</td><td>${escapeHtml(m.email)}</td></tr>`).join('')}</tbody></table>`;
  window._members = data;
  await refreshMemberCombos();
}

async function refreshMemberCombos(){
  const ms = window._members || [];
  const paidBy = document.getElementById('e-paidby'); const pf = document.getElementById('p-from'); const pt = document.getElementById('p-to');
  paidBy.innerHTML = ms.map(m=>`<option value="${m.id}">${escapeHtml(m.name)}</option>`).join('');
  pf.innerHTML = ms.map(m=>`<option value="${m.id}">${escapeHtml(m.name)}</option>`).join('');
  pt.innerHTML = ms.map(m=>`<option value="${m.id}">${escapeHtml(m.name)}</option>`).join('');
}

async function addExpense(){
  const description = document.getElementById('e-desc').value.trim();
  const amount = Number(document.getElementById('e-amount').value);
  const paidByMemberId = Number(document.getElementById('e-paidby').value);
  const strategy = document.getElementById('e-strategy').value;
  let params = {};
  const raw = document.getElementById('e-params').value.trim();
  if(raw){ try{ params = JSON.parse(raw); }catch(e){ return alert('Params JSON inválido'); } }
  if(!description || !amount){ return alert('Descripción y monto requeridos'); }
  const res = await fetch(`/api/groups/${currentGroupId}/expenses`, {method:'POST', headers:{'Content-Type':'application/json'}, body:JSON.stringify({description, amount, paidByMemberId, strategy, params})});
  if(!res.ok){ const e = await res.json().catch(()=>({})); return alert('Error registrando: '+JSON.stringify(e)); }
  document.getElementById('e-desc').value=''; document.getElementById('e-amount').value=''; document.getElementById('e-params').value='';
  await listExpenses(); await loadBalance();
}

async function listExpenses(){
  const res = await fetch(`/api/groups/${currentGroupId}/expenses`); const data = await res.json();
  const div = document.getElementById('expenses');
  if(!Array.isArray(data)||data.length===0){ div.innerHTML='<em>Sin gastos</em>'; return; }
  div.innerHTML = `<table><thead><tr><th>ID</th><th>Desc</th><th>Monto</th><th>Pagó</th><th>Estrategia</th></tr></thead>
    <tbody>${data.map(e=>`<tr><td>${e.id}</td><td>${escapeHtml(e.description)}</td><td>${e.amount}</td><td>${e.paidByMemberId}</td><td>${e.strategy}</td></tr>`).join('')}</tbody></table>`;
}

async function loadBalance(){
  const res = await fetch(`/api/groups/${currentGroupId}/expenses/balance`); const data = await res.json();
  const div = document.getElementById('balance');
  if(!Array.isArray(data)||data.length===0){ div.innerHTML='<em>Sin datos</em>'; return; }
  div.innerHTML = `<table><thead><tr><th>Miembro</th><th>Pagado</th><th>Debe</th><th>Neto</th></tr></thead>
    <tbody>${data.map(b=>`<tr><td>${escapeHtml(b.name)}</td><td>${b.paid}</td><td>${b.owes}</td><td class="${Number(b.net)>=0?'pos':'neg'}">${b.net}</td></tr>`).join('')}</tbody></table>`;
}

async function createPayment(){
  const fromMemberId = Number(document.getElementById('p-from').value);
  const toMemberId = Number(document.getElementById('p-to').value);
  const amount = Number(document.getElementById('p-amount').value);
  const provider = document.getElementById('p-provider').value;
  if(!fromMemberId || !toMemberId || !amount){ return alert('Completa los datos del pago'); }
  const res = await fetch(`/api/groups/${currentGroupId}/payments`, {method:'POST', headers:{'Content-Type':'application/json'}, body:JSON.stringify({fromMemberId,toMemberId,amount,provider})});
  if(!res.ok){ return alert('Error solicitando pago'); }
  await listPayments();
}

async function listPayments(){
  const res = await fetch(`/api/groups/${currentGroupId}/payments`); const data = await res.json();
  const div = document.getElementById('payments');
  if(!Array.isArray(data)||data.length===0){ div.innerHTML='<em>Sin pagos</em>'; return; }
  div.innerHTML = `<table><thead><tr><th>ID</th><th>De</th><th>Para</th><th>Monto</th><th>Provider</th><th>Link</th><th>Status</th><th>Acción</th></tr></thead>
    <tbody>${data.map(p=>`<tr>
      <td>${p.id}</td><td>${p.fromMemberId}</td><td>${p.toMemberId}</td><td>${p.amount}</td>
      <td>${p.provider}</td><td>${p.link?`<a href="${p.link}" target="_blank">Abrir</a>`:''}</td><td>${p.status}</td>
      <td>${p.status!=='COMPLETED'?`<button onclick="completePayment(${p.id})">Completar</button>`:''}</td>
    </tr>`).join('')}</tbody></table>`;
}

async function completePayment(id){
  const res = await fetch(`/api/groups/${currentGroupId}/payments/${id}/complete`, {method:'POST'});
  if(!res.ok){ return alert('Error completando pago'); }
  await listPayments(); await listNotifications();
}

async function downloadCsv(){
  window.open(`/api/groups/${currentGroupId}/report/csv`, '_blank');
}

async function listNotifications(){
  const res = await fetch(`/api/groups/${currentGroupId}/notifications`); const data = await res.json();
  const div = document.getElementById('notifications');
  if(!Array.isArray(data)||data.length===0){ div.innerHTML='<em>Sin notificaciones</em>'; return; }
  div.innerHTML = `<ul class="notif">${data.map(n=>`<li>[${n.type}] ${escapeHtml(n.message)}</li>`).join('')}</ul>`;
}

loadGroups().catch(console.error);
