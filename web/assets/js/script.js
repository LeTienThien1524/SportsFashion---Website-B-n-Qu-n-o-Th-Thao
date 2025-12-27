/*
 Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/JavaScript.js to edit this template
 */

// =================== BANNER SLIDER ===================
document.addEventListener('DOMContentLoaded', () => {
    const slides = document.querySelectorAll('.banner-slider .slides img');
    const prev = document.querySelector('.banner-slider .prev');
    const next = document.querySelector('.banner-slider .next');
    const dotsContainer = document.querySelector('.banner-slider .dots');

    let current = 0;

    // Tạo dots
    slides.forEach((_, index) => {
        const dot = document.createElement('span');
        dot.classList.add('dot');
        dot.dataset.index = index;
        dotsContainer.appendChild(dot);
    });
    const dots = document.querySelectorAll('.dot');
    dots[current].classList.add('active');

    // Hiển thị slide
    function showSlide(index) {
        slides.forEach(slide => slide.style.display = 'none');
        dots.forEach(dot => dot.classList.remove('active'));
        slides[index].style.display = 'block';
        dots[index].classList.add('active');
    }

    // Nút prev/next
    prev.addEventListener('click', () => {
        current = (current - 1 + slides.length) % slides.length;
        showSlide(current);
    });
    next.addEventListener('click', () => {
        current = (current + 1) % slides.length;
        showSlide(current);
    });

    // Click dot
    dots.forEach(dot => {
        dot.addEventListener('click', () => {
            current = parseInt(dot.dataset.index);
            showSlide(current);
        });
    });

    // Auto slide mỗi 5s
    setInterval(() => {
        current = (current + 1) % slides.length;
        showSlide(current);
    }, 5000);

    // Hiển thị slide đầu tiên
    showSlide(current);
});

// =================== MENU DROPDOWN ===================
document.querySelectorAll('.main-nav > ul > li').forEach(item => {
    item.addEventListener('mouseenter', () => {
        const dropdown = item.querySelector('.dropdown');
        if (dropdown)
            dropdown.style.display = 'block';
    });
    item.addEventListener('mouseleave', () => {
        const dropdown = item.querySelector('.dropdown');
        if (dropdown)
            dropdown.style.display = 'none';
    });
});

// =================== CHỌN NGÔN NGỮ ===================
const langSelect = document.getElementById('languageSelect');
if (langSelect) {
    langSelect.addEventListener('change', function () {
        const lang = this.value;
        if (lang === 'en') {
            translateToEnglish();
        } else {
            translateToVietnamese();
        }
    });
}

function translateToEnglish() {
    document.querySelectorAll('h1, h2, h3, h4, p, a, span, button, li').forEach(el => {
        const nodes = Array.from(el.childNodes);
        let textNode = nodes.find(n => n.nodeType === 3 && n.textContent.trim().length > 0);
        if (!textNode)
            return; // Không có text => bỏ qua

        let text = textNode.textContent.trim();
        let translated = text;

        // ===== HEADER / MENU =====
        if (text.includes('Môn thể thao'))
            translated = 'SPORTS';
        if (text.includes('Thể thao Nam'))
            translated = 'MEN SPORTSWEAR';
        if (text.includes('Thể thao Nữ'))
            translated = 'WOMEN SPORTSWEAR';
        if (text.includes('Phụ kiện thể thao'))
            translated = 'ACCESSORIES';
        if (text.includes('ƯU ĐÃI'))
            translated = 'OFFERS';
        if (text.includes('GIỚI THIỆU'))
            translated = 'ABOUT US';
        if (text.includes('Giỏ hàng'))
            translated = 'Cart';
        if (text.includes('Tài khoản'))
            translated = 'Account';

        // ===== DANH MỤC CON =====
        if (text.includes('Bóng đá'))
            translated = 'Football';
        if (text.includes('Bóng rổ'))
            translated = 'Basketball';
        if (text.includes('Bóng chuyền'))
            translated = 'Volleyball';
        if (text.includes('Cầu lông'))
            translated = 'Badminton';
        if (text.includes('Gym'))
            translated = 'Gym & Workout';
        if (text.includes('Chạy bộ'))
            translated = 'Running & Walking';
        if (text.includes('Pickleball'))
            translated = 'Pickleball';
        if (text.includes('Quần áo thể thao nam'))
            translated = 'Men’s Sportswear';
        if (text.includes('Giày thể thao nam'))
            translated = 'Men’s Shoes';
        if (text.includes('Quần áo thể thao nữ'))
            translated = 'Women’s Sportswear';
        if (text.includes('Giày thể thao nữ'))
            translated = 'Women’s Shoes';
        if (text.includes('Balo, túi thể thao'))
            translated = 'Bags & Backpacks';
        if (text.includes('Bình nước thể thao'))
            translated = 'Water Bottles';
        if (text.includes('Tất thể thao'))
            translated = 'Sports Socks';
        if (text.includes('Khăn, băng cổ tay'))
            translated = 'Towels & Wristbands';

        // ===== DANH MỤC NỔI BẬT / SẢN PHẨM =====
        if (text.includes('🏆 DANH MỤC NỔI BẬT 🏆'))
            translated = '🏆 Featured Categories 🏆';
        if (text.includes('🆕 SẢN PHẨM MỚI 🆕'))
            translated = '🆕 New Products 🆕';
        if (text.includes('🔥 SẢN PHẨM BÁN CHẠY 🔥'))
            translated = '🔥 Best Sellers 🔥';
        if (text.includes('⚡ FLASH SALE HÔM NAY ⚡'))
            translated = "⚡ Today's Flash Sale ⚡";
        if (text.includes('Kết thúc sau:'))
            translated = "Ends in:";
        if (text.includes('Xem chi tiết'))
            translated = 'View Details';
        if (text.includes('Thêm vào giỏ'))
            translated = 'Add to Cart';

        // ===== FOOTER =====
        if (text.includes('Thông tin chung'))
            translated = 'General Information';
        if (text.includes('Sports Fashion - Thời trang thể thao hiện đại'))
            translated = 'Sports Fashion - Modern Sportswear';
        if (text.includes('Địa chỉ'))
            translated = 'Address: Chung cu Ba Hàng A, 282 Linh Nam, Hoang Mai, Ha Noi';
        if (text.includes('Số điện thoại'))
            translated = 'Phone: 0338 213 328';
        if (text.includes('Email'))
            translated = 'Email: info@sportsfashion.vn';
        if (text.includes('Liên kết nhanh'))
            translated = 'Quick Links';
        if (text.includes('Chính sách khách hàng'))
            translated = 'Customer Policies';
        if (text.includes('Phương thức thanh toán'))
            translated = 'Payment Methods';
        if (text.includes('Mạng xã hội'))
            translated = 'Social Media';
        if (text.includes('Trang chủ'))
            translated = 'Home';
        if (text.includes('Sản phẩm'))
            translated = 'Products';
        if (text.includes('Ưu đãi'))
            translated = 'Offers';
        if (text.includes('Giới thiệu'))
            translated = 'About Us';
        if (text.includes('Hướng dẫn mua hàng'))
            translated = 'Shopping Guide';
        if (text.includes('Chính sách vận chuyển'))
            translated = 'Shipping Policy';
        if (text.includes('Chính sách đổi trả'))
            translated = 'Return Policy';
        if (text.includes('Thanh toán & giao hàng'))
            translated = 'Payment & Delivery';
        if (text.includes('Bản quyền thuộc về Lê Tiến Thiên'))
            translated = 'All rights reserved by Le Tien Thien';

        // Cập nhật text ở giữa (giữ icon 2 bên)
        textNode.textContent = ` ${translated} `;
    });

    // ===== INPUT PLACEHOLDER =====
    document.querySelectorAll('input[placeholder]').forEach(input => {
        if (input.placeholder.includes('Tìm kiếm'))
            input.placeholder = 'Search for products or categories...';
    });
}

function translateToVietnamese() {
    window.location.reload();
}

// =================== QUICK VIEW MODAL & AJAX (LOGIC CHI TIẾT THEO PRODUCT_DETAIL.JSP) ===================
document.addEventListener("DOMContentLoaded", function () {
    const modal = document.getElementById("quickViewModal");
    const closeBtn = document.querySelector(".close-modal");
    const btns = document.querySelectorAll(".btn-add");
    const cartCountEl = document.querySelector('.cart-count');

    // Các element trong Modal
    const modalImg = document.getElementById("modal-img");
    const modalName = document.getElementById("modal-name");
    const modalPrice = document.getElementById("modal-price");
    const addToCartForm = document.getElementById("addToCartForm");
    const modalPid = document.getElementById("modal-pid");

    // Element Size và Quantity
    const sizeOptionsDiv = document.getElementById("sizeOptions");
    const selectedSizeInput = document.getElementById("selectedSizeInput"); // Input ẩn giữ giá trị size
    const qtyInput = document.getElementById("quantity"); // Đã đổi ID từ qtyInput sang quantity
    const qtyMinusBtn = document.querySelector(".minus-btn");
    const qtyPlusBtn = document.querySelector(".plus-btn");
    const btnConfirmAdd = addToCartForm.querySelector('.btn-confirm-add');

    // Thẻ hiển thị lỗi động
    const errorMsg = document.getElementById('dynamic-error');

    let cartCount = parseInt(cartCountEl ? cartCountEl.textContent : '0') || 0;
    let currentMaxStock = 0; // Tồn kho tối đa của size đang chọn

    function clearErrors() {
        errorMsg.style.display = 'none';
        errorMsg.innerText = '';
        qtyInput.style.border = '';
    }

    // Hàm tải chi tiết sản phẩm và tạo nút size
    function loadProductDetails(pid, staticName, staticPrice, staticImgUrl) {
        clearErrors();
        sizeOptionsDiv.innerHTML = '<span class="loading-text">Đang tải size và tồn kho...</span>';
        selectedSizeInput.value = '';
        btnConfirmAdd.disabled = true;

        // Cập nhật thông tin tĩnh từ data-attributes (vì không cần fetch lại ảnh/giá/tên)
        modalName.innerText = staticName;
        modalPrice.innerText = staticPrice;
        modalImg.src = staticImgUrl;
        modalPid.value = pid;

        // CHÚ Ý: Bạn cần tạo Servlet /get_product_details để trả về JSON {sizeStock: [...]}
        // Logic kiểm tra giày/áo/quần nên được thực hiện ở Server để trả về đúng size list
        fetch(`get_product_details?pid=${pid}`)
                .then(response => {
                    if (!response.ok)
                        throw new Error('Lỗi tải chi tiết sản phẩm.');
                    return response.json();
                })
                .then(data => {
                    sizeOptionsDiv.innerHTML = ''; // Xóa trạng thái đang tải
                    btnConfirmAdd.disabled = false;

                    const sizeStockMap = data.sizeStock || [];

                    if (sizeStockMap.length > 0) {
                        let firstSelectableSize = null;

                        sizeStockMap.forEach((item) => {
                            const sizePill = document.createElement('label'); // Dùng label để wrap input radio
                            sizePill.classList.add('size-label'); // Class CSS tương đương size-label
                            sizePill.textContent = item.size;
                            sizePill.title = `Còn ${item.stock}`;

                            const isOutOfStock = item.stock <= 0;
                            if (isOutOfStock) {
                                sizePill.classList.add('disabled');
                                sizePill.title = 'Hết hàng';
                            } else {
                                if (firstSelectableSize === null) {
                                    firstSelectableSize = item.size;
                                }
                            }

                            // Tạo input radio ẩn
                            const radio = document.createElement('input');
                            radio.type = 'radio';
                            radio.name = 'size';
                            radio.value = item.size;
                            radio.style.display = 'none'; // Ẩn radio button
                            radio.dataset.stock = item.stock;

                            if (isOutOfStock) {
                                radio.disabled = true;
                            }

                            // Xử lý khi click vào size pill (gián tiếp chọn radio)
                            sizePill.addEventListener('click', function () {
                                if (this.classList.contains('disabled'))
                                    return;

                                // Tắt checked của các radio khác
                                sizeOptionsDiv.querySelectorAll('input[type="radio"]').forEach(r => r.checked = false);
                                // Bỏ chọn class selected của các label khác
                                sizeOptionsDiv.querySelectorAll('.size-label').forEach(l => l.classList.remove('selected'));

                                radio.checked = true;
                                this.classList.add('selected');

                                selectedSizeInput.value = item.size;
                                currentMaxStock = parseInt(radio.dataset.stock);
                                validateQuantity(parseInt(qtyInput.value));
                                clearErrors();
                            });

                            // Đặt radio trước label trong DOM (để CSS active radio hoạt động nếu dùng CSS phức tạp)
                            sizeOptionsDiv.appendChild(radio);
                            sizeOptionsDiv.appendChild(sizePill);
                        });

                        // Tự động chọn size đầu tiên còn hàng
                        if (firstSelectableSize) {
                            const defaultRadio = sizeOptionsDiv.querySelector(`input[value="${firstSelectableSize}"]`);
                            const defaultPill = sizeOptionsDiv.querySelector(`label.size-label[data-size-value="${firstSelectableSize}"]`) || sizeOptionsDiv.querySelector(`label.size-label:not(.disabled)`);

                            defaultRadio.checked = true;
                            defaultPill.classList.add('selected');
                            selectedSizeInput.value = firstSelectableSize;
                            currentMaxStock = parseInt(defaultRadio.dataset.stock);
                        } else {
                            sizeOptionsDiv.innerHTML += '<span class="loading-text" style="color:red;">Tất cả size đều hết hàng!</span>';
                            btnConfirmAdd.disabled = true;
                            currentMaxStock = 0;
                        }

                    } else {
                        sizeOptionsDiv.innerHTML = '<span class="loading-text">Sản phẩm không có thông tin size.</span>';
                        btnConfirmAdd.disabled = true;
                    }
                })
                .catch(error => {
                    console.error('Lỗi tải chi tiết:', error);
                    sizeOptionsDiv.innerHTML = '<span class="loading-text" style="color:red;">Lỗi tải dữ liệu.</span>';
                    btnConfirmAdd.disabled = true;
                });
    }

    // Hàm kiểm tra số lượng và cập nhật lỗi
    function validateQuantity(quantity) {
        clearErrors();
        let isValid = true;

        // 1. Kiểm tra đã chọn size chưa
        if (!selectedSizeInput.value) {
            errorMsg.innerText = "Vui lòng chọn Size trước.";
            isValid = false;
        }
        // 2. Kiểm tra tồn kho
        else if (quantity > currentMaxStock) {
            errorMsg.innerHTML = `Kho chỉ còn <strong>${currentMaxStock}</strong> sản phẩm cho size <strong>${selectedSizeInput.value}</strong>. Vui lòng giảm số lượng.`;
            qtyInput.style.border = "1px solid #d32f2f";
            isValid = false;
        }

        if (!isValid) {
            errorMsg.style.display = 'block';
            btnConfirmAdd.disabled = true;
        } else {
            btnConfirmAdd.disabled = false;
        }
        return isValid;
    }


    // --- BỘ ĐIỀU KHIỂN SỐ LƯỢNG ---
    qtyPlusBtn.addEventListener('click', function () {
        let currentQty = parseInt(qtyInput.value) || 0;
        let newQty = currentQty + 1;

        if (newQty <= 10) { // Giới hạn max là 10 (có thể thay bằng currentMaxStock)
            qtyInput.value = newQty;
        }
        validateQuantity(parseInt(qtyInput.value));
        qtyMinusBtn.disabled = qtyInput.value <= 1;
    });

    qtyMinusBtn.addEventListener('click', function () {
        let currentQty = parseInt(qtyInput.value) || 0;
        let newQty = currentQty - 1;

        if (newQty >= 1) {
            qtyInput.value = newQty;
        }
        validateQuantity(parseInt(qtyInput.value));
        qtyMinusBtn.disabled = qtyInput.value <= 1;
    });

    qtyInput.addEventListener('input', function () {
        // Đảm bảo giá trị luôn hợp lệ (số nguyên >= 1)
        let currentQty = parseInt(this.value);
        if (isNaN(currentQty) || currentQty < 1) {
            this.value = 1;
            currentQty = 1;
        } else if (currentQty > 10) {
            this.value = 10;
            currentQty = 10;
        }
        qtyMinusBtn.disabled = currentQty <= 1;
        validateQuantity(currentQty);
    });

    // --- SỰ KIỆN MỞ MODAL ---
    btns.forEach(btn => {
        btn.addEventListener("click", function (e) {
            e.preventDefault();

            // Lấy dữ liệu tĩnh từ data-attributes
            const id = this.getAttribute("data-id");
            const name = this.getAttribute("data-name");
            const price = this.getAttribute("data-price");
            const imgUrl = this.getAttribute("data-img");

            // Tải chi tiết (bao gồm size và tồn kho) và hiển thị Modal
            loadProductDetails(id, name, price, imgUrl);
            qtyInput.value = 1; // Reset số lượng
            qtyMinusBtn.disabled = true;
            modal.style.display = "flex";
        });
    });


    // --- SỰ KIỆN SUBMIT (AJAX) ---
    addToCartForm.addEventListener("submit", function (e) {
        // Kiểm tra cuối cùng trước khi submit
        if (!validateQuantity(parseInt(qtyInput.value))) {
            e.preventDefault();
            return;
        }

        e.preventDefault();

        btnConfirmAdd.disabled = true; // Vô hiệu hóa nút khi đang gửi

                const formData = new FormData(this);
                const url = this.getAttribute("action") + '?' + new URLSearchParams(formData).toString();

                fetch(url)
                                .then(response => {
                                        if (response.ok) {
                                                alert("✅ Đã thêm sản phẩm vào giỏ hàng thành công!");

                                                cartCount++;
                                                if (cartCountEl)
                            cartCountEl.textContent = cartCount;

                                                modal.style.display = "none";
                                        } else {
                                                alert("❌ Có lỗi xảy ra khi thêm vào giỏ hàng.");
                                        }
                    btnConfirmAdd.disabled = false;
                                })
                                .catch(error => {
                                        console.error("Lỗi:", error);
                                        alert("❌ Lỗi kết nối đến Server.");
                    btnConfirmAdd.disabled = false;
                                });
    });

    // --- ĐÓNG MODAL ---
        closeBtn.onclick = function () {
        modal.style.display = "none";
    }
        window.onclick = function (event) {
                if (event.target == modal) {
            modal.style.display = "none";
        }
        }
});


// =================== FLASH SALE COUNTDOWN ===================
const countdownEl = document.querySelector('.countdown');
if (countdownEl) {
    let totalTime = 8 * 60 * 60; // 8 tiếng
    const updateCountdown = () => {
        const hours = String(Math.floor(totalTime / 3600)).padStart(2, '0');
        const minutes = String(Math.floor((totalTime % 3600) / 60)).padStart(2, '0');
        const seconds = String(totalTime % 60).padStart(2, '0');
        countdownEl.textContent = `Kết thúc sau: ${hours}:${minutes}:${seconds}`;
        totalTime--;
        if (totalTime < 0)
            totalTime = 8 * 60 * 60;
    };
    updateCountdown();
    setInterval(updateCountdown, 1000);
}

// =================== NÚT LÊN ĐẦU TRANG ===================
const scrollTopBtn = document.createElement('button');
scrollTopBtn.className = 'scroll-top';
scrollTopBtn.innerHTML = '<i class="fa-solid fa-arrow-up"></i>';
document.body.appendChild(scrollTopBtn);

window.addEventListener('scroll', () => {
    scrollTopBtn.style.display = window.scrollY > 400 ? 'block' : 'none';
});

scrollTopBtn.addEventListener('click', () => {
    window.scrollTo({top: 0, behavior: 'smooth'});
});