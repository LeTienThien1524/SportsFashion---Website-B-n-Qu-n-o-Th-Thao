<%-- 
    Document   : add_category
    Created on : Oct 23, 2025, 12:15:22 AM
    Author     : Le Tien Thien
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="vi">
    <head>
        <meta charset="UTF-8">
        <title>Thêm Danh mục - Sports Fashion</title>
        <link rel="icon" href="../assets/image/Logo_Sports_Fashion.png"/>
        <link rel="stylesheet" href="../assets/css/admin.css">
        <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.0/css/all.min.css"/>
    </head>
    <body>
        <div class="admin-container">
            <jsp:include page="header.jsp" />

            <main class="admin-main">
                <header class="admin-topbar">
                    <h1>➕ Thêm Danh Mục Mới</h1>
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
                    <form action="manage-category" method="POST" class="admin-form">
                        <input type="hidden" name="action" value="doAdd">

                        <div class="form-group">
                            <label for="maDM">Mã danh mục (Varchar):</label>
                            <input type="text" id="maDM" name="maDM" required placeholder="Ví dụ: DM001">
                        </div>
                        <div class="form-group">
                            <label for="tenDM">Tên danh mục:</label>
                            <input type="text" id="tenDM" name="tenDM" required>
                        </div>
                        <div class="form-group">
                            <label for="maDMCha">Danh mục cha:</label>
                            <select id="maDMCha" name="maDMCha">
                                <option value="">-- (Là danh mục gốc) --</option>
                                <c:forEach var="pcat" items="${ALL_CATEGORIES}">
                                    <option value="${pcat.maDM}">${pcat.tenDM}</option>
                                </c:forEach>
                            </select>
                        </div>

                        <div class="form-actions">
                            <button type="submit" class="btn btn-primary">Lưu</button>
                            <a href="<c:url value='/admin/manage-category'/>" class="btn btn-secondary">Hủy</a>
                        </div>
                    </form>
                </section>
            </main>

            <jsp:include page="footer.jsp" />
        </div>
    </body>
</html>