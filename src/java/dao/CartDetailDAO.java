/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import java.util.*;
import java.sql.*;
import model.CartDetail;

/**
 *
 * @author Le Tien Thien
 */
public class CartDetailDAO {

    public boolean insert(CartDetail cd) {
        String sql = "INSERT INTO chitietgiohang (MaGH, MaSP, Size, SoLuong) VALUES (?, ?, ?, ?)";
        try (Connection conn = DBConnect.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, cd.getMaGH());
            ps.setString(2, cd.getMaSP());
            ps.setString(3, cd.getSize());
            ps.setInt(4, cd.getSoLuong());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public List<CartDetail> getByCart(int maGH) {
        List<CartDetail> list = new ArrayList<>();
        String sql = "SELECT * FROM chitietgiohang WHERE MaGH=?";
        try (Connection conn = DBConnect.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, maGH);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new CartDetail(
                        rs.getInt("MaGH"),
                        rs.getString("MaSP"),
                        rs.getString("Size"),
                        rs.getInt("SoLuong")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public boolean updateQuantity(int maGH, String maSP, String size, int soLuong) {
        String sql = "UPDATE chitietgiohang SET SoLuong=? WHERE MaGH=? AND MaSP=? AND Size=?";
        try (Connection conn = DBConnect.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, soLuong);
            ps.setInt(2, maGH);
            ps.setString(3, maSP);
            ps.setString(4, size);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean delete(int maGH, String maSP, String size) {
        String sql = "DELETE FROM chitietgiohang WHERE MaGH=? AND MaSP=? AND Size=?";
        try (Connection conn = DBConnect.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, maGH);
            ps.setString(2, maSP);
            ps.setString(3, size);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    // Lấy chi tiết giỏ hàng kèm thông tin sản phẩm
    public List<CartDetail> getByCartWithProductInfo(int maGH) {
        List<CartDetail> list = new ArrayList<>();
        String sql = "SELECT cg.MaGH, cg.MaSP, cg.Size, cg.SoLuong, sp.TenSP, sp.HinhAnh, sp.Gia "
                + "FROM chitietgiohang cg "
                + "JOIN sanpham sp ON cg.MaSP = sp.MaSP "
                + "WHERE cg.MaGH=?";
        try (Connection conn = DBConnect.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, maGH);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                CartDetail cd = new CartDetail(
                        rs.getInt("MaGH"),
                        rs.getString("MaSP"),
                        rs.getString("Size"),
                        rs.getInt("SoLuong")
                );
                cd.setTenSP(rs.getString("TenSP"));
                cd.setHinhAnh(rs.getString("HinhAnh"));
                cd.setGia(rs.getBigDecimal("Gia"));
                list.add(cd);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    // ===== Thêm 2 phương thức tiện lợi =====
    // Thêm sản phẩm vào giỏ, nếu có rồi thì cộng số lượng
    public boolean addToCart(int maGH, String maSP, String size, int soLuong) {
        String checkSql = "SELECT SoLuong FROM chitietgiohang WHERE MaGH=? AND MaSP=? AND Size=?";
        String insertSql = "INSERT INTO chitietgiohang(MaGH, MaSP, Size, SoLuong) VALUES(?, ?, ?, ?)";
        String updateSql = "UPDATE chitietgiohang SET SoLuong=? WHERE MaGH=? AND MaSP=? AND Size=?";

        try (Connection conn = DBConnect.getConnection()) {
            PreparedStatement psCheck = conn.prepareStatement(checkSql);
            psCheck.setInt(1, maGH);
            psCheck.setString(2, maSP);
            psCheck.setString(3, size);
            ResultSet rs = psCheck.executeQuery();

            if (rs.next()) { // sản phẩm đã có → cộng số lượng
                int currentQty = rs.getInt("SoLuong");
                PreparedStatement psUpdate = conn.prepareStatement(updateSql);
                psUpdate.setInt(1, currentQty + soLuong);
                psUpdate.setInt(2, maGH);
                psUpdate.setString(3, maSP);
                psUpdate.setString(4, size);
                return psUpdate.executeUpdate() > 0;
            } else { // chưa có → insert mới
                PreparedStatement psInsert = conn.prepareStatement(insertSql);
                psInsert.setInt(1, maGH);
                psInsert.setString(2, maSP);
                psInsert.setString(3, size);
                psInsert.setInt(4, soLuong);
                return psInsert.executeUpdate() > 0;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    // Xóa sản phẩm khỏi giỏ hàng
    public boolean removeFromCart(int maGH, String maSP, String size) {
        return delete(maGH, maSP, size);
    }
}
