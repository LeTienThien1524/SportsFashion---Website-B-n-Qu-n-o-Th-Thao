/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import java.util.*;
import java.sql.*;
import model.OrderDetail;

/**
 *
 * @author Le Tien Thien
 */
public class OrderDetailDAO {

    public boolean insert(OrderDetail od) {
        String sql = "INSERT INTO chitietdonhang (MaDH, MaSP, Size, SoLuong, GiaBan) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DBConnect.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, od.getMaDH());
            ps.setString(2, od.getMaSP());
            ps.setString(3, od.getSize());
            ps.setInt(4, od.getSoLuong());
            ps.setBigDecimal(5, od.getGiaBan());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public List<OrderDetail> getByOrder(String maDH) {
        List<OrderDetail> list = new ArrayList<>();
        String sql = "SELECT * FROM chitietdonhang WHERE MaDH=?";
        try (Connection conn = DBConnect.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, maDH);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new OrderDetail(
                        rs.getString("MaDH"),
                        rs.getString("MaSP"),
                        rs.getString("Size"),
                        rs.getInt("SoLuong"),
                        rs.getBigDecimal("GiaBan")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public boolean updateQuantity(String maDH, String maSP, String size, int soLuong) {
        String sql = "UPDATE chitietdonhang SET SoLuong=? WHERE MaDH=? AND MaSP=? AND Size=?";
        try (Connection conn = DBConnect.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, soLuong);
            ps.setString(2, maDH);
            ps.setString(3, maSP);
            ps.setString(4, size);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    // Lấy chi tiết đơn hàng kèm thông tin sản phẩm
    public List<OrderDetail> getByOrderWithProductInfo(String maDH) {
        List<OrderDetail> list = new ArrayList<>();
        String sql = "SELECT ctdh.MaDH, ctdh.MaSP, ctdh.Size, ctdh.SoLuong, ctdh.GiaBan, sp.TenSP, sp.HinhAnh "
                + "FROM chitietdonhang ctdh "
                + "JOIN sanpham sp ON ctdh.MaSP = sp.MaSP "
                + "WHERE ctdh.MaDH=?";
        try (Connection conn = DBConnect.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, maDH);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                OrderDetail od = new OrderDetail(
                        rs.getString("MaDH"),
                        rs.getString("MaSP"),
                        rs.getString("Size"),
                        rs.getInt("SoLuong"),
                        rs.getBigDecimal("GiaBan")
                );
                od.setTenSP(rs.getString("TenSP"));
                od.setHinhAnh(rs.getString("HinhAnh"));
                list.add(od);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
}
