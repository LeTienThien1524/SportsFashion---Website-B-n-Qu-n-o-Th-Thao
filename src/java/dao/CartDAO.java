/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import java.util.*;
import java.sql.*;
import model.Cart;
import model.CartDetail;

/**
 *
 * @author Le Tien Thien
 */
public class CartDAO {

    private CartDetailDAO cartDetailDAO = new CartDetailDAO();

    public Cart getOrCreateCart(int maND) {

        // 1. Tìm giỏ hàng 'Chưa đặt'
        String sqlSelect = "SELECT * FROM giohang WHERE MaND = ? AND TrangThai = 'Chưa đặt'";

        // Dùng try-with-resources cho Connection
        try (Connection conn = DBConnect.getConnection()) {

            try (PreparedStatement psSelect = conn.prepareStatement(sqlSelect)) {
                psSelect.setInt(1, maND);
                ResultSet rs = psSelect.executeQuery();

                if (rs.next()) {
                    // 2.A. TÌM THẤY: Tải giỏ hàng và chi tiết
                    Cart cart = new Cart(
                            rs.getInt("MaGH"),
                            rs.getInt("MaND"),
                            rs.getTimestamp("NgayTao"),
                            rs.getString("TrangThai")
                    );
                    // Lấy chi tiết giỏ hàng (dùng hàm từ CartDetailDAO)
                    List<CartDetail> details = cartDetailDAO.getByCartWithProductInfo(cart.getMaGH());
                    cart.setCartDetails(details);
                    return cart;

                } else {
                    // 2.B. KHÔNG TÌM THẤY: Tạo giỏ hàng mới

                    // Câu lệnh INSERT không cần MaGH (vì nó là AUTO_INCREMENT)
                    // Dùng NOW() của MySQL/MariaDB để lấy ngày giờ hiện tại
                    String sqlInsert = "INSERT INTO giohang (MaND, NgayTao, TrangThai) VALUES (?, NOW(), 'Chưa đặt')";

                    // Cần lấy key tự tăng (MaGH) trả về
                    try (PreparedStatement psInsert = conn.prepareStatement(sqlInsert, Statement.RETURN_GENERATED_KEYS)) {
                        psInsert.setInt(1, maND);
                        psInsert.executeUpdate();

                        try (ResultSet generatedKeys = psInsert.getGeneratedKeys()) {
                            if (generatedKeys.next()) {
                                int newMaGH = generatedKeys.getInt(1); // Lấy MaGH vừa tạo
                                Cart newCart = new Cart();
                                newCart.setMaGH(newMaGH);
                                newCart.setMaND(maND);
                                newCart.setTrangThai("Chưa đặt");
                                newCart.setCartDetails(new ArrayList<CartDetail>()); // Trả về giỏ rỗng
                                return newCart;
                            }
                        }
                    }
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null; // Trả về null nếu có lỗi nghiêm trọng
    }

    // Lấy giỏ hàng của user kèm danh sách chi tiết sản phẩm
    public Cart getCartByUserWithDetails(int maND) {
        String sql = "SELECT * FROM giohang WHERE MaND=?";
        try (Connection conn = DBConnect.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, maND);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                Cart cart = new Cart(
                        rs.getInt("MaGH"),
                        rs.getInt("MaND"),
                        rs.getTimestamp("NgayTao"),
                        rs.getString("TrangThai")
                );
                // Lấy chi tiết giỏ hàng kèm thông tin sản phẩm
                List<CartDetail> details = cartDetailDAO.getByCartWithProductInfo(cart.getMaGH());
                cart.setCartDetails(details);
                return cart;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    // Lấy tất cả giỏ hàng (ví dụ cho admin) kèm chi tiết sản phẩm
    public List<Cart> getAllCartsWithDetails() {
        List<Cart> list = new ArrayList<>();
        String sql = "SELECT * FROM giohang";
        try (Connection conn = DBConnect.getConnection(); Statement st = conn.createStatement(); ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                Cart cart = new Cart(
                        rs.getInt("MaGH"),
                        rs.getInt("MaND"),
                        rs.getTimestamp("NgayTao"),
                        rs.getString("TrangThai")
                );
                List<CartDetail> details = cartDetailDAO.getByCartWithProductInfo(cart.getMaGH());
                cart.setCartDetails(details);
                list.add(cart);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    // Tạo giỏ hàng mới
    public boolean insert(Cart cart) {
        String sql = "INSERT INTO giohang (MaGH, MaND, NgayTao, TrangThai) VALUES (?, ?, ?, ?)";
        try (Connection conn = DBConnect.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, cart.getMaGH());
            ps.setInt(2, cart.getMaND());
            ps.setTimestamp(3, new Timestamp(cart.getNgayTao().getTime()));
            ps.setString(4, cart.getTrangThai());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    // Cập nhật trạng thái giỏ hàng
    public boolean updateStatus(int maGH, String trangThai) {
        String sql = "UPDATE giohang SET TrangThai=? WHERE MaGH=?";
        try (Connection conn = DBConnect.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, trangThai);
            ps.setInt(2, maGH);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
}
