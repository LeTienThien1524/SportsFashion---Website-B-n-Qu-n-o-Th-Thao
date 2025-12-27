/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import java.math.BigDecimal;
import java.util.*;
import java.sql.*;
import java.util.logging.Level;
import java.util.logging.Logger;
import model.Cart;
import model.CartDetail;
import model.Order;
import model.OrderDetail;
import model.User;

/**
 *
 * @author Le Tien Thien
 */
public class OrderDAO {

    private OrderDetailDAO orderDetailDAO = new OrderDetailDAO();

    // Lấy đơn hàng theo MaDH kèm chi tiết sản phẩm
    public Order getOrderWithDetails(String maDH) {
        String sql = "SELECT * FROM donhang WHERE MaDH=?";
        try (Connection conn = DBConnect.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, maDH);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                Order order = new Order(
                        rs.getString("MaDH"),
                        rs.getInt("MaND"),
                        rs.getTimestamp("NgayDat"),
                        rs.getString("TrangThai"),
                        rs.getBigDecimal("TongTien")
                );
                // --- Đọc thông tin giao hàng ---
                order.setTenNguoiNhan(rs.getString("TenNguoiNhan"));
                order.setSoDienThoai(rs.getString("SoDienThoai"));
                order.setDiaChiGiaoHang(rs.getString("DiaChiGiaoHang"));
                order.setPhuongThucTT(rs.getString("PhuongThucTT"));
                // -----------------------------

                List<OrderDetail> details = orderDetailDAO.getByOrderWithProductInfo(order.getMaDH());
                order.setOrderDetails(details);
                return order;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    // Lấy tất cả đơn hàng (ví dụ cho admin) kèm chi tiết sản phẩm
    public List<Order> getAllOrdersWithDetails() {
        List<Order> list = new ArrayList<>();
        String sql = "SELECT * FROM donhang ORDER BY NgayDat DESC";
        try (Connection conn = DBConnect.getConnection(); Statement st = conn.createStatement(); ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                Order order = new Order(
                        rs.getString("MaDH"),
                        rs.getInt("MaND"),
                        rs.getTimestamp("NgayDat"),
                        rs.getString("TrangThai"),
                        rs.getBigDecimal("TongTien")
                );
                // --- Đọc thông tin giao hàng ---
                order.setTenNguoiNhan(rs.getString("TenNguoiNhan"));
                order.setSoDienThoai(rs.getString("SoDienThoai"));
                order.setDiaChiGiaoHang(rs.getString("DiaChiGiaoHang"));
                order.setPhuongThucTT(rs.getString("PhuongThucTT"));
                // -----------------------------

                List<OrderDetail> details = orderDetailDAO.getByOrderWithProductInfo(order.getMaDH());
                order.setOrderDetails(details);
                list.add(order);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    // Lấy tất cả đơn hàng của user theo MaND kèm chi tiết sản phẩm
    public List<Order> getOrdersByUserWithDetails(int maND) {
        List<Order> orders = new ArrayList<>();
        String sql = "SELECT * FROM donhang WHERE MaND=? ORDER BY NgayDat DESC";
        try (Connection conn = DBConnect.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, maND);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Order order = new Order(
                        rs.getString("MaDH"),
                        rs.getInt("MaND"),
                        rs.getTimestamp("NgayDat"),
                        rs.getString("TrangThai"),
                        rs.getBigDecimal("TongTien")
                );
                // --- Đọc thông tin giao hàng ---
                order.setTenNguoiNhan(rs.getString("TenNguoiNhan"));
                order.setSoDienThoai(rs.getString("SoDienThoai"));
                order.setDiaChiGiaoHang(rs.getString("DiaChiGiaoHang"));
                order.setPhuongThucTT(rs.getString("PhuongThucTT"));
                // -----------------------------

                List<OrderDetail> details = orderDetailDAO.getByOrderWithProductInfo(order.getMaDH());
                order.setOrderDetails(details);
                orders.add(order);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return orders;
    }

    public List<Order> getOrdersByUserId(int maND) {
        List<Order> list = new ArrayList<>();
        String sql = "SELECT * FROM donhang WHERE MaND = ? ORDER BY NgayDat DESC";

        try (Connection conn = DBConnect.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, maND);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Order order = new Order();
                order.setMaDH(rs.getString("MaDH"));
                order.setMaND(rs.getInt("MaND"));
                order.setNgayDat(rs.getTimestamp("NgayDat"));
                order.setTrangThai(rs.getString("TrangThai"));
                order.setTongTien(rs.getBigDecimal("TongTien"));

                // --- Đọc thông tin giao hàng ---
                order.setTenNguoiNhan(rs.getString("TenNguoiNhan"));
                order.setSoDienThoai(rs.getString("SoDienThoai"));
                order.setDiaChiGiaoHang(rs.getString("DiaChiGiaoHang"));
                order.setPhuongThucTT(rs.getString("PhuongThucTT"));
                // -----------------------------

                list.add(order);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    // Thêm đơn hàng mới (Hàm này ít dùng, chủ yếu dùng placeOrderTransaction)
    public boolean insert(Order order) {
        // Cập nhật câu SQL Insert
        String sql = "INSERT INTO donhang (MaDH, MaND, NgayDat, TrangThai, TongTien, TenNguoiNhan, SoDienThoai, DiaChiGiaoHang, PhuongThucTT) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = DBConnect.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, order.getMaDH());
            ps.setInt(2, order.getMaND());
            ps.setTimestamp(3, new Timestamp(order.getNgayDat().getTime()));
            ps.setString(4, order.getTrangThai());
            ps.setBigDecimal(5, order.getTongTien());

            ps.setString(6, order.getTenNguoiNhan());
            ps.setString(7, order.getSoDienThoai());
            ps.setString(8, order.getDiaChiGiaoHang());
            ps.setString(9, order.getPhuongThucTT());

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    // Sửa signature hàm này để nhận thêm thông tin giao hàng
    public Order placeOrderTransaction(Cart cart, User user, String tenNguoiNhan, String sdt, String diaChi, String pttt) {
        Connection conn = null;
        Order newOrder = null;

        String maDH = "DH_" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        Timestamp now = new Timestamp(System.currentTimeMillis());

        try {
            conn = DBConnect.getConnection();
            conn.setAutoCommit(false); // BẮT ĐẦU TRANSACTION

            // 1. INSERT DONHANG (Cập nhật thêm 4 cột mới)
            String sqlOrder = "INSERT INTO donhang (MaDH, MaND, NgayDat, TrangThai, TongTien, TenNguoiNhan, SoDienThoai, DiaChiGiaoHang, PhuongThucTT) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
            try (PreparedStatement ps = conn.prepareStatement(sqlOrder)) {
                ps.setString(1, maDH);
                ps.setInt(2, user.getMaND());
                ps.setTimestamp(3, now);
                ps.setString(4, "Chờ xử lý");
                ps.setBigDecimal(5, cart.getTotalPrice());

                // Set 4 tham số mới
                ps.setString(6, tenNguoiNhan);
                ps.setString(7, sdt);
                ps.setString(8, diaChi);
                ps.setString(9, pttt);

                ps.executeUpdate();
            }

            // 2. INSERT CHITIETDONHANG
            String sqlDetail = "INSERT INTO chitietdonhang (MaDH, MaSP, Size, SoLuong, GiaBan) VALUES (?, ?, ?, ?, ?)";
            try (PreparedStatement ps = conn.prepareStatement(sqlDetail)) {
                for (CartDetail item : cart.getCartDetails()) {
                    ps.setString(1, maDH);
                    ps.setString(2, item.getMaSP());
                    ps.setString(3, item.getSize());
                    ps.setInt(4, item.getSoLuong());
                    ps.setBigDecimal(5, item.getGia());
                    ps.addBatch();
                }
                ps.executeBatch();
            }

            // 3. KHỞI TẠO ĐỐI TƯỢNG ĐỂ TRẢ VỀ
            newOrder = new Order(maDH, user.getMaND(), now, "Chờ xử lý", cart.getTotalPrice());
            // Set thêm thông tin giao hàng vào object trả về
            newOrder.setTenNguoiNhan(tenNguoiNhan);
            newOrder.setSoDienThoai(sdt);
            newOrder.setDiaChiGiaoHang(diaChi);
            newOrder.setPhuongThucTT(pttt);

            // ==================================================================
            // 4. [THÊM MỚI] XÓA SẠCH GIỎ HÀNG TRONG DATABASE
            // ==================================================================
            String sqlClearCart = "DELETE FROM chitietgiohang WHERE MaGH = ?";
            try (PreparedStatement psClear = conn.prepareStatement(sqlClearCart)) {
                psClear.setInt(1, cart.getMaGH()); // Lấy Mã Giỏ Hàng từ đối tượng Cart
                psClear.executeUpdate();
            }
            // ==================================================================

            conn.commit(); // Cam kết dữ liệu

        } catch (Exception e) {
            e.printStackTrace();
            newOrder = null;
            if (conn != null) try {
                conn.rollback();
            } catch (SQLException ex) {
            }
        } finally {
            if (conn != null) try {
                conn.setAutoCommit(true);
                conn.close();
            } catch (SQLException e) {
            }
        }

        return newOrder;
    }

    /**
     * Lấy riêng thông tin giao hàng từ bảng donhang.
     */
    public Map<String, String> getShippingInfo(String maDH) {
        Map<String, String> shippingInfo = new HashMap<>();
        // Sửa SQL để lấy đúng tên cột mới trong DB
        String sql = "SELECT DiaChiGiaoHang, SoDienThoai, TenNguoiNhan, PhuongThucTT FROM donhang WHERE MaDH = ?";

        try (Connection conn = DBConnect.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, maDH);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    shippingInfo.put("diaChi", rs.getString("DiaChiGiaoHang"));
                    shippingInfo.put("sdt", rs.getString("SoDienThoai"));
                    shippingInfo.put("tenNguoiNhan", rs.getString("TenNguoiNhan"));
                    shippingInfo.put("phuongThucTT", rs.getString("PhuongThucTT"));

                    // Vì chưa có cột PhiVanChuyen, gán mặc định là 0
                    shippingInfo.put("phiVanChuyen", "0");
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return shippingInfo;
    }

    /**
     * Lấy Chi tiết đơn hàng cơ bản và chi tiết sản phẩm.
     */
    public Order getOrderDetailByOrderIdAndUserId(String maDH, int maND) {
        Order order = null;

        // SELECT * để lấy hết các cột mới
        String sql = "SELECT * FROM donhang WHERE MaDH = ? AND MaND = ?";

        try (Connection conn = DBConnect.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, maDH);
            ps.setInt(2, maND);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    order = new Order(
                            rs.getString("MaDH"),
                            rs.getInt("MaND"),
                            rs.getTimestamp("NgayDat"),
                            rs.getString("TrangThai"),
                            rs.getBigDecimal("TongTien")
                    );

                    // --- Đọc thông tin giao hàng ---
                    order.setTenNguoiNhan(rs.getString("TenNguoiNhan"));
                    order.setSoDienThoai(rs.getString("SoDienThoai"));
                    order.setDiaChiGiaoHang(rs.getString("DiaChiGiaoHang"));
                    order.setPhuongThucTT(rs.getString("PhuongThucTT"));
                    // -----------------------------

                    // Tải chi tiết sản phẩm (orderDetails)
                    List<OrderDetail> details = orderDetailDAO.getByOrderWithProductInfo(order.getMaDH());
                    order.setOrderDetails(details);
                }
            }
        } catch (SQLException e) {
            Logger.getLogger(OrderDAO.class.getName()).log(Level.SEVERE, "Lỗi khi tải chi tiết đơn hàng.", e);
            e.printStackTrace();
        }
        return order;
    }

    // GIỮ NGUYÊN CÁC HÀM CŨ KHÁC KHÔNG BỊ ẢNH HƯỞNG (updateStatus, delete, getMonthlyRevenue, searchOrders...)
    public boolean updateStatus(String maDH, String trangThai) {
        String sql = "UPDATE donhang SET TrangThai=? WHERE MaDH=?";
        try (Connection conn = DBConnect.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, trangThai);
            ps.setString(2, maDH);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public Map<Integer, Double> getMonthlyRevenue() {
        Map<Integer, Double> revenue = new HashMap<>();
        String sql = "SELECT MONTH(NgayDat) AS thang, SUM(TongTien) AS doanhthu "
                + "FROM donhang "
                + "WHERE TrangThai = 'Đã giao' "
                + "GROUP BY MONTH(NgayDat)";

        try (Connection conn = DBConnect.getConnection(); PreparedStatement ps = conn.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                revenue.put(rs.getInt("thang"), rs.getDouble("doanhthu"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return revenue;
    }

    public List<Order> getRecentOrders(int limit) {
        List<Order> list = new ArrayList<>();
        String sql = "SELECT * FROM donhang ORDER BY NgayDat DESC LIMIT ?";

        try (Connection conn = DBConnect.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, limit);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Order o = new Order();
                o.setMaDH(rs.getString("MaDH"));
                o.setMaND(rs.getInt("MaND"));
                o.setNgayDat(rs.getTimestamp("NgayDat"));
                o.setTongTien(rs.getBigDecimal("TongTien"));
                o.setTrangThai(rs.getString("TrangThai"));
                o.setTenNguoiNhan(rs.getString("TenNguoiNhan"));
                o.setPhuongThucTT(rs.getString("PhuongThucTT"));
                list.add(o);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    public List<Order> searchOrders(String keyword) {
        List<Order> list = new ArrayList<>();
        // Cập nhật tìm kiếm theo cả Tên người nhận và SĐT
        String sql = "SELECT * FROM donhang WHERE MaDH LIKE ? OR TenNguoiNhan LIKE ? OR SoDienThoai LIKE ?";

        try (Connection conn = DBConnect.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

            String searchKeyword = "%" + keyword + "%";
            ps.setString(1, searchKeyword);
            ps.setString(2, searchKeyword);
            ps.setString(3, searchKeyword);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Order order = new Order(
                            rs.getString("MaDH"),
                            rs.getInt("MaND"),
                            rs.getTimestamp("NgayDat"),
                            rs.getString("TrangThai"),
                            rs.getBigDecimal("TongTien")
                    );

                    order.setTenNguoiNhan(rs.getString("TenNguoiNhan"));
                    order.setSoDienThoai(rs.getString("SoDienThoai"));
                    order.setDiaChiGiaoHang(rs.getString("DiaChiGiaoHang"));
                    order.setPhuongThucTT(rs.getString("PhuongThucTT"));

                    List<OrderDetail> details = orderDetailDAO.getByOrderWithProductInfo(order.getMaDH());
                    order.setOrderDetails(details);
                    list.add(order);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    public boolean delete(String maDH) {
        String sqlDeleteDetails = "DELETE FROM chitietdonhang WHERE MaDH = ?";
        String sqlDeleteOrder = "DELETE FROM donhang WHERE MaDH = ?";

        try (Connection conn = DBConnect.getConnection()) {
            conn.setAutoCommit(false);

            try (PreparedStatement psDetails = conn.prepareStatement(sqlDeleteDetails)) {
                psDetails.setString(1, maDH);
                psDetails.executeUpdate();
            }

            try (PreparedStatement psOrder = conn.prepareStatement(sqlDeleteOrder)) {
                psOrder.setString(1, maDH);
                int rowsAffected = psOrder.executeUpdate();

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
            try (Connection conn = DBConnect.getConnection()) {
                conn.rollback();
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
        }
        return false;
    }

    public Map<String, Integer> getOrderCountPerCategory() {
        Map<String, Integer> orderCountMap = new LinkedHashMap<>();

        String sql = "SELECT \n"
                + "    dm.TenDM, \n"
                + "    COUNT(DISTINCT dh.MaDH) AS SoLuongDonHang\n"
                + "FROM \n"
                + "    donhang dh\n"
                + "JOIN \n"
                + "    chitietdonhang ct ON dh.MaDH = ct.MaDH\n"
                + "JOIN \n"
                + "    sanpham sp ON ct.MaSP = sp.MaSP\n"
                + "JOIN \n"
                + "    danhmuc dm ON sp.MaDM = dm.MaDM\n"
                + "WHERE dh.TrangThai = 'Đã giao' \n"
                + "GROUP BY \n"
                + "    dm.TenDM\n"
                + "ORDER BY \n"
                + "    SoLuongDonHang DESC;";

        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            conn = DBConnect.getConnection();
            ps = conn.prepareStatement(sql);
            rs = ps.executeQuery();

            while (rs.next()) {
                String categoryName = rs.getString("TenDM");
                int orderCount = rs.getInt("SoLuongDonHang");
                orderCountMap.put(categoryName, orderCount);
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                if (rs != null) {
                    rs.close();
                }
                if (ps != null) {
                    ps.close();
                }
                if (conn != null) {
                    conn.close();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return orderCountMap;
    }

    public int countCompletedOrders() {
        String sql = "SELECT COUNT(*) FROM donhang WHERE TrangThai = 'Đã giao'";
        try (Connection conn = DBConnect.getConnection(); PreparedStatement ps = conn.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
            if (rs.next()) {
                return rs.getInt(1);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return 0;
    }

    public BigDecimal getTotalCompletedRevenue() {
        String sql = "SELECT SUM(TongTien) FROM donhang WHERE TrangThai = 'Đã giao'";
        try (Connection conn = DBConnect.getConnection(); PreparedStatement ps = conn.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
            if (rs.next()) {
                BigDecimal revenue = rs.getBigDecimal(1);
                return (revenue == null) ? BigDecimal.ZERO : revenue;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return BigDecimal.ZERO;
    }
}
