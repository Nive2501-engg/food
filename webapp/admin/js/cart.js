// ── Cart stored in localStorage (swapped to server session in Week 3) ──

const CART_KEY = 'foodorder_cart';

function getCart() {
  return JSON.parse(localStorage.getItem(CART_KEY) || '[]');
}

function saveCart(cart) {
  localStorage.setItem(CART_KEY, JSON.stringify(cart));
  updateBadge();
}

function addToCart(id, name, price, img)  {
  const cart = getCart();
  const existing = cart.find(i => i.id == id);
  if (existing) {
    existing.qty += 1;
  } else {
    cart.push({ id, name, price: parseFloat(price), img: img, qty: 1 });
  }
  saveCart(cart);
  showToast(name + ' added to cart!');
}

function removeFromCart(id) {
  const cart = getCart().filter(i => i.id != id);
  saveCart(cart);
  renderCartPage();
}

function updateQuantity(id, delta) {
  const cart = getCart();
  const item = cart.find(i => i.id == id);
  if (!item) return;
  item.qty += delta;
  if (item.qty <= 0) {
    saveCart(cart.filter(i => i.id !== id));
  } else {
    saveCart(cart);
  }
  renderCartPage();
}

function clearCart() {
  localStorage.removeItem(CART_KEY);
  updateBadge();
}

function getCartTotal() {
  return getCart().reduce((sum, i) => sum + i.price * i.qty, 0);
}

function getCartCount() {
  return getCart().reduce((sum, i) => sum + i.qty, 0);
}

function updateBadge() {
  const badge = document.getElementById('cartBadge');
  if (badge) badge.textContent = getCartCount();
}

function renderCartPage() {
  const cart = getCart();
  const container = document.getElementById('cartItems');
  const empty     = document.getElementById('cartEmpty');
  const subtotalEl= document.getElementById('subtotal');
  const totalEl   = document.getElementById('grandTotal');
  if (!container) return;

  if (cart.length === 0) {
    container.innerHTML = '';
    empty && empty.classList.remove('d-none');
    if (subtotalEl) subtotalEl.textContent = '₹0';
    if (totalEl)    totalEl.textContent    = '₹30';
    return;
  }

  empty && empty.classList.add('d-none');
  const delivery = 30;
  let sub = 0;

  container.innerHTML = cart.map(item => {
    sub += item.price * item.qty;
    return `
    <div class="cart-item-row">
      <img src="${item.img}" class="cart-item-img" 
        onerror="this.onerror=null; this.src='https://via.placeholder.com/300x200?text=Food';" />
      <div class="cart-item-info">
      
        <div class="cart-item-name">${item.name}</div>
        <div class="cart-item-price">₹${item.price.toFixed(2)} each</div>
      </div>
      <div class="qty-control">
        <button class="qty-btn" onclick="updateQuantity(${item.id}, -1)">−</button>
        <span class="qty-val">${item.qty}</span>
        <button class="qty-btn" onclick="updateQuantity(${item.id}, +1)">+</button>
      </div>
      <div class="fw-semibold" style="min-width:64px;text-align:right">
        ₹${(item.price * item.qty).toFixed(2)}
      </div>
      <button class="remove-btn" onclick="removeFromCart(${item.id})" title="Remove">×</button>
    </div>`;
  }).join('');

  if (subtotalEl) subtotalEl.textContent = '₹' + sub.toFixed(2);
  if (totalEl)    totalEl.textContent    = '₹' + (sub + delivery).toFixed(2);
}

function showToast(msg) {
  const toastEl = document.getElementById('cartToast');
  const msgEl   = document.getElementById('toastMsg');
  if (!toastEl) return;
  if (msgEl) msgEl.textContent = msg;
  const toast = new bootstrap.Toast(toastEl, { delay: 2000 });
  toast.show();
}

// Init badge on every page load
document.addEventListener('DOMContentLoaded', updateBadge);