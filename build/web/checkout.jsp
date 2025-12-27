<%--
    Document   : checkout
    Created on : Oct 14, 2025, 10:54:28 PM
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
        <title>Thanh Toán - SPORTS FASHION</title>
        <link rel="icon" href="<c:url value='/assets/image/Logo_Sports_Fashion.png' />"/>
        <link href="<c:url value='/assets/css/style.css' />" rel="stylesheet" type="text/css"/>
        <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.2/css/all.min.css"/>
    </head>
    <body>
        <%@ include file="includes/header.jsp" %>

        <main>
            <div class="checkout-wrapper">
                <c:if test="${not empty sessionScope.FLASH_ERROR}">
                    <div class="flash-message flash-error">${sessionScope.FLASH_ERROR}</div>
                    <c:remove var="FLASH_ERROR" scope="session" />
                </c:if>

                <div class="checkout-form-col">
                    <h2 class="section-title"><i class="fa-solid fa-truck-fast"></i> Thông Tin Giao Hàng</h2>

                    <form id="checkoutForm" action="checkout" method="post">
                        <input type="hidden" name="action" value="placeOrder">

                        <%-- THÊM INPUT ẨN ĐỂ GỬI MODE (BUY_NOW / CART) --%>
                        <input type="hidden" name="checkoutMode" value="${requestScope.checkoutMode}">

                        <div class="form-group">
                            <label for="tenNguoiNhan">Tên người nhận:</label>
                            <input type="text" id="tenNguoiNhan" name="tenNguoiNhan" value="${sessionScope.currentUser.tenND}" required>
                        </div>
                        <div class="form-group">
                            <label for="sdt">Số điện thoại:</label>
                            <input type="tel" id="sdt" name="sdt" value="${sessionScope.currentUser.soDienThoai}" required>
                        </div>
                        <div class="form-group">
                            <label for="diaChi">Địa chỉ giao hàng:</label>
                            <input type="text" id="diaChi" name="diaChi" value="${sessionScope.currentUser.diaChi}" required>
                        </div>
                        <div class="form-group">
                            <label for="phuongThucThanhToan">Phương thức thanh toán:</label>
                            <select id="phuongThucThanhToan" name="phuongThucThanhToan" required>
                                <option value="COD">Thanh toán khi nhận hàng (COD)</option>
                                <option value="Bank">Chuyển khoản ngân hàng (Bank)</option>
                            </select>
                        </div>

                        <div id="bank-info-box" class="form-group" style="display: none; border: 1px dashed #b71c1c; padding: 15px; border-radius: 8px; background-color: #fff0f0;">
                            <h3 style="color: var(--primary-color); margin-bottom: 10px; font-size: 1.1rem;"><i class="fa-solid fa-money-check-dollar"></i> Thông tin chuyển khoản</h3>
                            <%-- SỬA: Dùng currentCart để hiển thị tổng tiền --%>
                            <p>Vui lòng chuyển khoản <fmt:formatNumber value="${requestScope.currentCart.totalPrice}" type="currency"/> tới thông tin sau:</p>
                            <%-- (Bảng thông tin ngân hàng giữ nguyên) --%>
                            <table class="bank-details" style="width: 100%; margin: 10px 0;">
                                <tr><td style="font-weight: bold; width: 40%;">Ngân hàng:</td><td>VIETTEL MONEY</td></tr>
                                <tr><td style="font-weight: bold;">Số tài khoản:</td><td>1502200412345</td></tr>
                                <tr><td style="font-weight: bold;">Chủ tài khoản:</td><td>LE TIEN THIEN</td></tr>
                                <tr><td style="font-weight: bold;">Nội dung CK:</td><td style="color: var(--primary-color); font-weight: bold;">SPORTSFASHION (Tên bạn)</td></tr>
                            </table>
                            <div style="text-align: center; margin-top: 15px;">
                                <img src="<c:url value='/assets/image/qr_viettelmoney.jpg'/>" alt="QR Code" style="width: 180px; height: 180px; border: 1px solid #ccc;"/>
                                <small style="display: block; margin-top: 5px;">Quét mã QR để thanh toán nhanh</small>
                            </div>
                        </div>

                        <div class="checkout-actions">
                            <a href="<c:url value='/cart'/>" class="btn btn-cancel-checkout">Quay lại Giỏ hàng</a>
                            <button type="submit" id="placeOrderButton" class="btn btn-primary btn-place-order">Đặt Hàng Ngay</button>
                        </div>
                    </form>
                </div>

                <div class="checkout-summary-col">
                    <h2 class="section-title"><i class="fa-solid fa-clipboard-list"></i> Tóm Tắt Đơn Hàng</h2>
                    <div class="order-summary-box">
                        <div class="summary-items-list">
                            <%-- SỬA: Dùng requestScope.currentCart --%>
                            <c:forEach items="${requestScope.currentCart.cartDetails}" var="item">
                                <div class="summary-item">
                                    <span class="item-name">${item.tenSP} (Size: ${item.size})</span>
                                    <span class="item-price-qty">x${item.soLuong} <fmt:formatNumber value="${item.gia}" type="currency"/></span>
                                </div>
                            </c:forEach>
                        </div>

                        <div class="summary-breakdown">
                            <div class="summary-item summary-subtotal">
                                <span class="label">Tạm tính:</span>
                                <%-- SỬA: Dùng requestScope.currentCart --%>
                                <span class="value"><fmt:formatNumber value="${requestScope.currentCart.totalPrice}" type="currency"/></span>
                            </div>
                            <div class="summary-item summary-shipping">
                                <span class="label">Phí vận chuyển:</span>
                                <span class="value"><fmt:formatNumber value="0" type="currency"/></span>
                            </div>
                            <div class="summary-item summary-total">
                                <span class="label">TỔNG CỘNG:</span>
                                <span class="value"><fmt:formatNumber value="${requestScope.currentCart.totalPrice}" type="currency"/></span>
                            </div>
                        </div>
                    </div>
                </div>
            </div>
        </main>

        <%@ include file="includes/footer.jsp" %>
        <script>
            document.addEventListener('DOMContentLoaded', function () {
                const checkoutForm = document.getElementById('checkoutForm');
                const placeOrderButton = document.getElementById('placeOrderButton');
                const paymentMethod = document.getElementById('phuongThucThanhToan');
                const bankInfoBox = document.getElementById('bank-info-box');
                function toggleBankInfo() {
                    if (paymentMethod.value === 'Bank') {
                        bankInfoBox.style.display = 'block';
                    } else {
                        bankInfoBox.style.display = 'none';
                    }
                }
                paymentMethod.addEventListener('change', toggleBankInfo);
                toggleBankInfo();
                if (checkoutForm && placeOrderButton) {
                    checkoutForm.addEventListener('submit', function (event) {
                        if (checkoutForm.checkValidity() && !placeOrderButton.disabled) {
                            placeOrderButton.disabled = true;
                            placeOrderButton.innerHTML = '<i class="fa-solid fa-spinner fa-spin"></i> Đang xử lý...';
                        }
                    });
                }
            });
        </script>
    </body>
</html>