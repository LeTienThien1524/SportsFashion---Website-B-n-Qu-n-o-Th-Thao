/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import java.util.*;
import java.sql.*;
import model.ProductDetail;

/**
 *
 * @author Le Tien Thien
 */
public class ProductDetailDAO {

    // 🔹 Lấy danh sách chi tiết sản phẩm theo mã sản phẩm (Đổi tên)
    public List<ProductDetail> getDetailsByMaSP(String maSP) {
        List<ProductDetail> list = new ArrayList<>();
        String sql = "SELECT * FROM chitietsanpham WHERE MaSP = ?";
        try (Connection conn = DBConnect.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, maSP);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                ProductDetail pd = new ProductDetail(
                        rs.getString("MaSP"),
                        rs.getString("Size"),
                        rs.getInt("SoLuong")
                );
                list.add(pd);
            }
        } catch (SQLException e) {
            System.err.println("Lỗi khi lấy chi tiết sản phẩm theo MaSP: " + e.getMessage());
        }
        return list;
    }

    // 🔹 Gộp (Thêm/Cập nhật) chi tiết sản phẩm (Logic Upsert)
    public boolean addOrUpdateDetail(ProductDetail detail) {
        // 1. Thử UPDATE trước
        String sqlUpdate = "UPDATE chitietsanpham SET SoLuong = ? WHERE MaSP = ? AND Size = ?";
        try (Connection conn = DBConnect.getConnection()) {

            try (PreparedStatement psUpdate = conn.prepareStatement(sqlUpdate)) {
                psUpdate.setInt(1, detail.getSoLuong());
                psUpdate.setString(2, detail.getMaSP());
                psUpdate.setString(3, detail.getSize());

                int rowsAffected = psUpdate.executeUpdate();
                if (rowsAffected > 0) {
                    return true; // Update thành công
                }
            } // psUpdate tự đóng

            // 2. Nếu UPDATE 0 dòng (vì size chưa có), thì INSERT
            String sqlInsert = "INSERT INTO chitietsanpham (MaSP, Size, SoLuong) VALUES (?, ?, ?)";
            try (PreparedStatement psInsert = conn.prepareStatement(sqlInsert)) {
                psInsert.setString(1, detail.getMaSP());
                psInsert.setString(2, detail.getSize());
                psInsert.setInt(3, detail.getSoLuong());
                return psInsert.executeUpdate() > 0; // Insert thành công
            } // psInsert tự đóng

        } catch (SQLException e) {
            System.err.println("Lỗi khi add/update chi tiết sản phẩm: " + e.getMessage());
        }
        return false;
    }

    // 🔹 Xóa chi tiết sản phẩm theo mã và size (Đổi tên)
    public boolean deleteDetail(String maSP, String size) {
        String sql = "DELETE FROM chitietsanpham WHERE MaSP = ? AND Size = ?";
        try (Connection conn = DBConnect.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, maSP);
            ps.setString(2, size);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Lỗi khi xóa chi tiết sản phẩm: " + e.getMessage());
        }
        return false;
    }
}
