<%-- 
    Document   : footer
    Created on : Oct 7, 2025, 6:18:03?PM
    Author     : Le Tien Thien
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib prefix = "c" uri = "http://java.sun.com/jsp/jstl/core" %>

<footer class="site-footer">
    <div class="footer-widgets">
        <div class="widget">
            <h4>Thông tin chung</h4>
            <p>Sports Fashion - Thời trang thể thao hiện đại</p>
            <p>Địa chỉ: Chung cư Ba Hàng A, 282 Lĩnh Nam, Hoàng Mai, Hà Nội</p>
            <p>Số điện thoại: 0338 213 328</p>
            <p>Email: info@sportsfashion.vn</p>
        </div>
        <div class="widget">
            <h4>Liên kết nhanh</h4>
            <ul>
                <li><a href="<c:url value='/home' />">Trang chủ</a></li>
                <li><a href="<c:url value='/product' />">Sản phẩm</a></li>
                <li><a href="<c:url value='/uudai.jsp' />">Ưu đãi</a></li>
                <li><a href="<c:url value='/gioithieu.jsp' />">Giới thiệu</a></li>
            </ul>
        </div>
        <div class="widget">
            <h4>Chính sách khách hàng</h4>
            <ul>
                <li><a href="<c:url value='/huongdanmuahang.jsp' />">Hướng dẫn mua hàng</a></li>
                <li><a href="<c:url value='/chinhsachvanchuyen.jsp' />">Chính sách vận chuyển</a></li>
                <li><a href="<c:url value='/chinhsachdoitra.jsp' />">Chính sách đổi trả</a></li>
                <li><a href="<c:url value='/thanhtoangiaohang.jsp' />">Thanh toán & giao hàng</a></li>
            </ul>
        </div>
        <div class="widget">
            <h4>Phương thức thanh toán</h4>
            <div class="payment-icons">
                <i class="fab fa-cc-visa"></i>
                <i class="fab fa-cc-mastercard"></i>
                <i class="fas fa-mobile-alt"></i>
                <i class="fas fa-wallet"></i>
            </div>
            <h4>Mạng xã hội</h4>
            <div class="social-icons">
                <a href="https://www.facebook.com/thien.leht.9" target="_blank" title="Facebook"><i class="fab fa-facebook-f"></i></a>
                <a href="https://www.instagram.com/tienthien1524/" target="_blank" title="Instagram"><i class="fab fa-instagram"></i></a>
                <a href="https://www.tiktok.com/@ltt15022004" target="_blank" title="TikTok"><i class="fab fa-tiktok"></i></a>
                <a href="https://www.youtube.com/@thienle2201" target="_blank" title="YouTube"><i class="fab fa-youtube"></i></a>
            </div>
        </div>
    </div>

    <div class="footer-bottom">
        &copy; 2025 <strong>SPORTS FASHION</strong> — Bản quyền thuộc về <b>Lê Tiến Thiên</b>.
    </div>
</footer>
<button class="scroll-top"><i class="fa-solid fa-arrow-up"></i></button>
