<%-- 
    Document   : account
    Created on : Oct 20, 2025, 12:58:14 AM
    Author     : Le Tien Thien
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<fmt:setLocale value="vi_VN"/>

<!DOCTYPE html>
<html lang="vi">
    <head>
        <meta charset="UTF-8">
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
        <title>Tài khoản - Sports Fashion</title>
        <link rel="icon" href="<c:url value='/assets/image/Logo_Sports_Fashion.png' />"/>
        <link href="<c:url value='/assets/css/style.css' />" rel="stylesheet" type="text/css"/>
        <link rel="stylesheet"
              href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.2/css/all.min.css"
              crossorigin="anonymous" referrerpolicy="no-referrer"/>
    </head>
    <body>
        <%@ include file="includes/header.jsp" %>

        <main>
            <div class="page-container">

                <aside class="product-sidebar">
                    <%-- Dùng filter-group để đồng bộ khoảng cách và tiêu đề --%>
                    <div class="filter-group">
                        <h3>Tài khoản ${currentUser.tenND}</h3>

                        <%-- MENU BÊN TRÁI --%>
                        <ul id="menu" class="category-list">
                            <%-- 1. Hồ sơ cá nhân (Active khi không có param tab HOẶC tab='profile') --%>
                            <li class="${empty param.tab || param.tab == 'profile' ? 'active' : ''}" data-target="profile">
                                <a><i class="fa-solid fa-user-circle"></i> Hồ sơ cá nhân</a>
                            </li>

                            <%-- 2. Đơn hàng (Active khi tab='orders') --%>
                            <li class="${param.tab == 'orders' ? 'active' : ''}" data-target="orders">
                                <a><i class="fa-solid fa-list-check"></i> Đơn hàng của tôi</a>
                            </li>

                            <%-- 3. Bảo mật (Active khi tab='security') --%>
                            <li class="${param.tab == 'security' ? 'active' : ''}" data-target="security">
                                <a><i class="fa-solid fa-lock"></i> Bảo mật & Đăng xuất</a>
                            </li>
                        </ul>
                    </div>
                </aside>

                <section class="product-main">

                    <%-- Hiển thị thông báo (Flash Message) --%>
                    <c:if test="${not empty sessionScope.FLASH_SUCCESS}">
                        <div class="flash-message flash-success">
                            ${sessionScope.FLASH_SUCCESS}
                        </div>
                        <c:remove var="FLASH_SUCCESS" scope="session" />
                    </c:if>
                    <c:if test="${not empty sessionScope.FLASH_ERROR}">
                        <div class="flash-message flash-error">
                            ${sessionScope.FLASH_ERROR}
                        </div>
                        <c:remove var="FLASH_ERROR" scope="session" />
                    </c:if>

                    <%-- TAB 1: HỒ SƠ CÁ NHÂN --%>
                    <%-- Kiểm tra active dựa trên param --%>
                    <section id="profile" class="content-section ${empty param.tab || param.tab == 'profile' ? 'active' : ''}">
                        <h2>Thông tin cá nhân</h2>

                        <form action="<c:url value='/account'/>" method="post" autocomplete="off" class="account-form">
                            <input type="hidden" name="action" value="updateProfile">

                            <label>Họ tên:</label>
                            <input type="text" name="tenND" value="${currentUser.tenND}" required>

                            <label>Email:</label>
                            <input type="email" name="email" value="${currentUser.email}" required>

                            <label>Số điện thoại:</label>
                            <input type="text" name="soDienThoai" value="${currentUser.soDienThoai}">

                            <label>Địa chỉ:</label>
                            <textarea name="diaChi" rows="3">${currentUser.diaChi}</textarea>

                            <button type="submit" class="btn-filter">Cập nhật thông tin</button>
                        </form>
                    </section>

                    <%-- TAB 2: LỊCH SỬ ĐƠN HÀNG --%>
                    <%-- Kiểm tra active dựa trên param --%>
                    <section id="orders" class="content-section ${param.tab == 'orders' ? 'active' : ''}">
                        <h2>Lịch sử đơn hàng</h2>

                        <%-- THANH ĐIỀU HƯỚNG TRẠNG THÁI (FILTER) --%>
                        <div class="order-status-tabs">
                            <a href="<c:url value='/account?tab=orders&status=All'/>" 
                               class="status-tab ${currentStatus == 'All' ? 'active' : ''}">Tất cả</a>

                            <a href="<c:url value='/account?tab=orders&status=Chờ xử lý'/>" 
                               class="status-tab ${currentStatus == 'Chờ xử lý' ? 'active' : ''}">Chờ xử lý</a>

                            <a href="<c:url value='/account?tab=orders&status=Đang giao'/>" 
                               class="status-tab ${currentStatus == 'Đang giao' ? 'active' : ''}">Đang giao</a>

                            <a href="<c:url value='/account?tab=orders&status=Đã giao'/>" 
                               class="status-tab ${currentStatus == 'Đã giao' ? 'active' : ''}">Đã giao</a>

                            <a href="<c:url value='/account?tab=orders&status=Đã hủy'/>" 
                               class="status-tab ${currentStatus == 'Đã hủy' ? 'active' : ''}">Đã hủy</a>
                        </div>

                        <c:if test="${empty orderHistory}">
                            <p style="text-align: center; margin-top: 20px; color: #666;">
                                Không có đơn hàng nào trong mục này.
                            </p>
                        </c:if>
                        <c:if test="${not empty orderHistory}">
                            <table class="order-table">
                                <thead>
                                    <tr>
                                        <th>Mã ĐH</th>
                                        <th>Ngày đặt</th>
                                        <th>Tổng tiền</th>
                                        <th>Trạng thái</th>
                                        <th>Hành động</th>
                                    </tr>
                                </thead>
                                <tbody>
                                    <c:forEach var="order" items="${orderHistory}">
                                        <tr>
                                            <td>${order.maDH}</td>
                                            <td><fmt:formatDate value="${order.ngayDat}" pattern="dd-MM-yyyy"/></td>
                                            <td><fmt:formatNumber value="${order.tongTien}" type="currency"/></td>
                                            <td>${order.trangThai}</td>
                                            <td><a href="<c:url value='/order_detail?id=${order.maDH}'/>" class="btn-detail" style="padding: 5px 10px;"><i class="fa-solid fa-eye"></i> Xem</a></td>
                                        </tr>
                                    </c:forEach>
                                </tbody>
                            </table>
                        </c:if>
                    </section>

                    <%-- TAB 3: BẢO MẬT --%>
                    <%-- Kiểm tra active dựa trên param --%>
                    <section id="security" class="content-section ${param.tab == 'security' ? 'active' : ''}">
                        <h2>Bảo mật tài khoản</h2>

                        <form action="<c:url value='/account'/>" method="post" autocomplete="off" class="account-form" style="margin-bottom: 20px;">
                            <input type="hidden" name="action" value="changePassword">

                            <label>Mật khẩu hiện tại:</label>
                            <input type="password" name="currentPassword" required>

                            <label>Mật khẩu mới:</label>
                            <input type="password" name="newPassword" required>

                            <label>Xác nhận mật khẩu mới:</label>
                            <input type="password" name="confirmPassword" required>

                            <button type="submit" class="btn-filter">Đổi mật khẩu</button>
                        </form>

                        <hr style="border: 0; border-top: 1px solid var(--border-color); margin: 20px 0;">

                        <form action="<c:url value='/logout'/>" method="get" style="display:inline;">
                            <button type="submit" class="btn-filter btn-logout">
                                <i class="fa-solid fa-right-from-bracket"></i> Đăng xuất
                            </button>
                        </form>
                    </section>
                </section>
            </div>
        </main>

        <%@ include file="includes/footer.jsp" %>

        <script>
            // Đoạn script này giữ nguyên để chuyển tab mượt mà khi click menu bên trái
            document.querySelectorAll('#menu li').forEach(item => {
                item.addEventListener('click', () => {
                    document.querySelectorAll('#menu li').forEach(i => i.classList.remove('active'));
                    document.querySelectorAll('.content-section').forEach(sec => sec.classList.remove('active'));
                    item.classList.add('active');
                    document.getElementById(item.dataset.target).classList.add('active');
                });
            });

            // Script bổ trợ: Đảm bảo JS cũng nhận diện đúng tab khi load trang (đồng bộ với Server)
            const activeTab = new URLSearchParams(window.location.search).get('tab');
            if (activeTab) {
                const targetItem = document.querySelector(`#menu li[data-target='${activeTab}']`);
                if (targetItem) {
                    document.querySelectorAll('#menu li').forEach(i => i.classList.remove('active'));
                    document.querySelectorAll('.content-section').forEach(sec => sec.classList.remove('active'));
                    targetItem.classList.add('active');
                    document.getElementById(targetItem.dataset.target).classList.add('active');
                }
            }
        </script>
    </body>
</html>