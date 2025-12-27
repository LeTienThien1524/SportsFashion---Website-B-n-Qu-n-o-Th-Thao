<%-- 
    Document   : cart
    Created on : Oct 14, 2025, 10:54:18 PM
    Author     : Le Tien Thien
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<fmt:setLocale value="vi_VN" />

<!DOCTYPE html>
<html lang="vi">
    <head>
        <meta charset="UTF-8">
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
        <title>Giỏ hàng - SPORTS FASHION</title>

        <link rel="icon" href="<c:url value='/assets/image/Logo_Sports_Fashion.png' />"/>
        <link href="<c:url value='/assets/css/style.css' />" rel="stylesheet" type="text/css"/>
        <link rel="stylesheet"
              href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.2/css/all.min.css"
              crossorigin="anonymous" referrerpolicy="no-referrer"/>
    </head>
    <body>

        <%@ include file="includes/header.jsp" %>

        <main>
            <div class="cart-container">
                <h1>Giỏ Hàng Của Bạn</h1>

                <%-- 1. KIỂM TRA YÊU CẦU ĐĂNG NHẬP --%>
                <c:if test="${not empty requestScope.loginRequired}">
                    <p class="error-message" style="text-align: center; font-size: 1.1rem; margin-bottom: 25px;">
                        ${requestScope.cartError}
                        <br><br>
                        <a href="<c:url value='/login' />" class="btn-detail" style="padding: 10px 15px;">Đăng nhập ngay</a>
                    </p>
                </c:if>

                <%-- 2. KIỂM TRA GIỎ HÀNG (CHỈ CHẠY KHI ĐÃ ĐĂNG NHẬP) --%>
                <c:if test="${empty cartData.cartDetails && empty requestScope.loginRequired}">
                    <p class="cart-empty">
                        Giỏ hàng của bạn đang trống.
                        <br><br>
                        <a href="<c:url value='/home' />" class="btn-detail" style="padding: 10px 15px;">Tiếp tục mua sắm</a>
                    </p>
                </c:if>

                <c:if test="${not empty cartData.cartDetails}">
                    <%-- HIỂN THỊ BẢNG SẢN PHẨM --%>
                    <table class="cart-table">
                        <thead>
                            <tr>
                                <th style="width: 40%;">Sản phẩm</th>
                                <th style="width: 15%;">Đơn giá</th>
                                <th style="width: 20%;">Số lượng</th>
                                <th style="width: 15%;">Thành tiền</th>
                                <th style="width: 10%;"></th>
                            </tr>
                        </thead>
                        <tbody>
                            <%-- ... giữ nguyên khối hiển thị item và tính totalPrice ... --%>
                            <c:set var="totalPrice" value="0" />
                            <c:forEach items="${cartData.cartDetails}" var="item">
                                <c:set var="itemTotal" value="${item.gia * item.soLuong}" />
                                <c:set var="totalPrice" value="${totalPrice + itemTotal}" />

                                <tr>
                                    <td>
                                        <div class="cart-item-info">
                                            <img src="<c:url value='/assets/image/${item.hinhAnh}'/>" alt="${item.tenSP}">
                                            <div class="cart-item-info-text">
                                                <a href="<c:url value='/product_detail?pid=${item.maSP}'/>" title="${item.tenSP}">
                                                    <h4>${item.tenSP}</h4>
                                                </a>
                                                <span class="size">Size: ${item.size}</span>
                                            </div>
                                        </div>
                                    </td>
                                    <td><fmt:formatNumber value="${item.gia}" type="currency" currencySymbol="₫"/></td>

                                    <%-- SỬA KHỐI SỐ LƯỢNG (Giữ nguyên) --%>
                                    <td>
                                        <form action="cart" method="POST" class="quantity-form">
                                            <input type="hidden" name="action" value="update">
                                            <input type="hidden" name="pid" value="${item.maSP}">
                                            <input type="hidden" name="size" value="${item.size}">
                                            <div class="quantity-control">
                                                <button type="button" class="qty-btn" onclick="changeQuantity(this, -1)">-</button>
                                                <input type="text" name="quantity" class="qty-input" value="${item.soLuong}" readonly>
                                                <button type="button" class="qty-btn" onclick="changeQuantity(this, 1)">+</button>
                                            </div>
                                            <button type="submit" style="display: none;"></button>
                                        </form>
                                    </td>

                                    <td><strong><fmt:formatNumber value="${itemTotal}" type="currency" currencySymbol="₫"/></strong></td>
                                    <td class="item-remove">
                                        <a href="<c:url value='/cart?action=remove&pid=${item.maSP}&size=${item.size}' />"
                                           onclick="return confirm('Bạn có chắc muốn xóa sản phẩm này khỏi giỏ hàng?');" title="Xóa">
                                            <i class="fa-solid fa-trash"></i>
                                        </a>
                                    </td>
                                </tr>
                            </c:forEach>
                        </tbody>
                    </table>

                    <div class="cart-summary">
                        <h2>
                            Tổng tiền: 
                            <span>
                                <fmt:formatNumber value="${totalPrice}" type="currency" currencySymbol="₫"/>
                            </span>
                        </h2>
                        <a href="<c:url value='/checkout' />" class="btn-checkout">
                            Thanh toán
                        </a>
                    </div>
                </c:if>

            </div>
        </main>

        <%@ include file="includes/footer.jsp" %>

        <%-- ===== THÊM MỚI SCRIPT XỬ LÝ +/- ===== --%>
        <script>
            function changeQuantity(button, amount) {
                // 1. Tìm form cha gần nhất
                const form = button.closest('.quantity-form');

                // 2. Tìm ô input bên trong form đó
                const quantityInput = form.querySelector('.qty-input');

                // 3. Tính toán giá trị mới
                let currentQuantity = parseInt(quantityInput.value);
                let newQuantity = currentQuantity + amount;

                // 4. Nếu giảm xuống 0, hỏi xác nhận xóa
                if (newQuantity === 0) {
                    if (!confirm('Bạn có muốn xóa sản phẩm này khỏi giỏ hàng?')) {
                        return; // Người dùng bấm Hủy
                    }
                }

                // 5. Cập nhật giá trị vào ô input (form sẽ gửi đi giá trị này)
                quantityInput.value = newQuantity;

                // 6. Tự động gửi form
                form.submit();
            }
        </script>
    </body>
</html>