<%-- 
    Document   : login
    Created on : Oct 14, 2025, 10:53:12 PM
    Author     : Le Tien Thien
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="vi">
    <head>
        <meta charset="UTF-8">
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
        <title>Đăng nhập - SPORTS FASHION</title>
        <link rel="icon" href="assets/image/Logo_Sports_Fashion.png"/>
        <link href="assets/css/style.css" rel="stylesheet" type="text/css"/>
        <link rel="stylesheet"
              href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.2/css/all.min.css"
              crossorigin="anonymous" referrerpolicy="no-referrer"/>
    </head>
    <body>

        <%@ include file="includes/header.jsp" %>

        <main>
            <div class="login-container">
                <h2>Đăng nhập</h2>

                <c:if test="${not empty sessionScope.successMessage}">
                    <p class="success-message">${sessionScope.successMessage}</p>
                    <c:remove var="successMessage" scope="session"/>
                </c:if>

                <c:if test="${not empty errorMessage}">
                    <p class="error-message">${errorMessage}</p>
                </c:if>

                <form action="login" method="post">
                    <%-- ===== SỬA LỖI TẠI ĐÂY ===== --%>
                    <input type="email" name="Email" placeholder="Email" required value="${emailInput}">

                    <input type="password" name="MatKhau" placeholder="Mật khẩu" required>
                    <button type="submit">Đăng nhập</button>
                </form>
                <div class="register-link">
                    Chưa có tài khoản? <a href="register">Đăng ký ngay</a>
                </div>
            </div>
        </main>

        <%@ include file="includes/footer.jsp" %>

    </body>
</html>