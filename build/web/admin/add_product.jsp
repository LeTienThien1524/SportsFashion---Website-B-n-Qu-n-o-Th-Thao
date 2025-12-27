<%-- 
    Document   : add_product
    Created on : Oct 22, 2025, 3:19:01 AM
    Author     : Le Tien Thien
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="vi">
    <head>
        <meta charset="UTF-8">
        <title>Thêm Sản phẩm - Sports Fashion</title>
        <link rel="icon" href="../assets/image/Logo_Sports_Fashion.png"/>
        <link rel="stylesheet" href="../assets/css/admin.css">
        <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.0/css/all.min.css"/>
    </head>
    <body>
        <div class="admin-container">
            <jsp:include page="header.jsp" />

            <main class="admin-main">
                <header class="admin-topbar">
                    <h1>➕ Thêm Sản Phẩm Mới</h1>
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
                        <input type="hidden" name="action" value="doAdd">

                        <fieldset>
                            <legend>Thông tin cơ bản</legend>
                            <div class="form-group">
                                <label for="maSP">Mã sản phẩm (Varchar):</label>
                                <input type="text" id="maSP" name="maSP" required placeholder="Ví dụ: SP001">
                            </div>
                            <div class="form-group">
                                <label for="tenSP">Tên sản phẩm:</label>
                                <input type="text" id="tenSP" name="tenSP" required>
                            </div>
                            <div class="form-group">
                                <label for="maDM">Danh mục:</label>
                                <select id="maDM" name="maDM">
                                    <option value="">-- Chọn danh mục --</option>
                                    <c:forEach var="cat" items="${CAT_LIST}">
                                        <option value="${cat.maDM}">${cat.tenDM}</option>
                                    </c:forEach>
                                </select>
                            </div>
                            <div class="form-group">
                                <label for="gia">Giá (VNĐ):</label>
                                <input type="number" id="gia" name="gia" step="1000" min="0" required>
                            </div>
                            <div class="form-group">
                                <label for="hinhAnhMoi">Hình ảnh:</label>
                                <input type="file" id="hinhAnhMoi" name="hinhAnhMoi" accept="image/*" required>
                            </div>
                            <div class="form-group">
                                <label for="moTa">Mô tả:</label>
                                <textarea id="moTa" name="moTa" rows="4"></textarea>
                            </div>
                        </fieldset>

                        <fieldset>
                            <legend>Chi tiết Size & Số lượng</legend>
                            <div class="mb-2" style="margin-bottom: 10px; font-style: italic; color: #666;">
                                * Nhập tên sản phẩm để tự động gợi ý Size.
                            </div>
                            <div id="size-inventory-list">
                                <div class="size-inventory-item">
                                    <input type="text" name="size" placeholder="Size" required>
                                    <input type="number" name="soLuong" placeholder="Số lượng" min="0" required>
                                    <button type="button" class="btn btn-delete" onclick="removeSizeItem(this)">Xóa</button>
                                </div>
                            </div>
                            <button type="button" class="btn" onclick="addSizeItem()">Thêm Size</button>
                        </fieldset>

                        <div class="form-actions">
                            <button type="submit" class="btn btn-primary">Lưu Sản Phẩm</button>
                            <a href="<c:url value='/admin/manage-product'/>" class="btn btn-secondary">Hủy</a>
                        </div>
                    </form>
                </section>
            </main>
            <jsp:include page="footer.jsp" />

            <script>
                // 1. Hàm phát hiện loại sản phẩm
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

                // 2. Hàm load size tự động
                function loadSizeByName() {
                    const nameInput = document.getElementById("tenSP");
                    if (!nameInput)
                        return;

                    const name = nameInput.value;
                    const type = detectProductType(name);
                    const list = document.getElementById("size-inventory-list");

                    // Nếu tên quá ngắn hoặc không xác định được thì không auto-reset để tránh phiền user
                    if (name.length < 3)
                        return;

                    list.innerHTML = ""; // Clear cũ

                    if (type === "clothes") {
                        const sizes = ["S", "M", "L", "XL", "XXL"];
                        sizes.forEach(s => {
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
                        // Phụ kiện -> Set cứng value là Freesize để pass validate required
                        list.innerHTML = `
                            <div class="size-inventory-item">
                                <input type="text" name="size" value="Freesize" readonly style="background-color: #f0f0f0;">
                                <input type="number" name="soLuong" placeholder="Số lượng" min="0" required>
                            </div>`;
                    } else {
                        // Unknown -> Cho nhập tay
                        list.innerHTML = `
                            <div class="size-inventory-item">
                                <input type="text" name="size" placeholder="Nhập size..." required>
                                <input type="number" name="soLuong" placeholder="Số lượng" min="0" required>
                                <button type="button" class="btn btn-delete" onclick="removeSizeItem(this)">Xóa</button>
                            </div>`;
                    }
                }

                // 3. Nút thêm dòng thủ công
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
                    // Kiểm tra nếu còn đúng 1 dòng thì có cho xóa không? Tùy logic, ở đây cho xóa hết
                    button.parentElement.remove();
                }

                // Gắn sự kiện
                document.getElementById("tenSP").addEventListener("keyup", loadSizeByName);
            </script>
        </div>
    </body>
</html>