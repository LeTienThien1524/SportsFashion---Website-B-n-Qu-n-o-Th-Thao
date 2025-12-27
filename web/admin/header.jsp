<%-- 
    Document   : header
    Created on : Oct 20, 2025, 3:49:23 PM
    Author     : Le Tien Thien
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%
    // Lấy URI (đường dẫn) của request hiện tại để kiểm tra
    // Ví dụ: /YourProjectName/admin/manage-category
    // Hoặc: /YourProjectName/admin/manage_categories.jsp (nếu bị redirect)
    String currentURI = request.getRequestURI();
%>
<aside class="admin-sidebar">
    <div class="sidebar-header">
        <%-- Link đến Dashboard Servlet --%>
        <a href="<c:url value='/admin/dashboard'/>" class="sidebar-logo">
            <img src="../assets/image/Logo_Sports_Fashion.png" alt="SPORTS FASHION">
        </a>
    </div>
    <ul class="sidebar-menu">

        <%-- Link 1: Tới Servlet /admin/dashboard --%>
        <li><a href="<c:url value='/admin/dashboard'/>" 
               class="<%= (currentURI.contains("/admin/dashboard") || currentURI.contains("dashboard.jsp")) ? "active" : ""%>">
                <i class="fa-solid fa-gauge"></i> Dashboard
            </a>
        </li>

        <%-- Link 2: Tới Servlet /admin/manage-user --%>
        <li><a href="<c:url value='/admin/manage-user'/>" 
               class="<%= (currentURI.contains("/admin/manage-user") || currentURI.contains("manage_users.jsp")) ? "active" : ""%>">
                <i class="fa-solid fa-users"></i> Người dùng
            </a>
        </li>

        <%-- Link 3: Tới Servlet /admin/manage-category --%>
        <li><a href="<c:url value='/admin/manage-category'/>" 
               class="<%= (currentURI.contains("/admin/manage-category") || currentURI.contains("manage_categories.jsp")) ? "active" : ""%>">
                <i class="fa-solid fa-list"></i> Danh mục
            </a>
        </li>

        <%-- Link 4: Tới Servlet /admin/manage-product --%>
        <li><a href="<c:url value='/admin/manage-product'/>" 
               class="<%= (currentURI.contains("/admin/manage-product") || currentURI.contains("manage_products.jsp")) ? "active" : ""%>">
                <i class="fa-solid fa-shirt"></i> Sản phẩm
            </a>
        </li>

        <%-- Link 5: Tới Servlet /admin/manage-order --%>
        <li><a href="<c:url value='/admin/manage-order'/>" 
               class="<%= (currentURI.contains("/admin/manage-order") || currentURI.contains("manage_orders.jsp")) ? "active" : ""%>">
                <i class="fa-solid fa-cart-shopping"></i> Đơn hàng
            </a>
        </li>
    </ul>
</aside>