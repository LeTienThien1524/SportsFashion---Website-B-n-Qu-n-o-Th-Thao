<%-- 
    Document   : order_success
    Created on : Nov 17, 2025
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
        <title>Đặt Hàng Thành Công - #${requestScope.order.maDH}</title>

        <link rel="icon" href="<c:url value='/assets/image/Logo_Sports_Fashion.png' />"/>
        <link href="<c:url value='/assets/css/style.css' />" rel="stylesheet" type="text/css"/>
        <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.2/css/all.min.css"/>
    </head>
    <body>

        <%@ include file="includes/header.jsp" %>

        <main>
            <div class="success-card">
                <div class="success-header">
                    <i class="fa-solid fa-check-circle"></i>
                    <h1>Đặt Hàng Thành Công!</h1>
                    <div class="order-ref">Mã đơn hàng: <strong>#${requestScope.order.maDH}</strong></div>
                </div>

                <div class="success-body">
                    <p class="thank-note">
                        Cảm ơn bạn đã mua sắm tại Sports Fashion.<br>
                        Thông tin chi tiết đơn hàng đã được gửi tới email của bạn.
                    </p>

                    <div class="info-grid">
                        <div class="info-box">
                            <h3><i class="fa-solid fa-truck"></i> Thông tin nhận hàng</h3>

                            <div class="info-row">
                                <span class="info-label">Người nhận:</span>
                                <span class="info-val">${requestScope.receiverName}</span>
                            </div>
                            <div class="info-row">
                                <span class="info-label">Điện thoại:</span>
                                <span class="info-val">${requestScope.shippingPhone}</span>
                            </div>
                            <div class="info-row" style="flex-direction: column; gap: 5px;">
                                <span class="info-label">Địa chỉ:</span>
                                <span class="info-val" style="text-align: left;">${requestScope.shippingAddress}</span>
                            </div>
                        </div>

                        <div class="info-box">
                            <h3><i class="fa-solid fa-credit-card"></i> Thanh toán</h3>

                            <div class="info-row">
                                <span class="info-label">Phương thức:</span>
                                <span class="info-val">
                                    ${requestScope.paymentMethod eq 'COD' ? 'Thanh toán khi nhận hàng (COD)' : 'Chuyển khoản ngân hàng (Bank)'}
                                </span>
                            </div>
                            <div class="info-row">
                                <span class="info-label">Trạng thái:</span>
                                <span class="info-val" style="color: #f57c00;">Chờ xử lý</span>
                            </div>
                            <hr style="margin: 10px 0; border: 0; border-top: 1px dashed #ddd;">
                            <div class="info-row" style="font-size: 16px;">
                                <span class="info-label" style="color: #333;">Tổng cộng:</span>
                                <span class="info-val" style="color: #d32f2f; font-size: 18px;">
                                    <fmt:formatNumber value="${requestScope.order.tongTien}" type="currency"/>
                                </span>
                            </div>

                            <c:if test="${requestScope.paymentMethod eq 'Bank'}">
                                <div style="margin-top: 10px; background: #fff3cd; padding: 10px; border-radius: 4px; font-size: 13px; color: #856404;">
                                    <i class="fa-solid fa-circle-info"></i> Vui lòng hoàn tất chuyển khoản để đơn hàng được giao đi sớm nhất.
                                </div>
                            </c:if>
                        </div>
                    </div>

                    <h3 style="font-size: 16px; margin-bottom: 15px; color: #333;">Sản phẩm đã đặt</h3>
                    <div class="product-list">
                        <c:forEach items="${requestScope.orderItems}" var="item">
                            <div class="product-item">
                                <img src="<c:url value='/assets/image/${item.hinhAnh}'/>" alt="${item.tenSP}" class="p-img">
                                <div class="p-info">
                                    <span class="p-name">${item.tenSP}</span>
                                    <span class="p-meta">Phân loại: ${item.size} | Số lượng: x${item.soLuong}</span>
                                </div>
                                <div class="p-price">
                                    <fmt:formatNumber value="${item.gia * item.soLuong}" type="currency"/>
                                </div>
                            </div>
                        </c:forEach>
                    </div>

                    <div class="action-buttons">
                        <a href="<c:url value='/home'/>" class="btn-action btn-secondary-outline">
                            <i class="fa-solid fa-arrow-left"></i> Tiếp tục mua sắm
                        </a>

                        <a href="<c:url value='/account?tab=orders'/>" class="btn-action btn-primary-fill">
                            Chi tiết đơn hàng <i class="fa-solid fa-file-invoice"></i>
                        </a>
                    </div>
                </div>
            </div>
        </main>

        <%@ include file="includes/footer.jsp" %>
    </body>
</html>