/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import java.util.*;
import java.sql.*;
import model.Category;

/**
 *
 * @author Le Tien Thien
 */
public class CategoryDAO {

    // Lấy tất cả danh mục
    public List<Category> getAllCategories() {
        List<Category> list = new ArrayList<>();
        String sql = "SELECT * FROM danhmuc";
        try (Connection conn = DBConnect.getConnection(); Statement st = conn.createStatement(); ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new Category(
                        rs.getString("MaDM"),
                        rs.getString("TenDM"),
                        rs.getString("MaDMCha")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public Category getCategoryById(String maDM) {
        Category category = null;
        String sql = "SELECT * FROM danhmuc WHERE MaDM = ?";
        try (Connection conn = DBConnect.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, maDM);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                category = new Category();
                category.setMaDM(rs.getString("MaDM"));
                category.setTenDM(rs.getString("TenDM"));
                category.setMaDMCha(rs.getString("MaDMCha"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return category;
    }

    // Thêm danh mục
    public boolean insert(Category c) {
        String sql = "INSERT INTO danhmuc (MaDM, TenDM, MaDMCha) VALUES (?, ?, ?)";
        try (Connection conn = DBConnect.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, c.getMaDM());
            ps.setString(2, c.getTenDM());
            ps.setString(3, c.getMaDMCha());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    // Cập nhật danh mục
    public boolean update(Category c) {
        String sql = "UPDATE danhmuc SET TenDM=?, MaDMCha=? WHERE MaDM=?";
        try (Connection conn = DBConnect.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, c.getTenDM());
            ps.setString(2, c.getMaDMCha());
            ps.setString(3, c.getMaDM());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    // Xóa danh mục
    public boolean delete(String maDM) {
        String sql = "DELETE FROM danhmuc WHERE MaDM=?";
        try (Connection conn = DBConnect.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, maDM);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    /**
     * Tìm kiếm danh mục theo Tên danh mục.
     */
    public List<Category> searchByName(String keyword) {
        List<Category> list = new ArrayList<>();
        String sql = "SELECT * FROM DanhMuc WHERE TenDM LIKE ?";

        try (Connection conn = DBConnect.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, "%" + keyword + "%");

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Category c = new Category(
                            rs.getString("MaDM"),
                            rs.getString("TenDM"),
                            rs.getString("MaDMCha")
                    );
                    list.add(c);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    public boolean isCategoryExist(String maDM) {
        String sql = "SELECT COUNT(*) FROM danhmuc WHERE MaDM = ?";

        // Sử dụng try-with-resources dựa trên cách kết nối của bạn
        try (Connection conn = DBConnect.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, maDM);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    // Lấy kết quả đếm (ở cột 1)
                    return rs.getInt(1) > 0; // Trả về true nếu đếm được > 0 (tức là đã tồn tại)
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false; // Trả về false nếu có lỗi hoặc không tìm thấy
    }

    public List<Category> getFeaturedCategories() {
        List<Category> list = new ArrayList<>();

        // SQL này chọn chính xác 4 danh mục theo Tên
        // và sắp xếp theo thứ tự bạn muốn (Bóng đá -> Bóng rổ -> Cầu lông -> Pickleball)
        String sql = "SELECT * FROM danhmuc "
                + "WHERE TenDM IN (N'Bóng đá', N'Bóng rổ', N'Cầu lông', N'Pickleball') "
                + "ORDER BY CASE TenDM "
                + "    WHEN N'Bóng đá' THEN 1 "
                + "    WHEN N'Bóng rổ' THEN 2 "
                + "    WHEN N'Cầu lông' THEN 3 "
                + "    WHEN N'Pickleball' THEN 4 "
                + "    ELSE 5 "
                + "END ASC";

        try (Connection conn = DBConnect.getConnection(); Statement st = conn.createStatement(); ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                Category category = new Category(
                        rs.getString("MaDM"),
                        rs.getString("TenDM"),
                        rs.getString("MaDMCha")
                );
                list.add(category);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public List<Category> getSubCategories(String maDMCha) {
        List<Category> list = new ArrayList<>();
        // Câu SQL tìm tất cả danh mục có MaDMCha khớp với ID được cung cấp
        String sql = "SELECT * FROM danhmuc WHERE MaDMCha = ?";

        try (Connection conn = DBConnect.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, maDMCha);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(new Category(
                            rs.getString("MaDM"),
                            rs.getString("TenDM"),
                            rs.getString("MaDMCha")
                    ));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace(); // In lỗi ra console nếu có sự cố
        }
        return list; // Trả về danh sách (có thể rỗng nếu không tìm thấy con)
    }
}
