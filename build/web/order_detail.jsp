<%-- 
    Document   : order_detail
    Created on : Nov 17, 2025, 8:11:31 AM
    Author     : Le Tien Thien
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<fmt:setLocale value="vi_VN"/>

<!DOCTYPE html>
<html lang="vi">
    <head>
        <meta charset="UTF-8">
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
        <title>Chi tiết ĐH ${order.maDH} - SPORTS FASHION</title>

        <link rel="icon" href="<c:url value='/assets/image/Logo_Sports_Fashion.png' />"/>
        <link href="<c:url value='/assets/css/style.css' />" rel="stylesheet" type="text/css"/>
        <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.2/css/all.min.css"/>
    </head>
    <body>
        <%@ include file="includes/header.jsp" %>

        <main>
            <div class="order-detail-container">

                <c:if test="${empty order}">
                    <h2 style="text-align: center; margin: 50px 0;">Không tìm thấy thông tin đơn hàng này.</h2>
                </c:if>

                <c:if test="${not empty order}">

                    <div class="detail-header">
                        <h1>Chi tiết Đơn hàng: <span class="order-id">${order.maDH}</span></h1>
                        <p class="order-date">Ngày đặt: <fmt:formatDate value="${order.ngayDat}" pattern="dd/MM/yyyy HH:mm"/></p>
                    </div>

                    <%-- SUMMARY & STATUS BAR --%>
                    <div class="order-summary-status">
                        <div class="status-box">
                            <p>Trạng thái</p>
                            <%-- Sử dụng class status-TênTrạngThái để áp dụng màu sắc --%>
                            <span class="status-label status-${order.trangThai}">${order.trangThai}</span>
                        </div>
                        <div class="total-box">
                            <p>Tổng thanh toán</p>
                            <span class="total-price"><fmt:formatNumber value="${order.tongTien}" type="currency" currencySymbol="₫" maxFractionDigits="0"/></span>
                        </div>
                    </div>

                    <div class="detail-content">

                        <%-- Cột 1: Thông tin giao hàng --%>
                        <div class="shipping-info-col">
                            <h2><i class="fa-solid fa-truck-fast"></i> Thông tin giao hàng</h2>
                            <div class="info-box">
                                <p><strong>Người nhận:</strong> ${shippingInfo.tenNguoiNhan}</p>
                                <p><strong>Điện thoại:</strong> ${shippingInfo.sdt}</p>
                                <p><strong>Địa chỉ:</strong> ${shippingInfo.diaChi}</p>
                                <p><strong>Phương thức TT:</strong> ${shippingInfo.phuongThucTT}</p>
                            </div>
                        </div>

                        <%-- Cột 2: Chi tiết sản phẩm --%>
                        <div class="product-detail-col">
                            <h2><i class="fa-solid fa-list-check"></i> Sản phẩm đã đặt</h2>

                            <div class="items-list">
                                <c:set var="tempSubtotal" value="0"/>
                                <c:forEach var="item" items="${order.orderDetails}">

                                    <%-- ĐÃ SỬA: item.gia -> item.giaBan --%>
                                    <c:set var="itemTotal" value="${item.giaBan * item.soLuong}"/>
                                    <c:set var="tempSubtotal" value="${tempSubtotal + itemTotal}"/>

                                    <div class="order-item-card">
                                        <img src="<c:url value='/assets/image/${item.hinhAnh}'/>" alt="${item.tenSP}">
                                        <div class="item-info">
                                            <h4>
                                                <a href="<c:url value='/product_detail?pid=${item.maSP}'/>" style="text-decoration: none; color: var(--dark-color);">
                                                    ${item.tenSP}
                                                </a>
                                            </h4>
                                            <div class="item-price-qty">
                                                <span>Size: ${item.size}</span>
                                                <span>SL: ${item.soLuong}</span>
                                                <%-- ĐÃ SỬA: item.gia -> item.giaBan --%>
                                                <span>Đơn giá: <fmt:formatNumber value="${item.giaBan}" type="currency" currencySymbol="₫" maxFractionDigits="0"/></span>
                                            </div>
                                        </div>
                                        <div class="item-subtotal">
                                            <fmt:formatNumber value="${itemTotal}" type="currency" currencySymbol="₫" maxFractionDigits="0"/>
                                        </div>
                                    </div>
                                </c:forEach>
                            </div>

                            <%-- FINAL SUMMARY --%>
                            <div class="detail-summary-final">
                                <div class="summary-line">
                                    <span class="label">Tạm tính:</span>
                                    <span class="value"><fmt:formatNumber value="${tempSubtotal}" type="currency" currencySymbol="₫" maxFractionDigits="0"/></span>
                                </div>
                                <div class="summary-line">
                                    <span class="label">Phí vận chuyển:</span>
                                    <span class="value"><fmt:formatNumber value="${shippingInfo.phiVanChuyen}" type="currency" currencySymbol="₫" maxFractionDigits="0"/></span>
                                </div>
                                <div class="summary-line final-total-line">
                                    <span class="label">Tổng thanh toán:</span>
                                    <span class="value"><fmt:formatNumber value="${order.tongTien}" type="currency" currencySymbol="₫" maxFractionDigits="0"/></span>
                                </div>
                            </div>
                        </div>
                    </div>

                    <div class="detail-actions">
                        <a href="<c:url value='/account?tab=orders'/>" class="btn btn-secondary-detail">
                            <i class="fa-solid fa-arrow-left"></i> Trở về
                        </a>

                        <%-- Nút Hủy chỉ xuất hiện nếu trạng thái là 'Chờ xử lý' --%>
                        <c:if test="${order.trangThai eq 'Chờ xử lý'}">
                            <%-- Dùng Form để gửi POST request --%>
                            <form action="<c:url value='/cancel_order'/>" method="POST" style="display:inline;" 
                                  onsubmit="return confirm('Bạn có chắc chắn muốn hủy đơn hàng này không?');">

                                <input type="hidden" name="maDH" value="${order.maDH}">

                                <button type="submit" class="btn-cancel-order">
                                    <i class="fa-solid fa-xmark"></i> Hủy Đơn hàng
                                </button>
                            </form>
                        </c:if>
                    </div>
                </c:if>
            </div>
        </main>

        <%@ include file="includes/footer.jsp" %>
    </body>
</html>