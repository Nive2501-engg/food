// ── Static menu data (replaced by DB fetch in Week 3) ──
// BACKEND: fetch from /menu?category=all  →  JSON response

// const menuData = [
//   { id:1,  name:'Margherita Pizza',    category:'Pizza',    price:199, emoji:'🍕', desc:'Classic tomato base, mozzarella, fresh basil' },
//   { id:2,  name:'Paneer Pizza',        category:'Pizza',    price:229, emoji:'🍕', desc:'Spiced cottage cheese, bell peppers, onions' },
//   { id:3,  name:'Veg Burger',          category:'Burgers',  price:99,  emoji:'🍔', desc:'Crispy aloo tikki, lettuce, special sauce' },
//   { id:4,  name:'Chicken Burger',      category:'Burgers',  price:149, emoji:'🍔', desc:'Grilled chicken patty, cheese, jalapeños' },
//   { id:5,  name:'Hakka Noodles',       category:'Noodles',  price:129, emoji:'🍜', desc:'Wok-tossed noodles, vegetables, soy sauce' },
//   { id:6,  name:'Schezwan Noodles',    category:'Noodles',  price:149, emoji:'🍜', desc:'Spicy schezwan sauce, spring onions' },
//   { id:7,  name:'Veg Spring Roll',     category:'Starters', price:89,  emoji:'🥢', desc:'Crispy rolls stuffed with vegetables' },
//   { id:8,  name:'Paneer Tikka',        category:'Starters', price:169, emoji:'🍢', desc:'Marinated paneer, smoky tandoor finish' },
//   { id:9,  name:'Chocolate Brownie',   category:'Desserts', price:79,  emoji:'🍫', desc:'Warm brownie with vanilla ice cream' },
//   { id:10, name:'Gulab Jamun',         category:'Desserts', price:59,  emoji:'🍮', desc:'Soft milk dumplings in rose sugar syrup' },
//   { id:11, name:'Masala Dosa',         category:'South Indian', price:119, emoji:'🫓', desc:'Crispy dosa, potato masala, chutneys' },
//   { id:12, name:'Idli Sambar',         category:'South Indian', price:79,  emoji:'🍱', desc:'Steamed idlis with hot sambar & chutney' },
// ];
const menuData = [
  {
    id: 1, name: 'Margherita Pizza', category: 'Pizza', price: 199,
    img: 'https://images.unsplash.com/photo-1565299624946-b28f40a0ae38?w=400&q=80',
    desc: 'Classic tomato base, mozzarella, fresh basil'
  },
  {
    id: 2, name: 'Paneer Pizza', category: 'Pizza', price: 229,
    img: 'https://images.unsplash.com/photo-1513104890138-7c749659a591?w=400&q=80',
    desc: 'Spiced cottage cheese, bell peppers, onions'
  },
  {
    id: 3, name: 'Veg Burger', category: 'Burgers', price: 99,
    img: 'https://images.unsplash.com/photo-1568901346375-23c9450c58cd?w=400&q=80',
    desc: 'Crispy aloo tikki, lettuce, special sauce'
  },
  {
    id: 4, name: 'Chicken Burger', category: 'Burgers', price: 149,
    img: 'https://images.unsplash.com/photo-1550317138-10000687a72b?w=400&q=80',
    desc: 'Grilled chicken patty, cheese, jalapeños'
  },
  {
    id: 5, name: 'Hakka Noodles', category: 'Noodles', price: 129,
    img: 'https://images.unsplash.com/photo-1612929633738-8fe44f7ec841?w=400&q=80',
    desc: 'Wok-tossed noodles, vegetables, soy sauce'
  },
  {
    id: 6, name: 'Schezwan Noodles', category: 'Noodles', price: 149,
    img: 'https://images.unsplash.com/photo-1555126634-323283e090fa?w=400&q=80',
    desc: 'Spicy schezwan sauce, spring onions'
  },
  {
    id: 7, name: 'Veg Spring Roll', category: 'Starters', price: 89,
    img: 'https://images.unsplash.com/photo-1544025162-d76694265947?w=400&q=80',
    desc: 'Crispy rolls stuffed with vegetables'
  },
  {
    id: 8, name: 'Paneer Tikka', category: 'Starters', price: 169,
    img: 'https://images.unsplash.com/photo-1567188040759-fb8a883dc6d8?w=400&q=80',
    desc: 'Marinated paneer, smoky tandoor finish'
  },
  {
    id: 9, name: 'Chocolate Brownie', category: 'Desserts', price: 79,
    img: 'https://images.unsplash.com/photo-1606313564200-e75d5e30476c?w=400&q=80',
    desc: 'Warm brownie with vanilla ice cream'
    },
  {
    id: 10, name: 'Gulab Jamun', category: 'Desserts', price: 59,
    img: 'https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcQSaNoqJ-FsRZ35KdTV4EZIdWAgP8N5GZorsQ&s',
    desc: 'Soft milk dumplings in rose sugar syrup'
  },
  {
    id: 11, name: 'Masala Dosa', category: 'South Indian', price: 119,
    img: 'https://images.unsplash.com/photo-1589301760014-d929f3979dbc?w=400&q=80',
    desc: 'Crispy dosa, potato masala, chutneys'
  },
  {
    id: 12, name: 'Idli Sambar', category: 'South Indian', price: 79,
    img: 'https://images.unsplash.com/photo-1630383249896-424e482df921?w=400&q=80',
    desc: 'Steamed idlis with hot sambar and chutney'
  },
   {
    id: 13, name: 'Sambar Sadham', category: 'South Indian', price: 150,
    img: 'https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcTrjb1mN6MRmfhinIdsUdD4SaVj23h1QfokaA&s',
    desc: 'Rice mixed with flavorful sambar'
  },
  {
    id: 14, name: 'Full Meals', category: 'South Indian', price: 300,
    img: 'https://media-assets.swiggy.com/swiggy/image/upload/f_auto,q_auto,fl_lossy/r0xbr7qvnmoaa5o8yhsl',
    desc: 'Soft, flaky layered flatbread'
  },
  {
    id: 15, name: 'Parrota', category: 'South Indian', price: 120,
    img: 'https://i0.wp.com/www.chitrasfoodbook.com/wp-content/uploads/2015/02/kerala-parotta.jpg?w=1200&ssl=1',
    desc: 'Complete traditional South Indian meal'
  },
  {
    id: 16, name: 'Neapolitan', category: 'Pizza', price: 230,
    img: 'https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcR-Xn7nxWOEc2VtY88aX3ZUPrRTC38p0E9Cng&s',
    desc: 'Classic, fresh, perfectly simple'
  },
  {
    id: 17, name: 'Pepperoni', category: 'Pizza', price: 190,
    img: 'https://www.tablefortwoblog.com/wp-content/uploads/2025/06/pepperoni-pizza-recipe-photos-tablefortwoblog-6.jpg',
    desc: 'Cheesy, spicy, crowd favorite'
  },
  {
    id: 18, name: 'Hawaiian', category: 'Pizza', price: 210,
    img: 'https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcT8F8gQfmeO6kKvuDgtyfcKPmjGyg9xeNF3sA&s',
    desc: 'Cheesy, spicy, crowd favorite'
  },
  {
    id: 19, name: 'Classic Chicken Burger', category: 'Burgers', price: 150,
    img: 'https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcRQMRn1j9oY2Of_CA3yqhbxr0ZNTG2Um9tTRQ&s',
    desc: 'Juicy, crispy, timeless'
  },
  {
    id: 20, name: 'Paneer Tikka Burger', category: 'Burgers', price: 150,
    img: 'https://coox-new.s3.ap-south-1.amazonaws.com/images/d/dishes/Paneer%20Tikka%20Burger-undefined-dish-img.jpeg?v=1627296847405',
    desc: 'Spicy, smoky, desi delight'
  },
  {
    id: 21, name: 'Smash Burger', category: 'Burgers', price: 250,
    img: 'https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcT_GqKarKFWi0S4sZgzImXujH12rq6ta6fSFA&s',
    desc: 'Crispy edges, juicy inside'
  },
   {
    id: 22, name: 'Wai Wai X-Press Noodles', category: 'Noodles', price: 180,
    img: 'https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcQktETV764Ie-9S5JT1S2CAdVjm0S3GN9fHyA&s',
    desc: 'Wok-tossed noodles, vegetables, soy sauce'
  },
   {
    id: 23, name: 'Maggi 2-Minute Noodles ', category: 'Noodles', price: 129,
    img: 'https://www.funfoodfrolic.com/wp-content/uploads/2017/09/Maggi-Stir-Fry-2.jpg',
    desc: 'Wok-tossed noodles, vegetables, soy sauce'
  },
   {
    id: 24, name: 'Sunfeast YiPPee! Magic Masala', category: 'Noodles', price: 149,
    img: 'https://media-assets.swiggy.com/swiggy/image/upload/f_auto,q_auto,fl_lossy/c114f08e425aab4e42eb26a61f027a3e',
    desc: 'Wok-tossed noodles, vegetables, soy sauce'
  },
  {
    id: 25, name: 'Chicken Fingers/Wings', category: 'Starters', price: 189,
    img: 'https://static.vecteezy.com/system/resources/thumbnails/028/662/075/small/fried-chicken-wings-with-kethcup-generative-ai-photo.jpg',
    desc: 'Crispy, juicy, finger-licking'
  },
  {
    id: 26, name: 'Mozzarella Sticks', category: 'Starters', price: 179,
    img: 'https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcQOSgcQjQ4DJ4kVZNA-7zJA1pfPzqYpHImQmQ&s',
    desc: 'Gooey, cheesy, perfectly fried'
  },

  {
    id: 27, name: 'Spring Rolls', category: 'Starters', price: 159,
    img: 'https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcTza89XuqcvI6HAxx4cgkRt2Q__7pusfLjiCQ&s',
    desc: 'Crunchy, light, flavorful bites'
  },
  {
    id: 28, name: 'Black Forest Cake', category: 'Desserts', price: 59,
    img: 'https://jambubakers.com/wp-content/uploads/2024/01/Black-Forest-Cake-Heart-Shape.jpg',
    desc: 'Soft milk dumplings in rose sugar syrup'
  },
  {
    id: 29, name: 'Apple Pie', category: 'Desserts', price: 59,
    img: 'https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcTQbKHwBhqY2EepYlaRbrUT-BK0GadGrM1bsg&s',
    desc: 'Soft milk dumplings in rose sugar syrup'
  },
  {
    id: 30, name: 'Puddings & Custards', category: 'Desserts', price: 59,
    img: 'https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcSJIqeoFRaALw8sMb4HZUV_dh2Vu3RoDgSBFQ&s',
    desc: 'Soft milk dumplings in rose sugar syrup'
  },
  {
    id: 31, name: 'Mutton Biryani', category: 'Non Veg', price: 250,
    img: 'https://www.cubesnjuliennes.com/wp-content/uploads/2021/03/Best-Mutton-Biryani-Recipe.jpg',
    desc: 'Soft milk dumplings in rose sugar syrup'
  },
  {
    id: 32, name: 'Fish Fry', category: 'Non Veg', price: 50,
    img: 'https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcTVt_7HQhwnOAptudAiYrJvelMCPpK0dfOvdQ&s',
    desc: 'Soft milk dumplings in rose sugar syrup'
  },
  {
    id: 33, name: 'Chicken Biryani', category: 'Non Veg', price: 230,
    img: 'https://www.cubesnjuliennes.com/wp-content/uploads/2020/07/Chicken-Biryani-Recipe-500x500.jpg',
    desc: 'Soft milk dumplings in rose sugar syrup'
  },
  {
    id: 34, name: 'Prown Thokku', category: 'Non Veg', price: 150,
    img: 'https://www.yummytummyaarthi.com/wp-content/uploads/2021/12/Untitled-design-1.png',
    desc: 'Soft milk dumplings in rose sugar syrup'
  },
  {
    id: 35, name: 'dried fish curry', category: 'Non Veg', price: 200,
    img: 'https://thehomecookings.com/wp-content/uploads/2025/01/Karuvadu-Kulambu-Recipe.jpg',
    desc: 'Soft milk dumplings in rose sugar syrup'
  },
];

const allCategories = ['All', ...new Set(menuData.map(i => i.category))];
let activeCategory = 'All';
let searchQuery    = '';

//  function buildFoodCard(item) {
//   return `
//   <div class="col-6 col-md-4 col-lg-3">
//     <div class="food-card h-100">
//       <div class="food-card-img">${item.emoji}</div>
//       <div class="food-card-body d-flex flex-column">
//         <div class="food-card-title">${item.name}</div>
//         <div class="food-card-desc">${item.desc}</div>
function buildFoodCard(item) {
  return `
  <div class="col-6 col-md-4 col-lg-3">
    <div class="food-card h-100">
      <img
        src="${item.img}"
        alt="${item.name}"
        class="food-card-img"
        onerror="this.src='https://via.placeholder.com/300x200?text=Food'"
      />
      <div class="food-card-body d-flex flex-column">
        <div class="food-card-title">${item.name}</div>
        <div class="food-card-desc">${item.desc}</div>
        <div class="food-card-footer mt-auto d-flex gap-2">
          <span class="food-price">₹${item.price}</span>
          <button class="btn-add-cart"
            data-id="${item.id}"
            data-name="${item.name}"
            data-price="${item.price}"
            data-img="${item.img}"
            onclick="addToCart(this.dataset.id, this.dataset.name, this.dataset.price, this.dataset.img)">
            + Add
          </button>
          <button class="btn-buy-now"
            data-id="${item.id}"
            data-name="${item.name}"
            data-price="${item.price}"
            data-img="${item.img}"
            onclick="buyNow(this.dataset.id, this.dataset.name, this.dataset.price, this.dataset.img)">
            Buy
          </button>
        </div>
      </div>
    </div>
  </div>`;
}

function renderMenuCards() {
  const grid = document.getElementById('menuGrid');
  const noRes= document.getElementById('noResults');
  if (!grid) return;

  const filtered = menuData.filter(item => {
    const matchCat = activeCategory === 'All' || item.category === activeCategory;
    const matchQ   = item.name.toLowerCase().includes(searchQuery.toLowerCase()) ||
                     item.desc.toLowerCase().includes(searchQuery.toLowerCase());
    return matchCat && matchQ;
  });

  if (filtered.length === 0) {
    grid.innerHTML = "";
    noRes && noRes.classList.remove('d-none');
  } else {
    grid.innerHTML = filtered.map(buildFoodCard).join('');
    noRes && noRes.classList.add('d-none');
  }
}

  

function filterByCategory(cat, btn) {
  activeCategory = cat;
  document.querySelectorAll('.filter-btn').forEach(b => b.classList.remove('active'));
  btn.classList.add('active');
  renderMenuCards();
}

function filterMenu() {
  searchQuery = document.getElementById('searchInput').value;
  renderMenuCards();
}

function initMenu() {
  // Build category filter buttons
  const container = document.getElementById('filterBtns');
  if (container) {
    container.innerHTML = allCategories.map((cat, i) =>
      `<button class="filter-btn${i===0?' active':''}"
         onclick="filterByCategory('${cat}', this)">${cat}</button>`
    ).join('');
  }
  renderMenuCards();
}
function buyNow(id, name, price, img) {
  // Add item to cart (optional)
  addToCart(id, name, price, img);

  // Redirect to cart page (or checkout page)
  window.location.href = "cart.html";
}