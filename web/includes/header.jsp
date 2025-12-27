<%-- 
    Document   : header
    Created on : Oct 7, 2025, 6:17:52?PM
    Author     : Le Tien Thien
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib prefix = "c" uri = "http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix = "fn" uri = "http://java.sun.com/jsp/jstl/functions" %>

<header class="site-header">
    <div class="header-top">
        <div class="logo">
            <a href="<c:url value='/home' />"> 
                <img src="<c:url value='/assets/image/Logo_Sports_Fashion.png' />" alt="SPORTS FASHION">
            </a>
        </div>

        <div class="search-bar">
            <form action="<c:url value='/search' />" method="get">
                <input type="text" name="keyword" required placeholder="Tìm kiếm sản phẩm, danh mục...">
                <button type="submit"><i class="fa-solid fa-magnifying-glass"></i></button>
            </form>
        </div>

        <div class="header-right">
            <a href="tel:0338213328" class="hotline">
                <i class="fa-solid fa-phone"></i><span>0338213328</span>
            </a>

            <a href="<c:url value='/cart' />" class="cart"> 
                <i class="fa-solid fa-cart-shopping"></i> 
                <span>Giỏ hàng</span> 

                <%-- Đọc tổng số lượng từ đối tượng Cart --%>
                <span class="cart-count">
                    ${empty sessionScope.cart.cartDetails ? 0 : fn:length(sessionScope.cart.cartDetails)}
                </span>
            </a>

            <c:choose>
                <c:when test="${not empty sessionScope.currentUser}">
                    <%-- 1. ĐÃ ĐĂNG NHẬP --%>
                    <div class="account-menu"> 
                        <a href="<c:url value='/account' />" class="account-link">
                            <i class="fa-regular fa-user"></i>
                            <%-- Đọc tên từ "currentUser" --%>
                            <span>${sessionScope.currentUser.tenND}</span>
                        </a>
                    </div>
                </c:when>

                <c:otherwise>
                    <%-- 2. CHƯA ĐĂNG NHẬP --%>
                    <a href="<c:url value='/login' />" class="account"> 
                        <i class="fa-regular fa-user"></i> <span>Tài khoản</span>
                    </a>
                </c:otherwise>
            </c:choose>

            <div class="language-switch">
                <select id="languageSelect">
                    <option value="vi" selected>VI</option>
                    <option value="en">EN</option>
                </select>
            </div>
        </div>
    </div>

    <%@ include file="navbar.jsp" %>
</header>