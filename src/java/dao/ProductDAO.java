/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import java.sql.*;
import java.util.*;
import model.Product;
import model.ProductDetail;
import java.math.BigDecimal;
import model.Category;

/**
 *
 * @author Le Tien Thien
 */
public class ProductDAO {

    // Lấy toàn bộ sản phẩm + tổng số lượng
    public List<Product> getAllProducts() {
        List<Product> list = new ArrayList<>();
        String sql = "SELECT p.*, COALESCE(SUM(ct.SoLuong), 0) AS tongSL "
                + "FROM sanpham p "
                + "LEFT JOIN chitietsanpham ct ON p.MaSP = ct.MaSP "
                + "GROUP BY p.MaSP, p.TenSP, p.MaDM, p.Gia, p.MoTa, p.HinhAnh "
                + "ORDER BY p.MaSP";
        try (Connection conn = DBConnect.getConnection(); Statement st = conn.createStatement(); ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                Product product = new Product(
                        rs.getString("MaSP"),
                        rs.getString("TenSP"),
                        rs.getString("MaDM"),
                        rs.getBigDecimal("Gia"),
                        rs.getString("MoTa"),
                        rs.getString("HinhAnh")
                );
                product.setTongSL(rs.getInt("tongSL"));
                list.add(product);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public int getTotalQuantityByProduct(String maSP) {
        int total = 0;
        String sql = "SELECT SUM(SoLuong) AS TongSoLuong FROM chitietsanpham WHERE MaSP = ?";
        try (Connection conn = DBConnect.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, maSP);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                total = rs.getInt("TongSoLuong");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return total;
    }

    // Lấy sản phẩm theo danh mục
    public List<Product> getByCategory(String maDM) {
        List<Product> list = new ArrayList<>();
        String sql = "SELECT p.*, COALESCE(SUM(ct.SoLuong), 0) AS tongSL "
                + "FROM sanpham p "
                + "LEFT JOIN chitietsanpham ct ON p.MaSP = ct.MaSP "
                + "WHERE p.MaDM = ? "
                + "GROUP BY p.MaSP, p.TenSP, p.MaDM, p.Gia, p.MoTa, p.HinhAnh "
                + "ORDER BY p.MaSP";
        try (Connection conn = DBConnect.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, maDM);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Product product = new Product(
                            rs.getString("MaSP"),
                            rs.getString("TenSP"),
                            rs.getString("MaDM"),
                            rs.getBigDecimal("Gia"),
                            rs.getString("MoTa"),
                            rs.getString("HinhAnh")
                    );
                    product.setTongSL(rs.getInt("tongSL"));
                    list.add(product);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    // Tìm kiếm theo tên
    public List<Product> searchByName(String keyword) {
        List<Product> list = new ArrayList<>();
        String sql = "SELECT p.*, COALESCE(SUM(ct.SoLuong), 0) AS tongSL "
                + "FROM sanpham p "
                + "LEFT JOIN chitietsanpham ct ON p.MaSP = ct.MaSP "
                + "WHERE p.TenSP LIKE ? "
                + "GROUP BY p.MaSP, p.TenSP, p.MaDM, p.Gia, p.MoTa, p.HinhAnh "
                + "ORDER BY p.MaSP";
        try (Connection conn = DBConnect.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, "%" + keyword + "%");
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Product product = new Product(
                            rs.getString("MaSP"),
                            rs.getString("TenSP"),
                            rs.getString("MaDM"),
                            rs.getBigDecimal("Gia"),
                            rs.getString("MoTa"),
                            rs.getString("HinhAnh")
                    );
                    product.setTongSL(rs.getInt("tongSL"));
                    list.add(product);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    // Thêm sản phẩm (chỉ bảng sanpham)
    public boolean insert(Product p) {
        String sql = "INSERT INTO sanpham (MaSP, TenSP, MaDM, Gia, MoTa, HinhAnh) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = DBConnect.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, p.getMaSP());
            ps.setString(2, p.getTenSP());
            ps.setString(3, p.getMaDM());
            ps.setBigDecimal(4, p.getGia());
            ps.setString(5, p.getMoTa());
            ps.setString(6, p.getHinhAnh());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    // Sửa sản phẩm (chỉ bảng sanpham)
    public boolean update(Product p) {
        String sql = "UPDATE sanpham SET TenSP=?, MaDM=?, Gia=?, MoTa=?, HinhAnh=? WHERE MaSP=?";
        try (Connection conn = DBConnect.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, p.getTenSP());
            ps.setString(2, p.getMaDM());
            ps.setBigDecimal(3, p.getGia());
            ps.setString(4, p.getMoTa());
            ps.setString(5, p.getHinhAnh());
            ps.setString(6, p.getMaSP());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    // Lấy thông tin một sản phẩm bằng Mã SP
    public Product getProductById(String maSP) {
        Product product = null;
        String sql = "SELECT * FROM sanpham WHERE MaSP = ?";
        try (Connection conn = DBConnect.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, maSP);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    product = new Product(
                            rs.getString("MaSP"),
                            rs.getString("TenSP"),
                            rs.getString("MaDM"),
                            rs.getBigDecimal("Gia"),
                            rs.getString("MoTa"),
                            rs.getString("HinhAnh")
                    );
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return product;
    }

    // ===== CÁC HÀM MỚI THÊM VÀO THEO YÊU CẦU =====
    /**
     * Lấy thông tin một sản phẩm VÀ tất cả chi tiết size/số lượng của nó.
     */
    public Product getProductByIdWithDetails(String maSP) {
        String sqlProduct = "SELECT * FROM sanpham WHERE MaSP = ?";
        String sqlDetails = "SELECT * FROM chitietsanpham WHERE MaSP = ?";
        Product product = null;
        try (Connection con = DBConnect.getConnection(); PreparedStatement psProduct = con.prepareStatement(sqlProduct); PreparedStatement psDetails = con.prepareStatement(sqlDetails)) {
            // 1. Lấy thông tin sản phẩm (sanpham)
            psProduct.setString(1, maSP);
            try (ResultSet rsProduct = psProduct.executeQuery()) {
                if (rsProduct.next()) {
                    product = new Product(
                            rsProduct.getString("MaSP"),
                            rsProduct.getString("TenSP"),
                            rsProduct.getString("MaDM"),
                            rsProduct.getBigDecimal("Gia"),
                            rsProduct.getString("MoTa"),
                            rsProduct.getString("HinhAnh")
                    );
                }
            }
            // 2. Nếu tìm thấy sản phẩm, lấy chi tiết (chitietsanpham)
            if (product != null) {
                psDetails.setString(1, maSP);
                List<ProductDetail> details = new ArrayList<>();
                try (ResultSet rsDetails = psDetails.executeQuery()) {
                    while (rsDetails.next()) {
                        String size = rsDetails.getString("Size");
                        int soLuong = rsDetails.getInt("SoLuong");
                        details.add(new ProductDetail(maSP, size, soLuong));
                    }
                }
                // 3. Gán danh sách chi tiết vào sản phẩm
                product.setDetails(details);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return product;
    }

    /**
     * Thêm một sản phẩm mới và tất cả chi tiết size/số lượng của nó. Sử dụng
     * Transaction để đảm bảo cả 2 bảng cùng được thêm thành công.
     */
    public boolean addProductWithDetails(Product product) {
        String sqlProduct = "INSERT INTO sanpham (MaSP, TenSP, MaDM, Gia, MoTa, HinhAnh) VALUES (?, ?, ?, ?, ?, ?)";
        String sqlDetails = "INSERT INTO chitietsanpham (MaSP, Size, SoLuong) VALUES (?, ?, ?)";

        Connection con = null;
        PreparedStatement psProduct = null;
        PreparedStatement psDetails = null;
        boolean isSuccess = false;

        try {
            con = DBConnect.getConnection();
            // Bắt đầu Transaction: Tắt tự động commit
            con.setAutoCommit(false);
            // 1. Thêm vào bảng 'sanpham'
            psProduct = con.prepareStatement(sqlProduct);
            psProduct.setString(1, product.getMaSP());
            psProduct.setString(2, product.getTenSP());
            psProduct.setString(3, product.getMaDM());
            psProduct.setBigDecimal(4, product.getGia());
            psProduct.setString(5, product.getMoTa());
            psProduct.setString(6, product.getHinhAnh());
            psProduct.executeUpdate();
            // 2. Thêm vào bảng 'chitietsanpham' (dùng batch)
            psDetails = con.prepareStatement(sqlDetails);
            if (product.getDetails() != null && !product.getDetails().isEmpty()) {
                for (ProductDetail detail : product.getDetails()) {
                    psDetails.setString(1, product.getMaSP());
                    psDetails.setString(2, detail.getSize());
                    psDetails.setInt(3, detail.getSoLuong());
                    psDetails.addBatch(); // Thêm vào lô 
                }
                psDetails.executeBatch(); // Thực thi lô 
            }
            // Nếu mọi thứ thành công, commit transaction
            con.commit();
            isSuccess = true;

        } catch (Exception e) {
            e.printStackTrace();
            // Nếu có lỗi, rollback (hủy bỏ) mọi thay đổi
            if (con != null) {
                try {
                    con.rollback();
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
            }
        } finally {
            // Đóng tất cả kết nối và bật lại AutoCommit
            try {
                if (psProduct != null) {
                    psProduct.close();
                }
                if (psDetails != null) {
                    psDetails.close();
                }
                if (con != null) {
                    con.setAutoCommit(true);
                    con.close();
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        return isSuccess;
    }

    /**
     * Cập nhật một sản phẩm và chi tiết size/số lượng của nó. Logic: Cập nhật
     * 'sanpham', XÓA SẠCH 'chitietsanpham' cũ, THÊM LẠI 'chitietsanpham' mới.
     * Sử dụng Transaction.
     */
    public boolean updateProductWithDetails(Product product) {
        String sqlUpdateProduct = "UPDATE sanpham SET TenSP = ?, MaDM = ?, Gia = ?, MoTa = ?, HinhAnh = ? WHERE MaSP = ?";
        String sqlDeleteDetails = "DELETE FROM chitietsanpham WHERE MaSP = ?";
        String sqlInsertDetails = "INSERT INTO chitietsanpham (MaSP, Size, SoLuong) VALUES (?, ?, ?)";

        Connection con = null;
        PreparedStatement psUpdateProduct = null;
        PreparedStatement psDeleteDetails = null;
        PreparedStatement psInsertDetails = null;
        boolean isSuccess = false;

        try {
            con = DBConnect.getConnection();
            // Bắt đầu Transaction
            con.setAutoCommit(false);

            // 1. Cập nhật bảng 'sanpham'
            psUpdateProduct = con.prepareStatement(sqlUpdateProduct);
            psUpdateProduct.setString(1, product.getTenSP());
            psUpdateProduct.setString(2, product.getMaDM());
            psUpdateProduct.setBigDecimal(3, product.getGia());
            psUpdateProduct.setString(4, product.getMoTa());
            psUpdateProduct.setString(5, product.getHinhAnh());
            psUpdateProduct.setString(6, product.getMaSP());
            psUpdateProduct.executeUpdate();

            // 2. Xóa sạch chi tiết sản phẩm cũ
            psDeleteDetails = con.prepareStatement(sqlDeleteDetails);
            psDeleteDetails.setString(1, product.getMaSP());
            psDeleteDetails.executeUpdate();

            // 3. Thêm lại chi tiết sản phẩm mới (dùng batch)
            psInsertDetails = con.prepareStatement(sqlInsertDetails);
            if (product.getDetails() != null && !product.getDetails().isEmpty()) {
                for (ProductDetail detail : product.getDetails()) {
                    psInsertDetails.setString(1, product.getMaSP());
                    psInsertDetails.setString(2, detail.getSize());
                    psInsertDetails.setInt(3, detail.getSoLuong());
                    psInsertDetails.addBatch();
                }
                psInsertDetails.executeBatch();
            }

            // Nếu mọi thứ thành công, commit
            con.commit();
            isSuccess = true;

        } catch (Exception e) {
            e.printStackTrace();
            // Nếu có lỗi, rollback
            if (con != null) {
                try {
                    con.rollback();
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
            }
        } finally {
            // Đóng tất cả và bật lại AutoCommit
            try {
                if (psUpdateProduct != null) {
                    psUpdateProduct.close();
                }
                if (psDeleteDetails != null) {
                    psDeleteDetails.close();
                }
                if (psInsertDetails != null) {
                    psInsertDetails.close();
                }
                if (con != null) {
                    con.setAutoCommit(true);
                    con.close();
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        return isSuccess;
    }

    /**
     * Về hàm deleteProduct: Hàm 'delete(String maSP)' bạn đã có sẵn là RẤT TỐT.
     * Nó đã sử dụng transaction để xóa cả 'chitietsanpham' và 'sanpham'. Bạn
     * không cần hàm 'deleteProduct' mới, hãy cứ dùng hàm 'delete' của bạn.
     */
    public boolean delete(String maSP) {
        String sqlDeleteDetails = "DELETE FROM chitietsanpham WHERE MaSP = ?";
        String sqlDeleteProduct = "DELETE FROM sanpham WHERE MaSP = ?";
        Connection conn = null; // Cần khai báo ngoài try-with-resources để dùng trong catch 

        try (Connection c = DBConnect.getConnection()) {
            conn = c; // Gán để có thể rollback 
            conn.setAutoCommit(false);

            try (PreparedStatement psDetails = conn.prepareStatement(sqlDeleteDetails)) {
                psDetails.setString(1, maSP);
                psDetails.executeUpdate(); // Xóa các chi tiết (size/số lượng) 
            }

            try (PreparedStatement psProduct = conn.prepareStatement(sqlDeleteProduct)) {
                psProduct.setString(1, maSP);
                int rowsAffected = psProduct.executeUpdate(); // Xóa sản phẩm 

                if (rowsAffected > 0) {
                    conn.commit();
                    return true;
                } else {
                    conn.rollback();
                    return false;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
            // Rollback nếu có lỗi xảy ra ở bất cứ đâu
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
            }
        } finally {
            // Đảm bảo auto-commit được bật lại (dù try-with-resources sẽ đóng conn)
            if (conn != null) {
                try {
                    conn.setAutoCommit(true);
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
        return false;
    }

    public boolean isProductExist(String maSP) {
        String sql = "SELECT COUNT(*) FROM sanpham WHERE MaSP = ?";

        // Sử dụng try-with-resources dựa trên cách kết nối của bạn
        try (Connection conn = DBConnect.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, maSP);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    // Lấy kết quả đếm (ở cột 1)
                    return rs.getInt(1) > 0; // Trả về true nếu đếm được > 0 (tức là đã tồn tại) 
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    // =============================================
    // ===== HÀM MỚI THÊM VÀO CHO YÊU CẦU TRỪ KHO =====
    // =============================================
    /**
     * Giảm số lượng tồn kho của một sản phẩm với size cụ thể. Được gọi khi
     * admin xác nhận đơn hàng (chuyển sang "Đang giao").
     *
     * @param maSP Mã sản phẩm (String)
     * @param size Size của sản phẩm (String)
     * @param quantityToDecrease Số lượng cần giảm
     * @return true nếu cập nhật thành công, false nếu thất bại
     */
    public boolean decreaseStock(String maSP, String size, int quantityToDecrease) {
        String sql = "UPDATE chitietsanpham SET SoLuong = SoLuong - ? "
                + "WHERE MaSP = ? AND Size = ? AND SoLuong >= ?";

        try (Connection conn = DBConnect.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, quantityToDecrease);
            ps.setString(2, maSP);
            ps.setString(3, size);
            ps.setInt(4, quantityToDecrease); // Điều kiện để đảm bảo không trừ kho về số âm

            int rowsAffected = ps.executeUpdate();

            if (rowsAffected == 0) {
                // Không tìm thấy sản phẩm/size hoặc không đủ hàng
                System.err.println("CẢNH BÁO: Không thể trừ kho cho MaSP=" + maSP + ", Size=" + size + ". Có thể đã hết hàng.");
            }

            return rowsAffected > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // =============================================
    // ===== (MỚI) HÀM HOÀN KHO (TĂNG SỐ LƯỢNG) =====
    // =============================================
    /**
     * Tăng (hoàn) số lượng tồn kho của một sản phẩm với size cụ thể. Được gọi
     * khi đơn hàng bị hủy từ trạng thái "Đang giao".
     *
     * @param maSP Mã sản phẩm (String)
     * @param size Size của sản phẩm (String)
     * @param quantityToIncrease Số lượng cần tăng
     * @return true nếu cập nhật thành công, false nếu thất bại
     */
    public boolean increaseStock(String maSP, String size, int quantityToIncrease) {

        // Cập nhật lại bảng kho hàng 'chitietsanpham'
        String sql = "UPDATE chitietsanpham SET SoLuong = SoLuong + ? "
                + "WHERE MaSP = ? AND Size = ?";

        try (Connection conn = DBConnect.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, quantityToIncrease);
            ps.setString(2, maSP);
            ps.setString(3, size);

            int rowsAffected = ps.executeUpdate();
            return rowsAffected > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public List<Product> getNewProducts() {
        List<Product> list = new ArrayList<>();
        String sql = "SELECT p.*, COALESCE(SUM(ct.SoLuong), 0) AS tongSL "
                + "FROM sanpham p "
                + "LEFT JOIN chitietsanpham ct ON p.MaSP = ct.MaSP "
                + "GROUP BY p.MaSP, p.TenSP, p.MaDM, p.Gia, p.MoTa, p.HinhAnh "
                + "ORDER BY p.MaSP DESC LIMIT 4";

        try (Connection conn = DBConnect.getConnection(); Statement st = conn.createStatement(); ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                Product product = new Product(
                        rs.getString("MaSP"),
                        rs.getString("TenSP"),
                        rs.getString("MaDM"),
                        rs.getBigDecimal("Gia"),
                        rs.getString("MoTa"),
                        rs.getString("HinhAnh")
                );
                product.setTongSL(rs.getInt("tongSL"));
                list.add(product);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public List<Product> getFlashSaleProducts() {
        List<Product> list = new ArrayList<>();
        String sql = "SELECT p.*, COALESCE(SUM(ct.SoLuong), 0) AS tongSL "
                + "FROM sanpham p "
                + "LEFT JOIN chitietsanpham ct ON p.MaSP = ct.MaSP "
                + "GROUP BY p.MaSP, p.TenSP, p.MaDM, p.Gia, p.MoTa, p.HinhAnh "
                + "ORDER BY p.Gia ASC LIMIT 2";

        try (Connection conn = DBConnect.getConnection(); Statement st = conn.createStatement(); ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                Product product = new Product(
                        rs.getString("MaSP"),
                        rs.getString("TenSP"),
                        rs.getString("MaDM"),
                        rs.getBigDecimal("Gia"),
                        rs.getString("MoTa"),
                        rs.getString("HinhAnh")
                );
                product.setTongSL(rs.getInt("tongSL"));
                list.add(product);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public Map<Category, List<Product>> getBestSellingProductsByCategory() {
        // Dùng LinkedHashMap để giữ nguyên thứ tự các danh mục
        Map<Category, List<Product>> categoryProductMap = new LinkedHashMap<>();

        // Map tạm để theo dõi các danh mục đã tạo
        Map<String, Category> categoriesFound = new HashMap<>();

        /*
     * Giải thích SQL:
     * 1. (RankedSales): Tính tổng số lượng đã bán (DaBan) cho mỗi sản phẩm từ 'chitietdonhang'.
     * 2. (ROW_NUMBER()): Xếp hạng sản phẩm trong mỗi danh mục (PARTITION BY p.MaDM) dựa trên số lượng đã bán (ORDER BY DaBan DESC).
     * 3. (Main SELECT):
     * - Chỉ lấy các sản phẩm có hạng (rn) từ 1-4.
     * - Join với 'danhmuc' để lấy Tên Danh Mục.
     * - Dùng sub-query để lấy 'tongSL' (tổng tồn kho) từ 'chitietsanpham'.
     * 4. ORDER BY d.MaDM, rs.rn: Sắp xếp kết quả theo danh mục và thứ hạng để Java xử lý dễ dàng.
         */
        String sql = "WITH RankedSales AS ("
                + "    SELECT "
                + "        p.MaDM, "
                + "        p.MaSP, "
                + "        p.TenSP, "
                + "        p.Gia, "
                + "        p.MoTa, "
                + "        p.HinhAnh, "
                + "        COALESCE(SUM(ctdh.SoLuong), 0) AS DaBan, "
                + "        ROW_NUMBER() OVER(PARTITION BY p.MaDM ORDER BY COALESCE(SUM(ctdh.SoLuong), 0) DESC) as rn "
                + "    FROM sanpham p "
                + "    LEFT JOIN chitietdonhang ctdh ON p.MaSP = ctdh.MaSP "
                + "    GROUP BY p.MaDM, p.MaSP, p.TenSP, p.Gia, p.MoTa, p.HinhAnh "
                + ") "
                + "SELECT "
                + "    d.MaDM, d.TenDM, d.MaDMCha, "
                + "    rs.MaSP, rs.TenSP, rs.Gia, rs.MoTa, rs.HinhAnh, rs.DaBan, "
                + "    (SELECT COALESCE(SUM(SoLuong), 0) FROM chitietsanpham WHERE MaSP = rs.MaSP) AS tongSL "
                + "FROM RankedSales rs "
                + "JOIN danhmuc d ON rs.MaDM = d.MaDM "
                + "WHERE rs.rn <= 4 " // Lấy TOP 4 sản phẩm bán chạy của mỗi danh mục
                // ----- SỬA TẠI ĐÂY: Thêm điều kiện lọc theo danh mục cha -----
                + "AND d.MaDMCha = (SELECT MaDM FROM danhmuc WHERE TenDM = N'MÔN THỂ THAO') "
                // ----- HẾT PHẦN SỬA -----
                + "ORDER BY d.MaDM, rs.rn";

        try (Connection conn = DBConnect.getConnection(); Statement st = conn.createStatement(); ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                String maDM = rs.getString("MaDM");
                Category category = categoriesFound.get(maDM);

                // Nếu đây là lần đầu thấy danh mục này, tạo mới nó
                if (category == null) {
                    category = new Category(
                            maDM,
                            rs.getString("TenDM"),
                            rs.getString("MaDMCha")
                    );
                    categoriesFound.put(maDM, category);
                    // Khởi tạo danh sách sản phẩm cho danh mục này
                    categoryProductMap.put(category, new ArrayList<>());
                }

                // Tạo đối tượng sản phẩm
                Product product = new Product(
                        rs.getString("MaSP"),
                        rs.getString("TenSP"),
                        maDM,
                        rs.getBigDecimal("Gia"),
                        rs.getString("MoTa"),
                        rs.getString("HinhAnh")
                );
                product.setTongSL(rs.getInt("tongSL"));
                // (Bạn có thể set 'DaBan' nếu cần: product.setDaBan(rs.getInt("DaBan")))

                // Thêm sản phẩm vào danh sách của danh mục tương ứng
                categoryProductMap.get(category).add(product);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return categoryProductMap;
    }

    public List<Product> getFilteredProducts(String categoryId, String priceRange, String[] sizes) {
        List<Product> list = new ArrayList<>();

        // Bắt đầu xây dựng câu SQL động
        StringBuilder sql = new StringBuilder(
                "SELECT DISTINCT p.*, COALESCE(SUM(ct.SoLuong), 0) AS tongSL "
                + "FROM sanpham p "
                + "LEFT JOIN chitietsanpham ct ON p.MaSP = ct.MaSP "
                + "WHERE 1=1"
        );

        List<Object> params = new ArrayList<>();

        // 1. Lọc theo Danh mục
        if (categoryId != null && !categoryId.isEmpty()) {
            sql.append(" AND p.MaDM = ?");
            params.add(categoryId);
        }

        // 2. Lọc theo Giá (ĐÃ CẬP NHẬT THEO 5 KHOẢNG MỚI)
        if (priceRange != null && !priceRange.equals("all") && !priceRange.isEmpty()) {
            switch (priceRange) {
                case "under500":
                    sql.append(" AND p.Gia < 500000");
                    break;
                case "500to1m":
                    sql.append(" AND p.Gia BETWEEN 500000 AND 1000000");
                    break;
                case "1mto1m5": // <-- MỚI
                    sql.append(" AND p.Gia BETWEEN 1000000 AND 1500000");
                    break;
                case "1m5to2m": // <-- MỚI
                    sql.append(" AND p.Gia BETWEEN 1500000 AND 2000000");
                    break;
                case "over2m": // <-- SỬA LẠI
                    sql.append(" AND p.Gia > 2000000");
                    break;
            }
        }
        // ===== HẾT PHẦN CẬP NHẬT =====

        // 3. Lọc theo Size
        if (sizes != null && sizes.length > 0) {
            sql.append(" AND ct.Size IN (");
            for (int i = 0; i < sizes.length; i++) {
                sql.append("?");
                if (i < sizes.length - 1) {
                    sql.append(",");
                }
                params.add(sizes[i]);
            }
            sql.append(")");
        }

        sql.append(" GROUP BY p.MaSP, p.TenSP, p.MaDM, p.Gia, p.MoTa, p.HinhAnh ORDER BY p.MaSP");

        // Thi hành câu SQL động
        try (Connection conn = DBConnect.getConnection(); PreparedStatement ps = conn.prepareStatement(sql.toString())) {

            // Set các tham số động vào câu lệnh
            for (int i = 0; i < params.size(); i++) {
                ps.setObject(i + 1, params.get(i));
            }

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Product product = new Product(
                            rs.getString("MaSP"),
                            rs.getString("TenSP"),
                            rs.getString("MaDM"),
                            rs.getBigDecimal("Gia"),
                            rs.getString("MoTa"),
                            rs.getString("HinhAnh")
                    );
                    product.setTongSL(rs.getInt("tongSL"));
                    list.add(product);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    public List<Product> getFilteredSearchResults(String keyword, String priceRange, String[] sizes) {
        List<Product> list = new ArrayList<>();

        // Bắt đầu xây dựng câu SQL động
        StringBuilder sql = new StringBuilder(
                "SELECT DISTINCT p.*, COALESCE(SUM(ct.SoLuong), 0) AS tongSL "
                + "FROM sanpham p "
                + "LEFT JOIN chitietsanpham ct ON p.MaSP = ct.MaSP "
                + // ĐIỀU KIỆN KHỞI ĐẦU: Tìm theo tên
                "WHERE p.TenSP LIKE ?"
        );

        List<Object> params = new ArrayList<>();
        // Tham số ĐẦU TIÊN luôn là keyword
        params.add("%" + (keyword != null ? keyword : "") + "%");

        // 1. (Không cần lọc danh mục, vì đây là trang search)
        // 2. Lọc theo Giá
        if (priceRange != null && !priceRange.equals("all") && !priceRange.isEmpty()) {
            switch (priceRange) {
                case "under500":
                    sql.append(" AND p.Gia < 500000");
                    break;
                case "500to1m":
                    sql.append(" AND p.Gia BETWEEN 500000 AND 1000000");
                    break;
                case "1mto1m5":
                    sql.append(" AND p.Gia BETWEEN 1000000 AND 1500000");
                    break;
                case "1m5to2m":
                    sql.append(" AND p.Gia BETWEEN 1500000 AND 2000000");
                    break;
                case "over2m":
                    sql.append(" AND p.Gia > 2000000");
                    break;
            }
        }

        // 3. Lọc theo Size
        if (sizes != null && sizes.length > 0) {
            sql.append(" AND ct.Size IN (");
            for (int i = 0; i < sizes.length; i++) {
                sql.append("?");
                if (i < sizes.length - 1) {
                    sql.append(",");
                }
                params.add(sizes[i]);
            }
            sql.append(")");
        }

        sql.append(" GROUP BY p.MaSP, p.TenSP, p.MaDM, p.Gia, p.MoTa, p.HinhAnh ORDER BY p.MaSP");

        // Thi hành câu SQL động
        try (Connection conn = DBConnect.getConnection(); PreparedStatement ps = conn.prepareStatement(sql.toString())) {

            // Set các tham số động vào câu lệnh
            for (int i = 0; i < params.size(); i++) {
                ps.setObject(i + 1, params.get(i));
            }

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Product product = new Product(
                            rs.getString("MaSP"),
                            rs.getString("TenSP"),
                            rs.getString("MaDM"),
                            rs.getBigDecimal("Gia"),
                            rs.getString("MoTa"),
                            rs.getString("HinhAnh")
                    );
                    product.setTongSL(rs.getInt("tongSL"));
                    list.add(product);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    public int getFilteredProductsCount(String categoryId, String priceRange, String[] sizes) {
        int total = 0;

        // Câu SQL này chỉ ĐẾM, không lấy dữ liệu
        StringBuilder sql = new StringBuilder(
                "SELECT COUNT(DISTINCT p.MaSP) "
                + "FROM sanpham p "
                + "LEFT JOIN chitietsanpham ct ON p.MaSP = ct.MaSP "
                + "WHERE 1=1"
        );

        List<Object> params = new ArrayList<>();

        // Xây dựng các điều kiện WHERE (y hệt hàm cũ)
        if (categoryId != null && !categoryId.isEmpty()) {
            sql.append(" AND p.MaDM = ?");
            params.add(categoryId);
        }
        if (priceRange != null && !priceRange.equals("all") && !priceRange.isEmpty()) {
            switch (priceRange) {
                case "under500":
                    sql.append(" AND p.Gia < 500000");
                    break;
                case "500to1m":
                    sql.append(" AND p.Gia BETWEEN 500000 AND 1000000");
                    break;
                case "1mto1m5":
                    sql.append(" AND p.Gia BETWEEN 1000000 AND 1500000");
                    break;
                case "1m5to2m":
                    sql.append(" AND p.Gia BETWEEN 1500000 AND 2000000");
                    break;
                case "over2m":
                    sql.append(" AND p.Gia > 2000000");
                    break;
            }
        }
        if (sizes != null && sizes.length > 0) {
            sql.append(" AND ct.Size IN (");
            for (int i = 0; i < sizes.length; i++) {
                sql.append(i == 0 ? "?" : ",?");
                params.add(sizes[i]);
            }
            sql.append(")");
        }

        // Thi hành câu SQL đếm
        try (Connection conn = DBConnect.getConnection(); PreparedStatement ps = conn.prepareStatement(sql.toString())) {

            for (int i = 0; i < params.size(); i++) {
                ps.setObject(i + 1, params.get(i));
            }

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    total = rs.getInt(1); // Lấy kết quả đếm
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return total;
    }

// HÀM 2: LẤY SẢN PHẨM (CÓ THÊM LIMIT VÀ OFFSET)
    public List<Product> getFilteredProducts(String categoryId, String priceRange, String[] sizes, int pageIndex, int pageSize) {
        List<Product> list = new ArrayList<>();

        // Câu SQL này y hệt hàm cũ
        StringBuilder sql = new StringBuilder(
                "SELECT DISTINCT p.*, COALESCE(SUM(ct.SoLuong), 0) AS tongSL "
                + "FROM sanpham p "
                + "LEFT JOIN chitietsanpham ct ON p.MaSP = ct.MaSP "
                + "WHERE 1=1"
        );

        List<Object> params = new ArrayList<>();

        // 1. Lọc theo Danh mục (Logic cũ)
        if (categoryId != null && !categoryId.isEmpty()) {
            sql.append(" AND (p.MaDM = ? OR p.MaDM IN (SELECT MaDM FROM danhmuc WHERE MaDMCha = ?))");
            params.add(categoryId);
            params.add(categoryId);
        }

        // 2. Lọc theo Giá (Logic cũ)
        if (priceRange != null && !priceRange.equals("all") && !priceRange.isEmpty()) {
            switch (priceRange) {
                case "under500":
                    sql.append(" AND p.Gia < 500000");
                    break;
                case "500to1m":
                    sql.append(" AND p.Gia BETWEEN 500000 AND 1000000");
                    break;
                case "1mto1m5":
                    sql.append(" AND p.Gia BETWEEN 1000000 AND 1500000");
                    break;
                case "1m5to2m":
                    sql.append(" AND p.Gia BETWEEN 1500000 AND 2000000");
                    break;
                case "over2m":
                    sql.append(" AND p.Gia > 2000000");
                    break;
            }
        }

        // 3. Lọc theo Size (Logic cũ)
        if (sizes != null && sizes.length > 0) {
            sql.append(" AND ct.Size IN (");
            for (int i = 0; i < sizes.length; i++) {
                sql.append(i == 0 ? "?" : ",?");
                params.add(sizes[i]);
            }
            sql.append(")");
        }

        // Thêm GROUP BY, ORDER BY (Logic cũ)
        sql.append(" GROUP BY p.MaSP, p.TenSP, p.MaDM, p.Gia, p.MoTa, p.HinhAnh ORDER BY p.MaSP");

        // ===== THÊM MỚI: LOGIC PHÂN TRANG (MySQL/MariaDB) =====
        int offset = (pageIndex - 1) * pageSize;
        sql.append(" LIMIT ? OFFSET ?");
        params.add(pageSize);
        params.add(offset);
        // ===== HẾT PHẦN MỚI =====

        // Thi hành câu SQL
        try (Connection conn = DBConnect.getConnection(); PreparedStatement ps = conn.prepareStatement(sql.toString())) {

            for (int i = 0; i < params.size(); i++) {
                ps.setObject(i + 1, params.get(i));
            }

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Product product = new Product(
                            rs.getString("MaSP"),
                            rs.getString("TenSP"),
                            rs.getString("MaDM"),
                            rs.getBigDecimal("Gia"),
                            rs.getString("MoTa"),
                            rs.getString("HinhAnh")
                    );
                    product.setTongSL(rs.getInt("tongSL"));
                    list.add(product);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    public int getFilteredSearchResultsCount(String keyword, String priceRange, String[] sizes) {
        int total = 0;

        // Câu SQL này chỉ ĐẾM, không lấy dữ liệu
        StringBuilder sql = new StringBuilder(
                "SELECT COUNT(DISTINCT p.MaSP) "
                + "FROM sanpham p "
                + "LEFT JOIN chitietsanpham ct ON p.MaSP = ct.MaSP "
                + "WHERE p.TenSP LIKE ?" // Điều kiện cơ bản của Search
        );

        List<Object> params = new ArrayList<>();
        params.add("%" + (keyword != null ? keyword : "") + "%"); // Luôn thêm keyword

        // Xây dựng các điều kiện WHERE (y hệt hàm lọc sản phẩm)
        if (priceRange != null && !priceRange.equals("all") && !priceRange.isEmpty()) {
            switch (priceRange) {
                case "under500":
                    sql.append(" AND p.Gia < 500000");
                    break;
                case "500to1m":
                    sql.append(" AND p.Gia BETWEEN 500000 AND 1000000");
                    break;
                case "1mto1m5":
                    sql.append(" AND p.Gia BETWEEN 1000000 AND 1500000");
                    break;
                case "1m5to2m":
                    sql.append(" AND p.Gia BETWEEN 1500000 AND 2000000");
                    break;
                case "over2m":
                    sql.append(" AND p.Gia > 2000000");
                    break;
            }
        }
        if (sizes != null && sizes.length > 0) {
            sql.append(" AND ct.Size IN (");
            for (int i = 0; i < sizes.length; i++) {
                sql.append(i == 0 ? "?" : ",?");
                params.add(sizes[i]);
            }
            sql.append(")");
        }

        // Thi hành câu SQL đếm
        try (Connection conn = DBConnect.getConnection(); PreparedStatement ps = conn.prepareStatement(sql.toString())) {

            for (int i = 0; i < params.size(); i++) {
                ps.setObject(i + 1, params.get(i));
            }

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    total = rs.getInt(1); // Lấy kết quả đếm
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return total;
    }

    /**
     * HÀM 2 MỚI: Lấy sản phẩm THEO TRANG (Paginated)
     */
    public List<Product> getFilteredSearchResults(String keyword, String priceRange, String[] sizes, int pageIndex, int pageSize) {
        List<Product> list = new ArrayList<>();

        StringBuilder sql = new StringBuilder(
                "SELECT DISTINCT p.*, COALESCE(SUM(ct.SoLuong), 0) AS tongSL "
                + "FROM sanpham p "
                + "LEFT JOIN chitietsanpham ct ON p.MaSP = ct.MaSP "
                + "WHERE p.TenSP LIKE ?" // Điều kiện cơ bản của Search
        );

        List<Object> params = new ArrayList<>();
        params.add("%" + (keyword != null ? keyword : "") + "%"); // Luôn thêm keyword

        // 2. Lọc theo Giá
        if (priceRange != null && !priceRange.equals("all") && !priceRange.isEmpty()) {
            switch (priceRange) {
                case "under500":
                    sql.append(" AND p.Gia < 500000");
                    break;
                case "500to1m":
                    sql.append(" AND p.Gia BETWEEN 500000 AND 1000000");
                    break;
                case "1mto1m5":
                    sql.append(" AND p.Gia BETWEEN 1000000 AND 1500000");
                    break;
                case "1m5to2m":
                    sql.append(" AND p.Gia BETWEEN 1500000 AND 2000000");
                    break;
                case "over2m":
                    sql.append(" AND p.Gia > 2000000");
                    break;
            }
        }

        // 3. Lọc theo Size
        if (sizes != null && sizes.length > 0) {
            sql.append(" AND ct.Size IN (");
            for (int i = 0; i < sizes.length; i++) {
                sql.append(i == 0 ? "?" : ",?");
                params.add(sizes[i]);
            }
            sql.append(")");
        }

        sql.append(" GROUP BY p.MaSP, p.TenSP, p.MaDM, p.Gia, p.MoTa, p.HinhAnh ORDER BY p.MaSP");

        // ===== THÊM LOGIC PHÂN TRANG (MySQL/MariaDB) =====
        int offset = (pageIndex - 1) * pageSize;
        sql.append(" LIMIT ? OFFSET ?");
        params.add(pageSize);
        params.add(offset);
        // ===== HẾT PHẦN MỚI =====

        // Thi hành câu SQL
        try (Connection conn = DBConnect.getConnection(); PreparedStatement ps = conn.prepareStatement(sql.toString())) {

            for (int i = 0; i < params.size(); i++) {
                ps.setObject(i + 1, params.get(i));
            }

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Product product = new Product(
                            rs.getString("MaSP"),
                            rs.getString("TenSP"),
                            rs.getString("MaDM"),
                            rs.getBigDecimal("Gia"),
                            rs.getString("MoTa"),
                            rs.getString("HinhAnh")
                    );
                    product.setTongSL(rs.getInt("tongSL"));
                    list.add(product);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
}
