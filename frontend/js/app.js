const productList = document.getElementById('product-list');

// ฟังก์ชันหลัก เอาไว้ดึงข้อมูลมาแสดงผล (สร้างเป็นฟังก์ชันเพื่อจะได้เรียกซ้ำตอนอัปเดตของใหม่ได้)
function loadProducts() {
    fetch('http://localhost:8080/api/products')
        .then(response => response.json())
        .then(products => {
            productList.innerHTML = ''; 
            products.forEach(product => {
                const cardHTML = `
                    <div class="product-card">
                        <div class="product-image-box"></div>
                        <h3>${product.name}</h3>
                        <p class="product-price">฿${parseFloat(product.price).toLocaleString()}</p>
                        <button class="buy-btn">ADD TO CART 🛒</button>
                    </div>
                `;
                productList.innerHTML += cardHTML;
            });
        })
        .catch(error => {
            productList.innerHTML = '<p style="color:red; text-align:center; width:100%;">❌ Backend ไม่ตอบสนอง (ตรวจสอบ Spring Boot)</p>';
        });
}

// 1. เปิดเว็บมาปุ๊บ ให้ดึงข้อมูลมาโชว์ 1 รอบก่อน
loadProducts();


// 2. ระบบดักฟังแอดมิน: เวลากดปุ่ม "เพิ่มสินค้าลงร้าน"
document.getElementById('submitBtn').addEventListener('click', function() {
            
    const productName = document.getElementById('nameInput').value;
    const productPrice = document.getElementById('priceInput').value;

    if(!productName || !productPrice) {
        document.getElementById('statusMsg').innerHTML = '<span style="color: red;">❌ กรอกให้ครบด้วยนะจ๊ะ</span>';
        return;
    }

    const newProduct = {
        name: productName,
        price: parseFloat(productPrice) 
    };

    fetch('http://localhost:8080/api/products', {
        method: 'POST', 
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify(newProduct) 
    })
    .then(response => response.json())
    .then(data => {
        document.getElementById('statusMsg').innerHTML = `<span style="color: green;">✅ เพิ่มสินค้าสำเร็จ!</span>`;
        document.getElementById('nameInput').value = '';
        document.getElementById('priceInput').value = '';
        
        // 🌟 จุดไคลแม็กซ์: พอเซฟสำเร็จปุ๊บ สั่งให้โหลดหน้าจอสินค้าด้านล่างใหม่ทันที! (Real-time สุดๆ)
        loadProducts(); 
        
        // ให้ข้อความสีเขียวหายไปเองใน 3 วินาที
        setTimeout(() => { document.getElementById('statusMsg').innerHTML = ''; }, 3000);
    });
});
