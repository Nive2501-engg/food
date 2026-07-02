// ── Static admin data (replaced by DB calls in Week 5) ──
// BACKEND: fetch from /admin/orders, /admin/menu, /admin/users

let adminOrders = [
  { id:'ORD-001', customer:'Ravi Kumar',   items:'Margherita Pizza × 1, Veg Burger × 2', amount:397, status:'Delivered' },
  { id:'ORD-002', customer:'Priya S',      items:'Hakka Noodles × 1, Spring Roll × 2',   amount:307, status:'Preparing' },
  { id:'ORD-003', customer:'Arjun M',      items:'Chicken Burger × 1, Brownie × 1',      amount:228, status:'Placed'    },
  { id:'ORD-004', customer:'Divya R',      items:'Paneer Pizza × 2',                      amount:488, status:'On the way'},
  { id:'ORD-005', customer:'Kiran T',      items:'Idli Sambar × 2, Masala Dosa × 1',     amount:277, status:'Placed'    },
];

let adminMenu = [
  { id:1, name:'Margherita Pizza', category:'Pizza',       price:199, active:true  },
  { id:2, name:'Veg Burger',       category:'Burgers',     price:99,  active:true  },
  { id:3, name:'Hakka Noodles',    category:'Noodles',     price:129, active:true  },
  { id:4, name:'Gulab Jamun',      category:'Desserts',    price:59,  active:false },
];

const adminUsers = [
  { id:1, name:'Ravi Kumar',  email:'ravi@mail.com',  phone:'9876543210', joined:'2025-01-10' },
  { id:2, name:'Priya S',     email:'priya@mail.com', phone:'9123456780', joined:'2025-02-14' },
  { id:3, name:'Arjun M',     email:'arjun@mail.com', phone:'9988776655', joined:'2025-03-05' },
];

function badgeHTML(status) {
  const map = { 'Placed':'badge-placed', 'Preparing':'badge-preparing',
                'Delivered':'badge-delivered', 'Cancelled':'badge-cancelled',
                'On the way':'badge-onway' };
  return `<span class="${map[status] || 'badge-placed'}">${status}</span>`;
}

function renderOrdersTable(filter = 'all') {
  const tbody = document.getElementById('ordersTable');
  if (!tbody) return;
  const data = filter === 'all' ? adminOrders : adminOrders.filter(o => o.status === filter);
  tbody.innerHTML = data.map(o => `
    <tr>
      <td>${o.id}</td>
      <td>${o.customer}</td>
      <td style="max-width:200px;white-space:nowrap;overflow:hidden;text-overflow:ellipsis">${o.items}</td>
      <td>₹${o.amount}</td>
      <td>${badgeHTML(o.status)}</td>
      <td>
        <select class="form-select form-select-sm" style="width:130px"
          onchange="updateOrderStatus('${o.id}', this.value)">
          <option ${o.status==='Placed'    ?'selected':''}>Placed</option>
          <option ${o.status==='Confirmed' ?'selected':''}>Confirmed</option>
          <option ${o.status==='Preparing' ?'selected':''}>Preparing</option>
          <option ${o.status==='On the way'?'selected':''}>On the way</option>
          <option ${o.status==='Delivered' ?'selected':''}>Delivered</option>
          <option ${o.status==='Cancelled' ?'selected':''}>Cancelled</option>
        </select>
      </td>
    </tr>`).join('');
}

function updateOrderStatus(orderId, newStatus) {
  const order = adminOrders.find(o => o.id === orderId);
  if (order) {
    order.status = newStatus;
    renderOrdersTable();
    // BACKEND: fetch('/admin/updateStatus', { method:'POST', body: {orderId, newStatus} })
  }
}

function filterOrders(val) {
  renderOrdersTable(val);
}

function renderMenuTable() {
  const tbody = document.getElementById('menuTable');
  if (!tbody) return;
  tbody.innerHTML = adminMenu.map(item => `
    <tr>
      <td>${item.id}</td>
      <td>${item.name}</td>
      <td>${item.category}</td>
      <td>₹${item.price}</td>
      <td><span class="${item.active ? 'badge-delivered' : 'badge-cancelled'}">
        ${item.active ? 'Active' : 'Hidden'}
      </span></td>
      <td>
        <button class="btn btn-sm btn-outline-danger"
          onclick="deleteMenuItem(${item.id})">Delete</button>
      </td>
    </tr>`).join('');
}

function renderUsersTable() {
  const tbody = document.getElementById('usersTable');
  if (!tbody) return;
  tbody.innerHTML = adminUsers.map(u => `
    <tr>
      <td>${u.id}</td><td>${u.name}</td><td>${u.email}</td>
      <td>${u.phone}</td><td>${u.joined}</td>
    </tr>`).join('');
}

function showAddItemForm()  { document.getElementById('addItemForm').classList.remove('d-none'); }
function hideAddItemForm()  { document.getElementById('addItemForm').classList.add('d-none'); }

function addMenuItem(e) {
  e.preventDefault();
  const name  = document.getElementById('iName').value.trim();
  const cat   = document.getElementById('iCat').value;
  const price = parseInt(document.getElementById('iPrice').value);
  const newId = adminMenu.length + 1;
  adminMenu.push({ id: newId, name, category: cat, price, active: true });
  renderMenuTable();
  hideAddItemForm();
  document.getElementById('newItemForm').reset();
  // BACKEND: POST /admin/addItem  → servlet inserts into DB
}

function deleteMenuItem(id) {
  if (!confirm('Delete this item?')) return;
  adminMenu = adminMenu.filter(i => i.id !== id);
  renderMenuTable();
  // BACKEND: POST /admin/deleteItem?id=  → servlet deletes from DB
}

function initAdmin() {
  renderOrdersTable();
  renderMenuTable();
  renderUsersTable();
}