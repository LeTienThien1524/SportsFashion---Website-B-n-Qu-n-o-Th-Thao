<%-- 
    Document   : order_detail
    Created on : Oct 23, 2025, 12:28:45 AM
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
        <title>Chi tiết Đơn hàng - Sports Fashion</title>
        <link rel="icon" href="../assets/image/Logo_Sports_Fashion.png"/>
        <link rel="stylesheet" href="../assets/css/admin.css">
        <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.0/css/all.min.css"/>
    </head>
    <body>
        <div class="admin-container">
            <jsp:include page="header.jsp" />

            <main class="admin-main">
                <header class="admin-topbar">
                    <h1>🧾 Chi Tiết Đơn Hàng: ${ORDER_DETAIL.maDH}</h1>
                    <div class="user-info"><span>${sessionScope.currentUser.tenND}</span></div>
                </header>

                <%-- ... (Đoạn Flash Message giữ nguyên) ... --%>
                <c:if test="${not empty sessionScope.FLASH_SUCCESS}">
                    <div class="flash-message flash-success">${sessionScope.FLASH_SUCCESS}</div>
                    <c:remove var="FLASH_SUCCESS" scope="session" />
                </c:if>
                <c:if test="${not empty sessionScope.FLASH_ERROR}">
                    <div class="flash-message flash-error">${sessionScope.FLASH_ERROR}</div>
                    <c:remove var="FLASH_ERROR" scope="session" />
                </c:if>

                <section class="admin-content">
                    <%--<a href="<c:url value='/admin/manage-order'/>" class="btn btn-secondary">&larr; Quay lại danh sách</a>--%>

                    <div class="order-details-container">

                        <div class="order-info-panel">
                            <h3>Thông tin chung</h3>
                            <p><strong>Mã khách hàng (MaND):</strong> ${ORDER_DETAIL.maND}</p>
                            <p><strong>Ngày đặt:</strong> <fmt:formatDate value="${ORDER_DETAIL.ngayDat}" pattern="dd-MM-yyyy HH:mm:ss"/></p>
                            <p><strong>Tổng tiền:</strong> <span class="text-danger"><fmt:formatNumber value="${ORDER_DETAIL.tongTien}" type="currency"/></span></p>

                            <hr style="border-top: 1px dashed #ccc; margin: 15px 0;">
                            <h3>Thông tin giao hàng</h3>
                            <p><strong>Người nhận:</strong> ${ORDER_DETAIL.tenNguoiNhan}</p>
                            <p><strong>SĐT:</strong> ${ORDER_DETAIL.soDienThoai}</p>
                            <p><strong>Địa chỉ:</strong> ${ORDER_DETAIL.diaChiGiaoHang}</p>
                            <p><strong>Thanh toán:</strong>  ${ORDER_DETAIL.phuongThucTT}</p>
                            <hr style="border-top: 1px dashed #ccc; margin: 15px 0;">
                            <form action="manage-order" method="POST" class="admin-form">
                                <input type="hidden" name="action" value="updateStatus">
                                <input type="hidden" name="maDH" value="${ORDER_DETAIL.maDH}">
                                <div class="form-group">
                                    <label for="trangThai">Cập nhật trạng thái:</label>
                                    <select id="trangThai" name="trangThai">
                                        <option value="Chờ xử lý" ${ORDER_DETAIL.trangThai == 'Chờ xử lý' ? 'selected' : ''}>Chờ xử lý</option>
                                        <option value="Đang giao" ${ORDER_DETAIL.trangThai == 'Đang giao' ? 'selected' : ''}>Đang giao</option>
                                        <option value="Đã giao" ${ORDER_DETAIL.trangThai == 'Đã giao' ? 'selected' : ''}>Đã giao</option>
                                        <option value="Đã hủy" ${ORDER_DETAIL.trangThai == 'Đã hủy' ? 'selected' : ''}>Đã hủy</option>
                                    </select>
                                </div>
                                <button type="submit" class="btn btn-primary">Cập nhật</button>
                            </form>
                        </div>

                        <div class="order-items-panel">
                            <h3>Chi tiết sản phẩm</h3>
                            <table>
                                <thead>
                                    <tr>
                                        <th>Mã SP</th>
                                        <th>Tên SP</th>
                                        <th>Size</th>
                                        <th>Số lượng</th>
                                        <th>Giá bán</th>
                                    </tr>
                                </thead>
                                <tbody>
                                    <c:forEach var="item" items="${ORDER_DETAIL.orderDetails}">
                                        <tr>
                                            <td>${item.maSP}</td>
                                            <td>${item.tenSP}</td>
                                            <td>${item.size}</td>
                                            <td>${item.soLuong}</td>
                                            <td><fmt:formatNumber value="${item.giaBan}" type="currency"/></td>
                                        </tr>
                                    </c:forEach>
                                </tbody>
                            </table>
                        </div>
                    </div>
                </section>
            </main>
            <jsp:include page="footer.jsp" />
        </div>
    </body>
</html>