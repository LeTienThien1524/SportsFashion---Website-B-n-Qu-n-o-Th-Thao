<%-- 
    Document   : edit_product
    Created on : Oct 20, 2025, 4:38:28 PM
    Author     : Le Tien Thien
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="vi">
    <head>
        <meta charset="UTF-8">
        <title>Sửa Sản phẩm - Sports Fashion</title>
        <link rel="icon" href="../assets/image/Logo_Sports_Fashion.png"/>
        <link rel="stylesheet" href="../assets/css/admin.css">
        <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.0/css/all.min.css"/>
    </head>
    <body>
        <div class="admin-container">
            <jsp:include page="header.jsp" />

            <main class="admin-main">
                <header class="admin-topbar">
                    <h1>✏️ Chỉnh Sửa Sản Phẩm: ${PRODUCT.tenSP}</h1>
                    <div class="user-info"><span>${sessionScope.currentUser.tenND}</span></div>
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

                <section class="admin-content">
                    <form action="manage-product" method="POST" class="admin-form" enctype="multipart/form-data">
                        <input type="hidden" name="action" value="doUpdate">

                        <fieldset>
                            <legend>Thông tin cơ bản</legend>
                            <div class="form-group">
                                <label for="maSP">Mã sản phẩm (Không thể sửa):</label>
                                <input type="text" id="maSP" name="maSP" value="${PRODUCT.maSP}" readonly style="background-color: #eee;">
                            </div>
                            <div class="form-group">
                                <label for="tenSP">Tên sản phẩm:</label>
                                <input type="text" id="tenSP" name="tenSP" value="${PRODUCT.tenSP}" required>
                            </div>
                            <div class="form-group">
                                <label for="maDM">Danh mục:</label>
                                <select id="maDM" name="maDM">
                                    <c:forEach var="cat" items="${CAT_LIST}">
                                        <option value="${cat.maDM}" ${cat.maDM == PRODUCT.maDM ? 'selected' : ''}>
                                            ${cat.tenDM}
                                        </option>
                                    </c:forEach>
                                </select>
                            </div>
                            <div class="form-group">
                                <label for="gia">Giá (VNĐ):</label>
                                <input type="number" id="gia" name="gia" value="${PRODUCT.gia}" step="1000" min="0" required>
                            </div>
                            <div class="form-group">
                                <label for="hinhAnhMoi">Hình ảnh (Tải lên nếu muốn thay đổi):</label>
                                <input type="file" id="hinhAnhMoi" name="hinhAnhMoi" accept="image/*">
                                <div style="margin-top: 10px;">
                                    <small>Ảnh hiện tại:</small><br>
                                    <img src="<c:url value='/assets/image/${PRODUCT.hinhAnh}'/>" width="120" style="border: 1px solid #ccc; padding: 2px;">
                                </div>
                                <input type="hidden" name="hinhAnhCu" value="${PRODUCT.hinhAnh}">
                            </div>
                            <div class="form-group">
                                <label for="moTa">Mô tả:</label>
                                <textarea id="moTa" name="moTa" rows="4">${PRODUCT.moTa}</textarea>
                            </div>
                        </fieldset>

                        <fieldset>
                            <legend>
                                Chi tiết Size & Số lượng 
                                <button type="button" class="btn btn-secondary" style="font-size: 0.8rem; padding: 4px 8px; margin-left: 10px;" onclick="loadSizeByName(true)">
                                    <i class="fa-solid fa-rotate"></i> Tạo lại Size theo Tên
                                </button>
                            </legend>

                            <div id="size-inventory-list">
                                <%-- Hiển thị dữ liệu cũ từ DB --%>
                                <c:forEach var="detail" items="${PRODUCT.details}">
                                    <div class="size-inventory-item">
                                        <input type="text" name="size" value="${detail.size}" required>
                                        <input type="number" name="soLuong" value="${detail.soLuong}" min="0" required>
                                        <button type="button" class="btn btn-delete" onclick="removeSizeItem(this)">Xóa</button>
                                    </div>
                                </c:forEach>

                                <%-- Nếu chưa có detail nào (sản phẩm lỗi) thì hiển thị 1 dòng trống --%>
                                <c:if test="${empty PRODUCT.details}">
                                    <div class="size-inventory-item">
                                        <input type="text" name="size" placeholder="Nhập size..." required>
                                        <input type="number" name="soLuong" placeholder="Số lượng" min="0" required>
                                        <button type="button" class="btn btn-delete" onclick="removeSizeItem(this)">Xóa</button>
                                    </div>
                                </c:if>
                            </div>
                            <button type="button" class="btn" onclick="addSizeItem()">Thêm Size</button>
                        </fieldset>

                        <div class="form-actions">
                            <button type="submit" class="btn btn-primary">Cập nhật</button>
                            <a href="<c:url value='/admin/manage-product'/>" class="btn btn-secondary">Hủy</a>
                        </div>
                    </form>
                </section>
            </main>
            <jsp:include page="footer.jsp" />

            <script>
                // Copy logic detectProductType y hệt trang Add
                function detectProductType(name) {
                    name = name.toLowerCase();
                    const ao = ["áo", "shirt", "jersey", "hoodie", "jacket"];
                    const quan = ["quần", "short", "pants", "trousers"];
                    const giay = ["giày", "shoe", "sneaker", "boot"];
                    const phukien = ["tất", "tat", "vớ", "vo", "phụ kiện", "phu kien", "bóng", "bong", "găng", "gang", "túi", "tui", "balo", "bag", "nón", "mũ", "cap", "dây", "day", "vợt", "vot", "bình", "binh"];

                    const has = (arr) => arr.some(k => name.includes(k));

                    if (has(ao) || has(quan))
                        return "clothes";
                    if (has(giay))
                        return "shoes";
                    if (has(phukien))
                        return "accessory";
                    return "unknown";
                }

                // force = true nghĩa là người dùng cố tình bấm nút Reset
                function loadSizeByName(force = false) {
                    if (!force)
                        return; // Ở trang Edit, không tự động chạy khi gõ phím, chỉ chạy khi bấm nút

                    if (!confirm("Hành động này sẽ xóa danh sách size hiện tại và tạo mới dựa trên tên sản phẩm. Bạn có chắc không?")) {
                        return;
                    }

                    const name = document.getElementById("tenSP").value;
                    const type = detectProductType(name);
                    const list = document.getElementById("size-inventory-list");
                    list.innerHTML = ""; // Xóa trắng danh sách cũ

                    if (type === "clothes") {
                        ["S", "M", "L", "XL", "XXL"].forEach(s => {
                            list.innerHTML += `
                                <div class="size-inventory-item">
                                    <input type="text" name="size" value="\${s}" readonly style="background-color: #f0f0f0;">
                                    <input type="number" name="soLuong" placeholder="Số lượng" min="0" required>
                                    <button type="button" class="btn btn-delete" onclick="removeSizeItem(this)">Xóa</button>
                                </div>`;
                        });
                    } else if (type === "shoes") {
                        for (let i = 36; i <= 44; i++) {
                            list.innerHTML += `
                                <div class="size-inventory-item">
                                    <input type="text" name="size" value="\${i}" readonly style="background-color: #f0f0f0;">
                                    <input type="number" name="soLuong" placeholder="Số lượng" min="0" required>
                                    <button type="button" class="btn btn-delete" onclick="removeSizeItem(this)">Xóa</button>
                                </div>`;
                        }
                    } else if (type === "accessory") {
                        list.innerHTML = `
                            <div class="size-inventory-item">
                                <input type="text" name="size" value="Freesize" readonly style="background-color: #f0f0f0;">
                                <input type="number" name="soLuong" placeholder="Số lượng" min="0" required>
                            </div>`;
                    } else {
                        list.innerHTML = `
                            <div class="size-inventory-item">
                                <input type="text" name="size" placeholder="Nhập size..." required>
                                <input type="number" name="soLuong" placeholder="Số lượng" min="0" required>
                                <button type="button" class="btn btn-delete" onclick="removeSizeItem(this)">Xóa</button>
                            </div>`;
                }
                }

                function addSizeItem() {
                    const list = document.getElementById('size-inventory-list');
                    const newItem = document.createElement('div');
                    newItem.className = 'size-inventory-item';
                    newItem.innerHTML = `
                        <input type="text" name="size" placeholder="Nhập size..." required>
                        <input type="number" name="soLuong" placeholder="Số lượng" min="0" required>
                        <button type="button" class="btn btn-delete" onclick="removeSizeItem(this)">Xóa</button>
                    `;
                    list.appendChild(newItem);
                }

                function removeSizeItem(button) {
                    button.parentElement.remove();
                }
            </script>
        </div>
    </body>
</html>