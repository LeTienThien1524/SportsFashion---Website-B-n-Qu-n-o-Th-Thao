<%-- 
    Document   : product_detail
    Created on : Oct 14, 2025, 10:54:03 PM
    Author     : Le Tien Thien
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %> 
<fmt:setLocale value="vi_VN" />

<!DOCTYPE html>
<html lang="vi">
    <head>
        <meta charset="UTF-8">
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
        <title>${product.tenSP} - SPORTS FASHION</title>

        <link rel="icon" href="<c:url value='/assets/image/Logo_Sports_Fashion.png' />"/>
        <link href="<c:url value='/assets/css/style.css' />" rel="stylesheet" type="text/css"/>
        <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.2/css/all.min.css"/>
    </head>
    <body>

        <%@ include file="includes/header.jsp" %>

        <main>
            <div class="product-detail-container">

                <div class="product-detail-image">
                    <img src="<c:url value='/assets/image/${product.hinhAnh}'/>" alt="${product.tenSP}">
                </div>

                <div class="product-detail-info">
                    <h1>${product.tenSP}</h1>

                    <p class="price">
                        <fmt:formatNumber value="${product.gia}" type="currency" currencySymbol="₫" groupingUsed="true" maxFractionDigits="0" />
                    </p>

                    <form action="cart" method="POST" class="add-to-cart-form" id="addToCartForm">
                        <input type="hidden" name="action" value="add">
                        <input type="hidden" name="pid" value="${product.maSP}">

                        <%-- CHỌN SIZE --%>
                        <div class="form-group">
                            <label for="size">Chọn Size:</label>
                            <div class="size-selection-control">
                                <% java.util.HashMap<String, Integer> stockMap = new java.util.HashMap<>();
                                    pageContext.setAttribute("detailMap", stockMap);
                                %>
                                <c:forEach items="${product.details}" var="detail">
                                    <c:set target="${detailMap}" property="${detail.size}" value="${detail.soLuong}" />
                                </c:forEach>

                                <c:set var="tenSPUpper" value="${fn:toUpperCase(product.tenSP)}" />
                                <c:choose>
                                    <c:when test="${fn:contains(tenSPUpper, 'GIÀY') || fn:contains(tenSPUpper, 'GIÀY') || 
                                                    fn:contains(tenSPUpper, 'SHOE') || fn:contains(tenSPUpper, 'SNEAKER') || 
                                                    fn:contains(tenSPUpper, 'BOOT')}">
                                        <c:set var="sizeList" value="${['36', '37', '38', '39', '40', '41', '42', '43', '44']}" />
                                    </c:when>
                                    <c:when test="${fn:contains(tenSPUpper, 'ÁO') || fn:contains(tenSPUpper, 'ÁO') || 
                                                    fn:contains(tenSPUpper, 'SHIRT') || fn:contains(tenSPUpper, 'JERSEY') || 
                                                    fn:contains(tenSPUpper, 'HOODIE') || fn:contains(tenSPUpper, 'JACKET') ||
                                                    fn:contains(tenSPUpper, 'QUẦN') || fn:contains(tenSPUpper, 'QUẦN') || 
                                                    fn:contains(tenSPUpper, 'SHORT') || fn:contains(tenSPUpper, 'PANTS') || 
                                                    fn:contains(tenSPUpper, 'TROUSERS')}">
                                        <c:set var="sizeList" value="${['S', 'M', 'L', 'XL', 'XXL']}" />
                                    </c:when>
                                    <c:otherwise>
                                        <c:set var="sizeList" value="${['Freesize']}" /> 
                                    </c:otherwise>
                                </c:choose>

                                <c:forEach items="${sizeList}" var="sizeOption">
                                    <c:set var="soLuong" value="${detailMap[sizeOption] != null ? detailMap[sizeOption] : 0}" />
                                    <c:set var="isOutOfStock" value="${soLuong <= 0}" />

                                    <input type="radio" name="size" id="size-${sizeOption}" value="${sizeOption}"
                                           <c:if test="${isOutOfStock}">disabled</c:if> />
                                    <label for="size-${sizeOption}" 
                                           class="size-label<c:if test="${isOutOfStock}"> disabled</c:if>"
                                           title="<c:if test="${isOutOfStock}">Hết hàng</c:if><c:if test="${!isOutOfStock}">Còn ${soLuong}</c:if>">
                                        ${sizeOption}
                                    </label>
                                </c:forEach>
                            </div>
                        </div>

                        <%-- CHỌN SỐ LƯỢNG --%>
                        <div class="form-group">
                            <label for="quantity">Số lượng:</label>
                            <div class="quantity-control">
                                <button type="button" class="qty-btn minus-btn" data-action="decrease">-</button>
                                <input type="number" name="quantity" id="quantity" value="1" min="1" required oninput="validity.valid||(value='');">
                                <button type="button" class="qty-btn plus-btn" data-action="increase">+</button>
                            </div>
                        </div>

                        <p id="dynamic-error" class="error-message" style="display: none;"></p>

                        <%-- Fallback lỗi từ Server (nếu có) --%>
                        <c:if test="${not empty param.error}">
                            <p class="error-message server-error">Vui lòng chọn Size trước khi thêm hoặc mua.</p>
                        </c:if>
                        <c:if test="${not empty sessionScope.cartError}">
                            <p class="error-message server-error">${sessionScope.cartError}</p>
                            <c:remove var="cartError" scope="session"/>
                        </c:if>

                        <c:if test="${param.actionResult eq 'added'}">
                            <div class="success-message cart-success-actions">
                                <p>Sản phẩm đã được thêm vào giỏ hàng!</p>
                            </div>
                        </c:if>

                        <div class="product-detail-actions">
                            <button type="submit" class="btn-add-to-cart" name="purchaseType" value="cart">
                                <i class="fa-solid fa-cart-plus"></i> Thêm vào giỏ
                            </button>
                            <button type="submit" class="btn-buy-now" name="purchaseType" value="buy_now">
                                <i class="fa-solid fa-bolt"></i> Mua ngay
                            </button>
                        </div>
                    </form>

                    <div class="description">
                        <h3>Mô tả sản phẩm</h3>
                        <p style="white-space: pre-line;">${product.moTa}</p>
                    </div>
                </div>
            </div>

            <%-- SẢN PHẨM LIÊN QUAN (Giữ nguyên) --%>
            <section class="product-section" style="background: none; box-shadow: none;">
                <h2>SẢN PHẨM LIÊN QUAN</h2>
                <div class="product-grid">
                    <c:forEach items="${relatedProducts}" var="p">
                        <div class="product-card">
                            <img src="<c:url value='/assets/image/${p.hinhAnh}' />" alt="${p.tenSP}" />
                            <div class="product-info">
                                <h4>${p.tenSP}</h4>
                                <p class="price"><fmt:formatNumber value="${p.gia}" type="currency" currencySymbol="₫"/></p>
                                <div class="product-actions">
                                    <a href="<c:url value='/product_detail?pid=${p.maSP}'/>" class="btn-detail">Xem chi tiết</a>
                                </div>
                            </div>
                        </div>
                    </c:forEach>
                </div>
            </section>
        </main>

        <%@ include file="includes/footer.jsp" %>

        <script>
            document.addEventListener('DOMContentLoaded', function () {
                // 1. Dữ liệu tồn kho
                const stockData = {};
            <c:forEach items="${product.details}" var="detail">
                stockData['${detail.size}'] = ${detail.soLuong};
            </c:forEach>

                const quantityControl = document.querySelector('.quantity-control');
                const quantityInput = document.querySelector('#quantity');
                const sizeRadios = document.getElementsByName('size');
                const form = document.getElementById('addToCartForm');

                // Thẻ hiển thị lỗi động
                const errorMsg = document.getElementById('dynamic-error');
                // Các thẻ lỗi cũ từ server (nếu có thì ẩn đi khi người dùng thao tác lại)
                const serverErrors = document.querySelectorAll('.server-error');

                let currentMaxStock = 9999;

                function updateMaxStock() {
                    let selectedSize = null;
                    for (const radio of sizeRadios) {
                        if (radio.checked) {
                            selectedSize = radio.value;
                            break;
                        }
                    }
                    if (selectedSize && stockData[selectedSize] !== undefined) {
                        currentMaxStock = stockData[selectedSize];
                    }
                }

                // Hàm ẩn mọi thông báo lỗi (để người dùng nhập lại)
                function clearErrors() {
                    errorMsg.style.display = 'none';
                    errorMsg.innerText = '';
                    quantityInput.style.border = '';
                    // Ẩn luôn lỗi server cũ nếu có
                    serverErrors.forEach(el => el.style.display = 'none');
                }

                // Sự kiện: Chọn size -> Tắt lỗi
                sizeRadios.forEach(radio => {
                    radio.addEventListener('change', () => {
                        updateMaxStock();
                        clearErrors();
                    });
                });

                if (quantityControl && quantityInput) {
                    const minusBtn = quantityControl.querySelector('.minus-btn');
                    const plusBtn = quantityControl.querySelector('.plus-btn');
                    const minQuantity = parseInt(quantityInput.getAttribute('min')) || 1;

                    minusBtn.addEventListener('click', function () {
                        let currentValue = parseInt(quantityInput.value) || 1;
                        if (currentValue > minQuantity) {
                            quantityInput.value = currentValue - 1;
                            clearErrors();
                        }
                    });

                    plusBtn.addEventListener('click', function () {
                        let currentValue = parseInt(quantityInput.value) || 0;
                        quantityInput.value = currentValue + 1;
                        clearErrors();
                    });

                    quantityInput.addEventListener('input', function () {
                        clearErrors();
                        let currentValue = parseInt(this.value);
                        if (!isNaN(currentValue) && currentValue < minQuantity) {
                            this.value = minQuantity;
                        }
                    });

                    quantityInput.addEventListener('keydown', function (e) {
                        if (['-', '+', 'e', 'E'].includes(e.key)) {
                            e.preventDefault();
                        }
                    });
                }

                // --- SỰ KIỆN SUBMIT (BẮT LỖI TẠI ĐÂY) ---
                if (form) {
                    form.addEventListener('submit', function (e) {
                        updateMaxStock();
                        let currentValue = parseInt(quantityInput.value) || 0;

                        // 1. Kiểm tra Chọn Size
                        let isSizeSelected = false;
                        let selectedSizeName = "";
                        for (const radio of sizeRadios) {
                            if (radio.checked) {
                                isSizeSelected = true;
                                selectedSizeName = radio.value;
                                break;
                            }
                        }

                        if (!isSizeSelected) {
                            e.preventDefault();
                            // Hiện lỗi vào thẻ dynamic-error
                            errorMsg.innerText = "Vui lòng chọn Size trước khi thêm vào giỏ.";
                            errorMsg.style.display = 'block';
                            return;
                        }

                        // 2. Kiểm tra Tồn kho
                        if (currentValue > currentMaxStock) {
                            e.preventDefault();
                            // Hiện lỗi vào thẻ dynamic-error
                            errorMsg.innerHTML = "Kho chỉ còn <strong>" + currentMaxStock + "</strong> sản phẩm cho size <strong>" + selectedSizeName + "</strong>. Vui lòng giảm số lượng.";
                            errorMsg.style.display = 'block';

                            quantityInput.style.border = "1px solid #d32f2f";
                            quantityInput.focus();
                        }
                    });
                }
            });
        </script>
    </body>
</html>