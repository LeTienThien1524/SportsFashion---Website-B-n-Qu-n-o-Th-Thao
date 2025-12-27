<%-- 
    Document   : error
    Created on : Nov 16, 2025, 3:42:08 AM
    Author     : Le Tien Thien
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<%-- Đặt isErrorPage="true" để trang này có thể truy cập biến "exception" (nếu bạn cần) --%>
<%@page isErrorPage="true" %> 

<!DOCTYPE html>
<html lang="vi">
    <head>
        <meta charset="UTF-8">
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
        <title>Đã xảy ra lỗi - SPORTS FASHION</title>
        <link rel="icon" href="<c:url value='/assets/image/Logo_Sports_Fashion.png' />"/>
        <link href="<c:url value='/assets/css/style.css' />" rel="stylesheet" type="text/css"/>
        <link rel="stylesheet"
              href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.2/css/all.min.css"
              crossorigin="anonymous" referrerpolicy="no-referrer"/>

        <style>
            .error-container {
                text-align: center;
                padding: 80px 20px;
                min-height: 60vh; /* Đảm bảo nội dung nằm giữa header và footer */
                display: flex;
                flex-direction: column;
                justify-content: center;
                align-items: center;
            }
            .error-icon {
                font-size: 6rem; /* Icon lớn */
                color: #e74c3c; /* Màu đỏ báo lỗi */
                margin-bottom: 25px;
            }
            .error-container h1 {
                font-size: 2.5rem;
                margin-bottom: 15px;
                color: #333;
            }
            .error-container p {
                font-size: 1.2rem;
                color: #555;
                margin-bottom: 30px;
            }
            /* Tạo một nút quay về trang chủ (giả sử bạn có class .btn) */
            .btn-home {
                display: inline-block;
                padding: 12px 25px;
                background-color: #333; /* Màu nút chính của bạn */
                color: #fff;
                text-decoration: none;
                border-radius: 5px;
                font-weight: bold;
                transition: background-color 0.3s ease;
            }
            .btn-home:hover {
                background-color: #555;
            }
        </style>
    </head>
    <body>

        <%@ include file="includes/header.jsp" %>

        <main>
            <div class="error-container">
                <div class="error-icon">
                    <i class="fa-solid fa-triangle-exclamation"></i>
                </div>
                <h1>Rất tiếc! Đã có lỗi xảy ra.</h1>
                <p>Hệ thống của chúng tôi đang gặp sự cố. Vui lòng quay lại sau.</p>

                <a href="<c:url value='/home' />" class="btn-home">
                    <i class="fa-solid fa-house"></i> Quay về Trang chủ
                </a>
            </div>

            <%-- 
            PHẦN CHO LẬP TRÌNH VIÊN (DEBUG)
            Bạn có thể bỏ phần này đi khi deploy sản phẩm thật.
            Để xem lỗi, hãy bỏ comment khối <pre> bên dưới.
            --%>
        </main>

        <%@ include file="includes/footer.jsp" %>

    </body>
</html>
