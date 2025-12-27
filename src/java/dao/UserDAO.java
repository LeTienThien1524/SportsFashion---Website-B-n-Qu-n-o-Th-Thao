/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import model.User;

/**
 *
 * @author Le Tien Thien
 */
public class UserDAO {

    // Đăng ký tài khoản
    public boolean register(User user) {
        String sql = "INSERT INTO nguoidung (TenND, MatKhau, Email, SoDienThoai, DiaChi, Quyen) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = DBConnect.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, user.getTenND());
            ps.setString(2, user.getMatKhau());
            ps.setString(3, user.getEmail());
            ps.setString(4, user.getSoDienThoai());
            ps.setString(5, user.getDiaChi());
            ps.setString(6, user.getQuyen());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    // Kiểm tra email đã tồn tại chưa
    public boolean isEmailExist(String email) {
        String sql = "SELECT * FROM nguoidung WHERE Email = ?";
        try (Connection conn = DBConnect.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, email);
            ResultSet rs = ps.executeQuery();
            return rs.next(); // nếu có kết quả → email đã tồn tại
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean isEmailExistForAnotherUser(String email, int maND) {
        // Câu SQL: Đếm tất cả người dùng có email này, NGOẠI TRỪ người dùng có maND này
        String sql = "SELECT COUNT(*) FROM NguoiDung WHERE email = ? AND maND != ?";
        try (Connection conn = DBConnect.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, email);
            ps.setInt(2, maND); // Loại trừ ID của chính user này

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    // Trả về true nếu đếm được > 0 (tức là email đã tồn tại ở người khác)
                    return rs.getInt(1) > 0;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    // Đăng nhập
    public User login(String email, String matKhau) {
        String sql = "SELECT * FROM nguoidung WHERE Email = ? AND MatKhau = ?";
        try (Connection conn = DBConnect.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, email);
            ps.setString(2, matKhau);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new User(
                        rs.getInt("MaND"),
                        rs.getString("TenND"),
                        rs.getString("MatKhau"),
                        rs.getString("Email"),
                        rs.getString("SoDienThoai"),
                        rs.getString("DiaChi"),
                        rs.getString("Quyen")
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    // Lấy danh sách tất cả người dùng (dành cho admin)
    public List<User> getAllUsers() {
        List<User> list = new ArrayList<>();
        String sql = "SELECT * FROM nguoidung";
        try (Connection conn = DBConnect.getConnection(); Statement st = conn.createStatement(); ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new User(
                        rs.getInt("MaND"),
                        rs.getString("TenND"),
                        rs.getString("MatKhau"),
                        rs.getString("Email"),
                        rs.getString("SoDienThoai"),
                        rs.getString("DiaChi"),
                        rs.getString("Quyen")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    // Cập nhật thông tin người dùng
    public boolean updateUser(User user) {
        String sql = "UPDATE NguoiDung SET TenND = ?, Email = ?, SoDienThoai = ?, DiaChi = ? WHERE MaND = ?";
        try (Connection conn = DBConnect.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, user.getTenND());
            ps.setString(2, user.getEmail());
            ps.setString(3, user.getSoDienThoai());
            ps.setString(4, user.getDiaChi());
            ps.setInt(5, user.getMaND());
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public User getUserById(int maND) {
        User user = null;
        String sql = "SELECT * FROM nguoidung WHERE MaND = ?";
        try (Connection conn = DBConnect.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, maND);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                user = new User();
                user.setMaND(rs.getInt("MaND"));
                user.setTenND(rs.getString("TenND"));
                user.setMatKhau(rs.getString("MatKhau"));
                user.setEmail(rs.getString("Email"));
                user.setSoDienThoai(rs.getString("SoDienThoai"));
                user.setDiaChi(rs.getString("DiaChi"));
                user.setQuyen(rs.getString("Quyen"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return user;
    }

    /**
     * Tìm kiếm người dùng theo Tên, Email hoặc Mã ND. (Đã sửa để dùng CAST(MaND
     * AS CHAR) cho tìm kiếm và rs.getInt("MaND"))
     */
    public List<User> searchUsers(String keyword) {
        List<User> list = new ArrayList<>();
        // Tìm kiếm ở cột TenND, Email, và MaND (CAST MaND sang CHAR để LIKE)
        String sql = "SELECT * FROM NguoiDung WHERE TenND LIKE ? OR Email LIKE ? OR CAST(MaND AS CHAR) LIKE ?";

        try (Connection conn = DBConnect.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

            String searchKeyword = "%" + keyword + "%";
            ps.setString(1, searchKeyword);
            ps.setString(2, searchKeyword);
            ps.setString(3, searchKeyword);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(new User(
                            rs.getInt("MaND"),
                            rs.getString("TenND"),
                            rs.getString("MatKhau"),
                            rs.getString("Email"),
                            rs.getString("SoDienThoai"),
                            rs.getString("DiaChi"),
                            rs.getString("Quyen")
                    ));
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    public boolean delete(int maND) {
        String sql = "DELETE FROM NguoiDung WHERE MaND = ?";
        try (Connection conn = DBConnect.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, maND);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean updateUserByAdmin(User user, String newMatKhau) {
        // Bắt đầu câu SQL
        StringBuilder sql = new StringBuilder("UPDATE NguoiDung SET TenND = ?, Email = ?, SoDienThoai = ?, DiaChi = ?, Quyen = ?");

        // Chỉ thêm phần cập nhật MatKhau nếu newMatKhau không rỗng
        if (newMatKhau != null && !newMatKhau.isEmpty()) {
            sql.append(", MatKhau = ?");
        }

        sql.append(" WHERE MaND = ?");

        try (Connection conn = DBConnect.getConnection(); PreparedStatement ps = conn.prepareStatement(sql.toString())) {

            ps.setString(1, user.getTenND());
            ps.setString(2, user.getEmail());
            ps.setString(3, user.getSoDienThoai());
            ps.setString(4, user.getDiaChi());
            ps.setString(5, user.getQuyen());

            if (newMatKhau != null && !newMatKhau.isEmpty()) {
                ps.setString(6, newMatKhau);
                ps.setInt(7, user.getMaND());
            } else {
                ps.setInt(6, user.getMaND());
            }

            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean updatePassword(int maND, String newPassword) {
        String sql = "UPDATE nguoidung SET MatKhau = ? WHERE MaND = ?";

        try (Connection conn = DBConnect.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, newPassword);
            ps.setInt(2, maND);

            int rowsAffected = ps.executeUpdate();
            return rowsAffected > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // Kiểm tra người dùng có đơn hàng chưa
    public boolean hasOrders(int maND) {
        String sql = "SELECT COUNT(*) FROM donhang WHERE MaND = ?";
        try (Connection conn = DBConnect.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, maND);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getInt(1) > 0; // Có đơn hàng => true
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
}
