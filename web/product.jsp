<%-- 
    Document   : product
    Created on : Nov 16, 2025, 5:46:08?AM
    Author     : Le Tien Thien
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %> 
<fmt:setLocale value="vi_VN" />

<!DOCTYPE html>
<html lang="vi">
    <head>
        <meta charset="UTF-8">
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
        <title>Sản phẩm - SPORTS FASHION</title>
        <link rel="icon" href="<c:url value='/assets/image/Logo_Sports_Fashion.png' />"/>
        <link href="<c:url value='/assets/css/style.css' />" rel="stylesheet" type="text/css"/>
        <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.2/css/all.min.css"/>
    </head>
    <body>
        <%@ include file="includes/header.jsp" %>

        <main>
            <div class="page-container">
                <aside class="product-sidebar">
                    <form action="product" method="GET">
                        <c:if test="${not empty selectedCid}">
                            <input type="hidden" name="cid" value="${selectedCid}" />
                        </c:if>

                        <div class="filter-group all-products-link">
                            <a href="<c:url value='/product' />" class="${empty selectedCid ? 'active' : ''}">
                                <i class="fa-solid fa-border-all"></i> Tất cả sản phẩm
                            </a>
                        </div>

                        <div class="filter-group">
                            <h3><i class="fa-solid fa-dollar-sign"></i> Lọc theo giá</h3>
                            <div class="filter-options">
                                <label><input type="radio" name="priceRange" value="all" ${empty selectedPriceRange or selectedPriceRange == 'all' ? 'checked' : ''}> Tất cả mức giá</label>
                                <label><input type="radio" name="priceRange" value="under500" ${selectedPriceRange == 'under500' ? 'checked' : ''}> Dưới 500.000đ</label>
                                <label><input type="radio" name="priceRange" value="500to1m" ${selectedPriceRange == '500to1m' ? 'checked' : ''}> 500.000đ - 1.000.000đ</label>
                                <label><input type="radio" name="priceRange" value="1mto1m5" ${selectedPriceRange == '1mto1m5' ? 'checked' : ''}> 1.000.000đ - 1.500.000đ</label>
                                <label><input type="radio" name="priceRange" value="1m5to2m" ${selectedPriceRange == '1m5to2m' ? 'checked' : ''}> 1.500.000đ - 2.000.000đ</label>
                                <label><input type="radio" name="priceRange" value="over2m" ${selectedPriceRange == 'over2m' ? 'checked' : ''}> Trên 2.000.000đ</label>
                            </div>
                        </div>

                        <%-- SỬA LỖI LỌC SIZE QUẦN ÁO --%>
                        <div class="filter-group">
                            <h3><i class="fa-solid fa-shirt"></i> Size Quần Áo</h3>
                            <div class="filter-options" id="clothing-size-filter">
                                <c:forEach var="size" items="${['S', 'M', 'L', 'XL', 'XXL']}">
                                    <%-- Logic kiểm tra chính xác --%>
                                    <c:set var="isChecked" value="false" />
                                    <c:if test="${not empty selectedSizes}">
                                        <c:forEach items="${selectedSizes}" var="s">
                                            <c:if test="${s eq size}"> <c:set var="isChecked" value="true" /> </c:if>
                                        </c:forEach>
                                    </c:if>

                                    <label>
                                        <input type="checkbox" name="size" value="${size}" ${isChecked ? 'checked' : ''}>
                                        ${size}
                                    </label>
                                </c:forEach>
                            </div>
                        </div>

                        <%-- SỬA LỖI LỌC SIZE GIÀY --%>
                        <div class="filter-group">
                            <h3><i class="fa-solid fa-shoe-prints"></i> Size Giày</h3>
                            <div class="filter-options" id="shoe-size-filter">
                                <c:forEach var="size" items="${[36, 37, 38, 39, 40, 41, 42, 43, 44]}">
                                    <%-- Logic kiểm tra chính xác --%>
                                    <c:set var="isChecked" value="false" />
                                    <c:if test="${not empty selectedSizes}">
                                        <c:forEach items="${selectedSizes}" var="s">
                                            <%-- Chuyển size về chuỗi để so sánh --%>
                                            <c:if test="${s eq size.toString()}"> <c:set var="isChecked" value="true" /> </c:if>
                                        </c:forEach>
                                    </c:if>

                                    <label>
                                        <input type="checkbox" name="size" value="${size}" ${isChecked ? 'checked' : ''}>
                                        ${size}
                                    </label>
                                </c:forEach>
                            </div>
                        </div>

                        <button type="submit" class="btn-filter">Lọc sản phẩm</button>
                        <a href="<c:url value='/product'><c:param name='cid' value='${selectedCid}'/></c:url>" class="btn-clear-filter">
                                Xóa bộ lọc (Giá/Size)
                            </a>
                        </form>
                    </aside>

                <%-- PHẦN HIỂN THỊ SẢN PHẨM GIỮ NGUYÊN --%>
                <section class="product-main">
                    <h2>
                        <c:if test="${empty selectedCid}">Tất cả sản phẩm</c:if>
                        <c:if test="${not empty selectedCid}">
                            <c:forEach items="${listCategoriesForFilter}" var="cat">
                                <c:if test="${cat.maDM == selectedCid}">${cat.tenDM}</c:if>
                            </c:forEach>
                        </c:if>
                    </h2>

                    <c:if test="${empty listProducts}">
                        <p style="font-size: 1.2rem; text-align: center; margin-top: 40px;">
                            <i class="fa-solid fa-magnifying-glass"></i><br><br>
                            Không tìm thấy sản phẩm nào phù hợp.
                        </p>
                    </c:if>

                    <div class="product-grid">
                        <c:forEach items="${listProducts}" var="p">
                            <div class="product-card">
                                <img src="<c:url value='/assets/image/${p.hinhAnh}' />" alt="${p.tenSP}" />
                                <div class="product-info">
                                    <h4>${p.tenSP}</h4>
                                    <p class="price"><fmt:formatNumber value="${p.gia}" type="currency" currencySymbol="₫" groupingUsed="true" maxFractionDigits="0" /></p>
                                    <div class="product-actions">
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

                    <%-- PHÂN TRANG GIỮ NGUYÊN --%>
                    <c:if test="${totalPages > 1}">
                        <div class="pagination">
                            <c:url value="/product" var="prevLink">
                                <c:param name="cid" value="${selectedCid}"/>
                                <c:param name="priceRange" value="${selectedPriceRange}"/>
                                <c:forEach var="s" items="${selectedSizes}"><c:param name="size" value="${s}"/></c:forEach>
                                <c:param name="page" value="${currentPage - 1}"/>
                            </c:url>
                            <a href="${currentPage > 1 ? prevLink : '#'}" class="${currentPage == 1 ? 'disabled' : ''}"><i class="fa-solid fa-angle-left"></i></a>

                            <c:forEach begin="1" end="${totalPages}" var="i">
                                <c:url value="/product" var="pageLink">
                                    <c:param name="cid" value="${selectedCid}"/>
                                    <c:param name="priceRange" value="${selectedPriceRange}"/>
                                    <c:forEach var="s" items="${selectedSizes}"><c:param name="size" value="${s}"/></c:forEach>
                                    <c:param name="page" value="${i}"/>
                                </c:url>
                                <a href="${pageLink}" class="${currentPage == i ? 'active' : ''}">${i}</a>
                            </c:forEach>

                            <c:url value="/product" var="nextLink">
                                <c:param name="cid" value="${selectedCid}"/>
                                <c:param name="priceRange" value="${selectedPriceRange}"/>
                                <c:forEach var="s" items="${selectedSizes}"><c:param name="size" value="${s}"/></c:forEach>
                                <c:param name="page" value="${currentPage + 1}"/>
                            </c:url>
                            <a href="${currentPage < totalPages ? nextLink : '#'}" class="${currentPage == totalPages ? 'disabled' : ''}"><i class="fa-solid fa-angle-right"></i></a>
                        </div>
                    </c:if>
                </section>
            </div>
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