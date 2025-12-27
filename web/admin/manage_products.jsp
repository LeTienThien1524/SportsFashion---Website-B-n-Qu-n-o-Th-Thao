<%-- 
    Document   : qlsanpham
    Created on : Oct 7, 2025, 6:13:18 PM
    Author     : Le Tien Thien
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<fmt:setLocale value="vi_VN"/>
<!DOCTYPE html>
<html lang="vi">
    <head>
        <meta charset="UTF-8">
        <title>Quản lý Sản phẩm - Sports Fashion</title>
        <link rel="icon" href="../assets/image/Logo_Sports_Fashion.png"/>
        <link rel="stylesheet" href="../assets/css/admin.css">
        <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.0/css/all.min.css"/>
    </head>
    <body>
        <div class="admin-container">
            <jsp:include page="header.jsp" />

            <main class="admin-main">
                <header class="admin-topbar">
                    <h1>👕 Quản lý Sản Phẩm</h1>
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
                        <h2>Danh sách sản phẩm</h2>

                        <form action="<c:url value='/admin/manage-product'/>" method="GET" class="search-form">
                            <input type="hidden" name="action" value="search">
                            <input type="text" name="query" placeholder="Tìm tên sản phẩm..." value="${param.query}">
                            <button type="submit"><i class="fa-solid fa-search"></i></button>
                        </form>

                        <a href="<c:url value='/admin/manage-product?action=add'/>" class="btn btn-primary">
                            <i class="fa-solid fa-plus"></i> Thêm sản phẩm mới
                        </a>
                    </div>

                    <div class="table-wrapper"> 
                        <table>
                            <thead>
                                <tr>
                                    <th>Mã SP</th>
                                    <th>Tên SP</th>
                                    <th>Mã DM</th>
                                    <th>Giá</th>
                                    <th>Tổng SL</th>
                                    <th>Mô tả</th>
                                    <th>Hình ảnh</th>
                                    <th>Hành động</th>
                                </tr>
                            </thead>
                            <tbody>
                                <c:choose>
                                    <c:when test="${not empty PROD_LIST}">
                                        <c:forEach var="prod" items="${PROD_LIST}">
                                            <tr>
                                                <td>${prod.maSP}</td>
                                                <td>${prod.tenSP}</td>
                                                <td>${prod.maDM}</td>
                                                <td><fmt:formatNumber value="${prod.gia}" type="currency"/></td>
                                                <td>${prod.tongSL}</td>
                                                <td>${prod.moTa}</td>
                                                <td>
                                                    <img src="<c:url value='../assets/image/${prod.hinhAnh}'/>" alt="${prod.tenSP}" width="60">
                                                </td>
                                                <td class="actions">
                                                    <a href="<c:url value='/admin/manage-product?action=edit&id=${prod.maSP}'/>" class="btn btn-edit">
                                                        <i class="fa-solid fa-pen"></i> Sửa
                                                    </a>
                                                    <form action="manage-product" method="POST" onsubmit="return confirm('Bạn có chắc muốn xóa sản phẩm này?');">
                                                        <input type="hidden" name="action" value="doDelete">
                                                        <input type="hidden" name="id" value="${prod.maSP}">
                                                        <button type="submit" class="btn btn-delete">
                                                            <i class="fa-solid fa-trash"></i> Xóa
                                                        </button>
                                                    </form>
                                                </td>
                                            </tr>
                                        </c:forEach>
                                    </c:when>
                                    <c:otherwise>
                                        <tr>
                                            <td colspan="7" style="text-align: center;">Không tìm thấy sản phẩm nào.</td>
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