<%-- 
    Document   : register
    Created on : Oct 14, 2025, 10:53:22?PM
    Author     : Le Tien Thien
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="vi">
    <head>
        <meta charset="UTF-8">
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
        <title>Đăng ký - SPORTS FASHION</title>
        <link rel="icon" href="assets/image/Logo_Sports_Fashion.png"/>
        <link href="assets/css/style.css" rel="stylesheet" type="text/css"/>
        <link rel="stylesheet"
              href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.2/css/all.min.css"
              crossorigin="anonymous" referrerpolicy="no-referrer"/>
    </head>
    <body>

        <%@ include file="includes/header.jsp" %>

        <main>
            <div class="register-container">
                <h2>Đăng ký tài khoản</h2>

                <c:if test="${not empty errorMessage}">
                    <p class="error-message">${errorMessage}</p>
                </c:if>

                <form action="register" method="post">
                    <%-- ===== SỬA LỖI STICKY FORM TẠI ĐÂY ===== --%>
                    <input type="text" name="TenND" placeholder="Họ và tên" required value="${TenND_Input}">
                    <input type="password" name="MatKhau" placeholder="Mật khẩu" required>
                    <input type="email" name="Email" placeholder="Email" required value="${Email_Input}">
                    <input type="text" name="SoDienThoai" placeholder="Số điện thoại" required value="${SoDienThoai_Input}">
                    <input type="text" name="DiaChi" placeholder="Địa chỉ" required value="${DiaChi_Input}">

                    <button type="submit">Đăng ký</button>
                </form>
                <div class="login-link">
                    Đã có tài khoản? <a href="login">Đăng nhập ngay</a>
                </div>
            </div>
        </main>

        <%@ include file="includes/footer.jsp" %>

    </body>
</html>