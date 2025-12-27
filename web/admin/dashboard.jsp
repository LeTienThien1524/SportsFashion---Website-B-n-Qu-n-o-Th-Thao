<%-- 
    Document   : dashboard
    Created on : Oct 7, 2025, 6:12:43 PM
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
        <title>Admin Dashboard - Sports Fashion</title>
        <link rel="icon" href="../assets/image/Logo_Sports_Fashion.png"/>
        <link rel="stylesheet" href="../assets/css/admin.css">
        <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.0/css/all.min.css"/>
        <script src="https://cdn.jsdelivr.net/npm/chart.js"></script>
    </head>
    <body>
        <div class="admin-container">
            <jsp:include page="header.jsp" />

            <main class="admin-main">
                <header class="admin-topbar">
                    <h1>📊 Dashboard Tổng Quan</h1>
                    <div class="user-info">
                        <i class="fa-regular fa-user"></i>
                        <span>${sessionScope.currentUser.tenND}</span>
                        <button onclick="window.location.href = '../logout'" class="logout-btn">
                            <i class="fa-solid fa-right-from-bracket"></i> Đăng xuất
                        </button>
                    </div>
                </header>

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

                <section class="dashboard-overview">
                    <div class="card user">
                        <i class="fa-solid fa-users icon"></i>
                        <div class="info">
                            <h3>${totalUsers}</h3>
                            <p>Người dùng</p>
                        </div>
                    </div>
                    <div class="card category">
                        <i class="fa-solid fa-list icon"></i>
                        <div class="info">
                            <h3>${totalCategories}</h3>
                            <p>Danh mục</p>
                        </div>
                    </div>
                    <div class="card product">
                        <i class="fa-solid fa-shirt icon"></i>
                        <div class="info">
                            <h3>${totalProducts}</h3>
                            <p>Sản phẩm</p>
                        </div>
                    </div>
                    <div class="card order">
                        <i class="fa-solid fa-cart-shopping icon"></i>
                        <div class="info">
                            <h3>${totalOrders}</h3>
                            <p>Đơn hàng</p>
                        </div>
                    </div>
                    <div class="card revenue">
                        <i class="fa-solid fa-coins icon"></i>
                        <div class="info">
                            <h3>${formattedRevenue}</h3>
                            <p>Tổng doanh thu</p>
                        </div>
                    </div>
                </section>

                <section class="recent-orders">
                    <h2>🧾 Đơn hàng gần đây</h2>
                    <div class="table-wrapper">
                        <table>
                            <thead>
                                <tr>
                                    <th>Mã đơn</th>
                                    <th>Khách hàng</th>
                                    <th>Ngày đặt</th>
                                    <th>Phương thức TT</th>
                                    <th>Tổng tiền</th>
                                    <th>Trạng thái</th>
                                </tr>
                            </thead>
                            <tbody>
                                <c:choose>
                                    <c:when test="${not empty recentOrders}">
                                        <c:forEach var="o" items="${recentOrders}">
                                            <tr>
                                                <td>${o.maDH}</td>
                                                <td>${o.tenNguoiNhan}</td>
                                                <td><fmt:formatDate value="${o.ngayDat}" pattern="dd-MM-yyyy"/></td>
                                                <td>${o.phuongThucTT}</td>
                                                <td><fmt:formatNumber value="${o.tongTien}" type="currency"/></td>
                                                <td>
                                                    <span class="status-badge status-${o.trangThai}">
                                                        ${o.trangThai}
                                                    </span>
                                                </td>
                                            </tr>
                                        </c:forEach>
                                    </c:when>
                                    <c:otherwise>
                                        <tr><td colspan="6" style="text-align:center; padding: 20px;">Không có đơn hàng gần đây</td></tr>
                                    </c:otherwise>
                                </c:choose>
                            </tbody>
                        </table>
                    </div>
                </section>

                <div class="chart-grid">
                    <section class="chart-section">
                        <h2>📈 Biểu đồ doanh thu theo tháng</h2>
                        <div class="chart-box">
                            <canvas id="revenueChart"></canvas>
                        </div>
                    </section>

                    <section class="chart-section">
                        <h2>📊 Biểu đồ đơn hàng theo danh mục</h2>
                        <div class="chart-box">
                            <canvas id="categoryPieChart"></canvas>
                        </div>
                    </section>
                </div>

            </main>

            <jsp:include page="footer.jsp" />
        </div>

        <script>
            const ctx = document.getElementById('revenueChart').getContext('2d');
            const revenueData = {
            labels: [
            <c:forEach var="i" begin="1" end="12">'Tháng ${i}',</c:forEach>
            ],
                    datasets: [{
                    label: 'Doanh thu (VNĐ)',
                            data: [
            <c:forEach var="i" begin="1" end="12">
                ${monthlyRevenue.getOrDefault(i, 0.0)},
            </c:forEach>
                            ],
                            borderColor: '#b71c1c',
                            backgroundColor: 'rgba(183, 28, 28, 0.1)',
                            fill: true,
                            tension: 0.3
                    }]
            };
            new Chart(ctx, {
            type: 'line',
                    data: revenueData,
                    options: {
                    responsive: true,
                            maintainAspectRatio: false,
                            plugins: {
                            legend: {position: 'top'},
                                    title: {display: true, text: 'Doanh thu năm ' + new Date().getFullYear()}
                            },
                            scales: {
                            y: {beginAtZero: true}
                            }
                    }
            });
            <c:if test="${not empty categoryNamesList and not empty categoryOrderCounts}">
            const pieCtx = document.getElementById('categoryPieChart').getContext('2d');
            const pieColors = [
                    '#FF6384', '#36A2EB', '#FFCE56', '#4BC0C0', '#9966FF', '#FF9F40',
                    '#E7E9ED', '#800000', '#008080', '#F0E68C', '#7CFC00', '#C71585'
            ];
            const categoryData = {
            labels: [
                <c:forEach var="categoryName" items="${categoryNamesList}">
            '${categoryName}',
                </c:forEach>
            ],
                    datasets: [{
                    label: 'Số lượng đơn hàng',
                            data: [
                <c:forEach var="orderCount" items="${categoryOrderCounts}">
                    ${orderCount},
                </c:forEach>
                            ],
                            backgroundColor: pieColors.slice(0, ${fn:length(categoryNamesList)}),
                            hoverOffset: 4
                    }]
            };
            new Chart(pieCtx, {
            type: 'pie',
                    data: categoryData,
                    options: {
                    responsive: true,
                            maintainAspectRatio: false,
                            plugins: {
                            legend: {
                            position: 'top',
                            },
                                    title: {
                                    display: true,
                                            text: 'Tỉ lệ đơn hàng theo danh mục sản phẩm'
                                    }
                            }
                    }
            });
            </c:if>

        </script>
    </body>
</html>