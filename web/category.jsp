<%-- 
    Document   : category
    Created on : Nov 16, 2025, 5:32:07?PM
    Author     : Le Tien Thien
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html lang="vi">
    <head>
        <meta charset="UTF-8">
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
        <title>${parentCategory.tenDM} - SPORTS FASHION</title>

        <link rel="icon" href="<c:url value='/assets/image/Logo_Sports_Fashion.png' />"/>
        <link href="<c:url value='/assets/css/style.css' />" rel="stylesheet" type="text/css"/>
        <link rel="stylesheet"
              href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.2/css/all.min.css"
              crossorigin="anonymous" referrerpolicy="no-referrer"/>
    </head>
    <body>

        <%@ include file="includes/header.jsp" %>

        <main>
            <section class="featured-categories" style="margin-top: 10px;">

                <h2>${parentCategory.tenDM}</h2>

                <div class="category-grid">

                    <c:if test="${empty subCategories}">
                        <p style="text-align: center; grid-column: 1 / -1;">
                            Danh mục này chưa có danh mục con.
                        </p>
                    </c:if>

                    <c:forEach items="${subCategories}" var="subCat">
                        <a href="<c:url value='/product?cid=${subCat.maDM}' />" class="category-card">

                            <%-- ===== KHỐI CHOOSE ĐÃ ĐƯỢC CẬP NHẬT ĐẦY ĐỦ ===== --%>
                            <c:choose>
                                <%-- Nhóm Môn Thể Thao --%>
                                <c:when test="${subCat.tenDM == 'Bóng đá'}">
                                    <img src="<c:url value='/assets/image/Danh_muc_bong_da.jpg' />" alt="Bóng đá" />
                                </c:when>
                                <c:when test="${subCat.tenDM == 'Bóng rổ'}">
                                    <img src="<c:url value='/assets/image/Danh_muc_bong_ro.jpg' />" alt="Bóng rổ" />
                                </c:when>
                                <c:when test="${subCat.tenDM == 'Bóng chuyền'}">
                                    <img src="<c:url value='/assets/image/Danh_muc_bong_chuyen.jpg' />" alt="Bóng chuyền" />
                                </c:when>
                                <c:when test="${subCat.tenDM == 'Cầu lông'}">
                                    <img src="<c:url value='/assets/image/Danh_muc_cau_long.jpg' />" alt="Cầu lông" />
                                </c:when>
                                <c:when test="${subCat.tenDM == 'Gym & Workout'}">
                                    <img src="<c:url value='/assets/image/Danh_muc_gym_workout.jpg' />" alt="Gym & Workout" />
                                </c:when>
                                <c:when test="${subCat.tenDM == 'Chạy bộ & Đi bộ'}">
                                    <img src="<c:url value='/assets/image/Danh_muc_chaybo_dibo.jpg' />" alt="Chạy bộ & Đi bộ" />
                                </c:when>
                                <c:when test="${subCat.tenDM == 'Pickleball'}">
                                    <img src="<c:url value='/assets/image/Danh_muc_pickleball.jpg' />" alt="Pickleball" />
                                </c:when>

                                <%-- Nhóm Thể Thao Nam --%>
                                <c:when test="${subCat.tenDM == 'Quần áo thể thao nam'}">
                                    <img src="<c:url value='/assets/image/Danh_muc_quanaothethao_nam.jpg' />" alt="Quần áo nam" />
                                </c:when>
                                <c:when test="${subCat.tenDM == 'Giày thể thao nam'}">
                                    <img src="<c:url value='/assets/image/Danh_muc_giaythethao_nam.jpg' />" alt="Giày nam" />
                                </c:when>

                                <%-- Nhóm Thể Thao Nữ --%>
                                <c:when test="${subCat.tenDM == 'Quần áo thể thao nữ'}">
                                    <img src="<c:url value='/assets/image/Danh_muc_quanaothethao_nu.jpg' />" alt="Quần áo nữ" />
                                </c:when>
                                <c:when test="${subCat.tenDM == 'Giày thể thao nữ'}">
                                    <img src="<c:url value='/assets/image/Danh_muc_giaythethao_nu.jpg' />" alt="Giày nữ" />
                                </c:when>

                                <%-- Nhóm Phụ Kiện --%>
                                <c:when test="${subCat.tenDM == 'Balo, túi thể thao'}">
                                    <img src="<c:url value='/assets/image/Danh_muc_balo_tui_thethao.jpg' />" alt="Balo, túi" />
                                </c:when>
                                <c:when test="${subCat.tenDM == 'Bình nước thể thao'}">
                                    <img src="<c:url value='/assets/image/Danh_muc_binhnuoc_thethao.jpg' />" alt="Bình nước" />
                                </c:when>
                                <c:when test="${subCat.tenDM == 'Tất thể thao'}">
                                    <img src="<c:url value='/assets/image/Danh_muc_tat_thethao.jpg' />" alt="Tất thể thao" />
                                </c:when>
                                <c:when test="${subCat.tenDM == 'Khăn, băng cổ tay'}">
                                    <img src="<c:url value='/assets/image/Danh_muc_khan_bangcotay.jpg' />" alt="Khăn, băng cổ tay" />
                                </c:when>

                                <%-- Mặc định --%>
                                <c:otherwise>
                                    <img src="<c:url value='/assets/image/default_category.png' />" alt="${subCat.tenDM}" />
                                </c:otherwise>
                            </c:choose>
                            <%-- ===== HẾT KHỐI CẬP NHẬT ===== --%>

                            <h3>${subCat.tenDM}</h3>
                        </a>
                    </c:forEach>
                </div>
            </section>
        </main>

        <%@ include file="includes/footer.jsp" %>
        <script src="<c:url value='/assets/js/script.js' />" type="text/javascript"></script>
    </body>
</html>