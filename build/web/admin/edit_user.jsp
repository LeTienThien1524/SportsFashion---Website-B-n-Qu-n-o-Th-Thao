<%-- 
    Document   : edit_user
    Created on : Oct 22, 2025, 3:12:26 AM
    Author     : Le Tien Thien
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="vi">
    <head>
        <meta charset="UTF-8">
        <title>Sửa Người dùng - Sports Fashion</title>
        <link rel="icon" href="../assets/image/Logo_Sports_Fashion.png"/>
        <link rel="stylesheet" href="../assets/css/admin.css">
        <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.0/css/all.min.css"/>
    </head>
    <body>
        <div class="admin-container">
            <jsp:include page="header.jsp" />

            <main class="admin-main">
                <header class="admin-topbar">
                    <h1>✏️ Chỉnh Sửa Người Dùng</h1>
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
                    <%-- ${USER} được đẩy sang từ Servlet --%>
                    <form action="manage-user" method="POST" class="admin-form">
                        <input type="hidden" name="action" value="doUpdate">
                        <input type="hidden" name="maND" value="${USER.maND}">

                        <div class="form-group">
                            <label for="tenND">Tên người dùng:</label>
                            <input type="text" id="tenND" name="tenND" value="${USER.tenND}" required>
                        </div>
                        <div class="form-group">
                            <label>Mật khẩu:</label>
                            <input type="password" value="********" disabled>
                            <small>Không thể thay đổi mật khẩu tại đây.</small>
                        </div>
                        <div class="form-group">
                            <label for="email">Email:</label>
                            <input type="email" id="email" name="email" value="${USER.email}" required>
                        </div>
                        <div class="form-group">
                            <label for="soDienThoai">Điện thoại:</label>
                            <input type="tel" id="soDienThoai" name="soDienThoai" value="${USER.soDienThoai}">
                        </div>
                        <div class="form-group">
                            <label for="diaChi">Địa chỉ:</label>
                            <textarea id="diaChi" name="diaChi">${USER.diaChi}</textarea>
                        </div>
                        <div class="form-group">
                            <label for="quyen">Quyền:</label>
                            <select id="quyen" name="quyen">
                                <option value="Khách hàng" ${USER.quyen == 'Khách hàng' ? 'selected' : ''}>Khách hàng</option>
                                <option value="Admin" ${USER.quyen == 'Admin' ? 'selected' : ''}>Admin</option>
                            </select>
                        </div>

                        <div class="form-actions">
                            <button type="submit" class="btn btn-primary">Cập nhật</button>
                            <a href="<c:url value='/admin/manage-user'/>" class="btn btn-secondary">Hủy</a>
                        </div>
                    </form>
                </section>
            </main>

            <jsp:include page="footer.jsp" />
        </div>
    </body>
</html>