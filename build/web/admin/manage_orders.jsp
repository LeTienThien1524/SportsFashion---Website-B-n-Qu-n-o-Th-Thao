<%-- 
    Document   : qldonhang
    Created on : Oct 7, 2025, 6:13:43 PM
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
        <title>Quản lý Đơn hàng - Sports Fashion</title>
        <link rel="icon" href="../assets/image/Logo_Sports_Fashion.png"/>
        <link rel="stylesheet" href="../assets/css/admin.css">
        <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.0/css/all.min.css"/>
    </head>
    <body>
        <div class="admin-container">
            <jsp:include page="header.jsp" />

            <main class="admin-main">
                <header class="admin-topbar">
                    <h1>🛒 Quản lý Đơn Hàng</h1>
                    <div class="user-info">
                        <i class="fa-regular fa-user"></i>
                        <span>${sessionScope.currentUser.tenND}</span>
                        <button onclick="window.location.href = '../logout'" class="logout-btn">
                            <i class="fa-solid fa-right-from-bracket"></i> Đăng xuất
                        </button>
                    </div>
                </header>
                <%-- ===== ĐOẠN HIỂN THỊ THÔNG BÁO ===== --%>
                <c:if test="${not empty sessionScope.FLASH_SUCCESS}">
                    <div class="flash-message flash-success">
                        ${sessionScope.FLASH_SUCCESS}
                    </div>
                    <%-- Xóa thông báo sau khi hiển thị --%>
                    <c:remove var="FLASH_SUCCESS" scope="session" />
                </c:if>

                <c:if test="${not empty sessionScope.FLASH_ERROR}">
                    <div class="flash-message flash-error">
                        ${sessionScope.FLASH_ERROR}
                    </div>
                    <%-- Xóa thông báo sau khi hiển thị --%>
                    <c:remove var="FLASH_ERROR" scope="session" />
                </c:if>
                <section class="admin-content">

                    <div class="content-header">
                        <h2>Danh sách đơn hàng</h2>
                        <form action="<c:url value='/admin/manage-order'/>" method="GET" class="search-form">
                            <input type="hidden" name="action" value="search">
                            <input type="text" name="query" placeholder="Tìm mã ĐH, mã ND..." value="${param.query}">
                            <button type="submit"><i class="fa-solid fa-search"></i></button>
                        </form>
                    </div>

                    <div class="table-wrapper">
                        <table>
                            <thead>
                                <tr>
                                    <th>Mã ĐH</th>
                                    <th>Khách hàng</th>
                                    <th>Ngày đặt</th>
                                    <th>Phương thức TT</th>
                                    <th>Tổng tiền</th>
                                    <th>Trạng thái</th>
                                    <th>Hành động</th>
                                </tr>
                            </thead>
                            <tbody>
                                <c:choose>
                                    <c:when test="${not empty ORDER_LIST}">
                                        <c:forEach var="order" items="${ORDER_LIST}">
                                            <tr>
                                                <td>${order.maDH}</td>
                                                <td>${order.tenNguoiNhan}</td>
                                                <td><fmt:formatDate value="${order.ngayDat}" pattern="dd-MM-yyyy HH:mm"/></td>
                                                <td>${order.phuongThucTT}</td> <%-- Thêm cột này --%>
                                                <td><fmt:formatNumber value="${order.tongTien}" type="currency"/></td>
                                                <td>
                                                    <%-- Thêm màu cho trạng thái --%>
                                                    <span class="status-badge status-${order.trangThai}">${order.trangThai}</span>
                                                </td>
                                                <td class="actions">
                                                    <a href="<c:url value='/admin/manage-order?action=detail&id=${order.maDH}'/>" class="btn btn-edit">
                                                        <i class="fa-solid fa-eye"></i> Xem
                                                    </a>
                                                </td>
                                            </tr>
                                        </c:forEach>
                                    </c:when>
                                    <c:otherwise>
                                        <tr>
                                            <td colspan="6" style="text-align: center;">Không tìm thấy đơn hàng nào.</td>
                                        </tr>
                                    </c:otherwise>
                                </c:choose>
                            </tbody>
                        </table>
                    </div>
                </section>
            </main>

            <jsp:include page="footer.jsp" />
        </div>
    </body>
</html>