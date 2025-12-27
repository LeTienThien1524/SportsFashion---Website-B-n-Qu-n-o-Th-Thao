<%-- 
    Document   : add_user
    Created on : Oct 23, 2025, 12:08:06 AM
    Author     : Le Tien Thien
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="vi">
    <head>
        <meta charset="UTF-8">
        <title>Thêm Người dùng - Sports Fashion</title>
        <link rel="icon" href="../assets/image/Logo_Sports_Fashion.png"/>
        <link rel="stylesheet" href="../assets/css/admin.css">
        <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.0/css/all.min.css"/>
    </head>
    <body>
        <div class="admin-container">
            <jsp:include page="header.jsp" />

            <main class="admin-main">
                <header class="admin-topbar">
                    <h1>➕ Thêm Người Dùng Mới</h1>
                    <div class="user-info"><span>${sessionScope.currentUser.tenND}</span></div>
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
                    <form action="manage-user" method="POST" class="admin-form">
                        <input type="hidden" name="action" value="doAdd">

                        <div class="form-group">
                            <label for="tenND">Tên người dùng:</label>
                            <input type="text" id="tenND" name="tenND" required>
                        </div>
                        <div class="form-group">
                            <label for="matKhau">Mật khẩu:</label>
                            <input type="password" id="matKhau" name="matKhau" required>
                        </div>
                        <div class="form-group">
                            <label for="email">Email:</label>
                            <input type="email" id="email" name="email" required>
                        </div>
                        <div class="form-group">
                            <label for="soDienThoai">Điện thoại:</label>
                            <input type="tel" id="soDienThoai" name="soDienThoai">
                        </div>
                        <div class="form-group">
                            <label for="diaChi">Địa chỉ:</label>
                            <textarea id="diaChi" name="diaChi"></textarea>
                        </div>
                        <div class="form-group">
                            <label for="quyen">Quyền:</label>
                            <select id="quyen" name="quyen">
                                <option value="Khách hàng">Khách hàng</option>
                                <option value="Admin">Admin</option>
                            </select>
                        </div>

                        <div class="form-actions">
                            <button type="submit" class="btn btn-primary">Lưu</button>
                            <a href="<c:url value='/admin/manage-user'/>" class="btn btn-secondary">Hủy</a>
                        </div>
                    </form>
                </section>
            </main>

            <jsp:include page="footer.jsp" />
        </div>
    </body>
</html>