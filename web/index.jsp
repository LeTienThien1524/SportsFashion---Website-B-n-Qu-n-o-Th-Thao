<%-- 
    Document   : index
    Created on : Oct 14, 2025, 10:52:56?PM
    Author     : Le Tien Thien
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<fmt:setLocale value="vi_VN" />

<!DOCTYPE html>
<html lang="vi">
    <head>
        <meta charset="UTF-8">
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
        <title>SPORTS FASHION - Shop Quần Áo Thể Thao</title>
        <link rel="icon" href="<c:url value='/assets/image/Logo_Sports_Fashion.png' />"/>
        <link href="<c:url value='/assets/css/style.css' />" rel="stylesheet" type="text/css"/>
        <link rel="stylesheet"
              href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.2/css/all.min.css"
              crossorigin="anonymous" referrerpolicy="no-referrer"/>
    </head>
    <body>

        <%@ include file="includes/header.jsp" %>

        <main>
            <section class="banner-slider">
                <div class="slides">
                    <img src="<c:url value='/assets/image/Banner1.png' />" alt="Banner 1" class="active" />
                    <img src="<c:url value='/assets/image/Banner2.png' />" alt="Banner 2" />
                    <img src="<c:url value='/assets/image/Banner3.png' />" alt="Banner 3" />
                    <img src="<c:url value='/assets/image/Banner4.png' />" alt="Banner 4" />
                </div>
                <button class="prev">&#10094;</button>
                <button class="next">&#10095;</button>
                <div class="dots"></div>
            </section>

            <section class="featured-categories">
                <h2>🏆 DANH MỤC NỔI BẬT 🏆</h2>
                <div class="category-grid">
                    <%-- 
                      Lưu ý: Link ở đây trỏ về /category (Servlet Landing Page)
                      là chính xác, không cần sửa.
                    --%>
                    <c:forEach items="${listFeaturedCategories}" var="fc">
                        <a href="<c:url value='/category?cid=${fc.maDM}' />" class="category-card">
                            <c:choose>
                                <c:when test="${fc.tenDM == 'Bóng đá'}">
                                    <img src="<c:url value='/assets/image/Danh_muc_bong_da.jpg' />" alt="Bóng đá" />
                                </c:when>
                                <c:when test="${fc.tenDM == 'Bóng rổ'}">
                                    <img src="<c:url value='/assets/image/Danh_muc_bong_ro.jpg' />" alt="Bóng rổ" />
                                </c:when>
                                <c:when test="${fc.tenDM == 'Cầu lông'}">
                                    <img src="<c:url value='/assets/image/Danh_muc_cau_long.jpg' />" alt="Cầu lông" />
                                </c:when>
                                <c:when test="${fc.tenDM == 'Pickleball'}">
                                    <img src="<c:url value='/assets/image/Danh_muc_pickleball.jpg' />" alt="Pickleball" />
                                </c:when>
                                <c:otherwise>
                                    <img src="<c:url value='/assets/image/default_category.png' />" alt="${fc.tenDM}" />
                                </c:otherwise>
                            </c:choose>

                            <h3>${fc.tenDM}</h3>
                        </a>
                    </c:forEach>
                </div>
            </section>

            <section class="product-section">
                <h2>🆕 SẢN PHẨM MỚI 🆕</h2>
                <div class="product-grid">
                    <c:forEach items="${listNewProducts}" var="p">
                        <div class="product-card">
                            <img
                                src="<c:url value='/assets/image/${p.hinhAnh}' />"
                                alt="${p.tenSP}"
                                />
                            <div class="product-info">
                                <h4>${p.tenSP}</h4>
                                <p class="price"><fmt:formatNumber value="${p.gia}" type="currency" currencySymbol="₫" groupingUsed="true" maxFractionDigits="0" /></p>
                                <div class="product-actions">

                                    <%-- ===== SỬA 1 ===== --%>
                                    <a href="<c:url value='/product_detail?pid=${p.maSP}' />" class="btn-detail">Xem chi tiết</a>

                                    <a href="#" class="btn-add" 
                                       data-id="${p.maSP}" 
                                       data-name="${p.tenSP}" 
                                       data-price="<fmt:formatNumber value='${p.gia}' type='currency' currencySymbol='₫' groupingUsed='true' maxFractionDigits='0' />"
                                       data-img="<c:url value='/assets/image/${p.hinhAnh}' />">
                                        Thêm vào giỏ
                                    </a>
                                </div>
                            </div>
                        </div>
                    </c:forEach>
                </div>
            </section>

            <section class="product-section">
                <h2>🔥 SẢN PHẨM BÁN CHẠY 🔥</h2>

                <c:forEach items="${bestSellingMap}" var="entry">
                    <div class="category">
                        <h3>${entry.key.tenDM}</h3>
                        <div class="product-grid">

                            <c:forEach items="${entry.value}" var="p">
                                <div class="product-card">
                                    <img
                                        src="<c:url value='/assets/image/${p.hinhAnh}' />"
                                        alt="${p.tenSP}"
                                        />
                                    <div class="product-info">
                                        <h4>${p.tenSP}</h4>
                                        <p class="price"><fmt:formatNumber value="${p.gia}" type="currency" currencySymbol="₫" groupingUsed="true" maxFractionDigits="0" /></p>
                                        <div class="product-actions">

                                            <%-- ===== SỬA 2 ===== --%>
                                            <a href="<c:url value='/product_detail?pid=${p.maSP}' />" class="btn-detail">Xem chi tiết</a>

                                            <a href="#" class="btn-add" 
                                               data-id="${p.maSP}" 
                                               data-name="${p.tenSP}" 
                                               data-price="<fmt:formatNumber value='${p.gia}' type='currency' currencySymbol='₫' groupingUsed='true' maxFractionDigits='0' />"
                                               data-img="<c:url value='/assets/image/${p.hinhAnh}' />">
                                                Thêm vào giỏ
                                            </a>
                                        </div>
                                    </div>
                                </div>
                            </c:forEach>

                        </div>
                    </div>
                </c:forEach>
            </section>

            <section class="flash-sale">
                <h2>⚡ FLASH SALE HÔM NAY ⚡</h2>
                <div class="countdown">Kết thúc sau: 07:59:59</div>

                <div class="flash-sale-products">

                    <c:forEach items="${listFlashSale}" var="p">
                        <div class="product-card">
                            <img src="<c:url value='/assets/image/${p.hinhAnh}' />" alt="${p.tenSP}" />
                            <div class="product-info">
                                <h4>${p.tenSP}</h4>
                                <p class="price">
                                    <%-- <del><fmt:formatNumber value="${p.giaGoc}" ... /></del> --%>
                                    <span class="sale"><fmt:formatNumber value="${p.gia}" type="currency" currencySymbol="₫" groupingUsed="true" maxFractionDigits="0" /></span>
                                </p>
                                <div class="product-actions">

                                    <%-- ===== SỬA 3 ===== --%>
                                    <a href="<c:url value='/product_detail?pid=${p.maSP}' />" class="btn-detail">Xem chi tiết</a>

                                    <a href="#" class="btn-add" 
                                       data-id="${p.maSP}" 
                                       data-name="${p.tenSP}" 
                                       data-price="<fmt:formatNumber value='${p.gia}' type='currency' currencySymbol='₫' groupingUsed='true' maxFractionDigits='0' />"
                                       data-img="<c:url value='/assets/image/${p.hinhAnh}' />">
                                        Thêm vào giỏ
                                    </a>
                                </div>
                            </div>
                        </div>
                    </c:forEach>

                </div>
            </section>
        </main>

        <div id="quickViewModal" class="modal">
            <div class="modal-content">
                <span class="close-modal">&times;</span>

                <div class="modal-body">
                    <div class="modal-img">
                        <img id="modal-img" src="" alt="Product Image">
                    </div>

                    <div class="modal-info">
                        <h3 id="modal-name">Tên sản phẩm</h3>
                        <p id="modal-price" class="price">0₫</p>

                        <form action="cart" method="GET" id="addToCartForm">
                            <input type="hidden" name="action" value="add">
                            <input type="hidden" name="pid" id="modal-pid">

                            <%-- CHỌN SIZE (TẢI ĐỘNG VÀ HIỂN THỊ DẠNG NÚT BẤM) --%>
                            <div class="form-group">
                                <label>Chọn Size:</label>
                                <div id="sizeOptions" class="size-selection-control">
                                    <span class="loading-text">Đang tải size...</span>
                                </div>
                                <input type="hidden" name="size" id="selectedSizeInput"> 
                            </div>

                            <%-- CHỌN SỐ LƯỢNG (DẠNG NÚT TĂNG GIẢM) --%>
                            <div class="form-group">
                                <label>Số lượng:</label>
                                <div class="quantity-control">
                                    <button type="button" class="qty-btn minus-btn" data-action="decrease">-</button>
                                    <input type="number" name="quantity" id="quantity" value="1" min="1" required>
                                    <button type="button" class="qty-btn plus-btn" data-action="increase">+</button>
                                </div>
                            </div>

                            <p id="dynamic-error" class="error-message" style="display: none;"></p>

                            <button type="submit" class="btn-confirm-add" name="purchaseType" value="cart">
                                <i class="fa-solid fa-cart-plus"></i> Xác nhận thêm
                            </button>
                        </form>
                    </div>
                </div>
            </div>
        </div>

        <%@ include file="includes/footer.jsp" %>

        <script src="<c:url value='/assets/js/script.js' />" type="text/javascript"></script>
    </body>
</html>