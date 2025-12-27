/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

/**
 *
 * @author Le Tien Thien
 */
public class Cart {

    private int MaGH;
    private int MaND;
    private Date NgayTao;
    private String TrangThai;

    // List chi tiết giỏ hàng kèm thông tin sản phẩm
    private List<CartDetail> cartDetails;

    // getter và setter
    public List<CartDetail> getCartDetails() {
        return cartDetails;
    }

    public void setCartDetails(List<CartDetail> cartDetails) {
        this.cartDetails = cartDetails;
    }

    public Cart() {
    }

    public Cart(int MaGH, int MaND, Date NgayTao, String TrangThai) {
        this.MaGH = MaGH;
        this.MaND = MaND;
        this.NgayTao = NgayTao;
        this.TrangThai = TrangThai;
    }

    public int getMaGH() {
        return MaGH;
    }

    public void setMaGH(int MaGH) {
        this.MaGH = MaGH;
    }

    public int getMaND() {
        return MaND;
    }

    public void setMaND(int MaND) {
        this.MaND = MaND;
    }

    public Date getNgayTao() {
        return NgayTao;
    }

    public void setNgayTao(Date NgayTao) {
        this.NgayTao = NgayTao;
    }

    public String getTrangThai() {
        return TrangThai;
    }

    public void setTrangThai(String TrangThai) {
        this.TrangThai = TrangThai;
    }

    public int getTotalQuantity() {
        if (cartDetails == null) {
            return 0;
        }
        int total = 0;
        for (CartDetail item : cartDetails) {
            total += item.getSoLuong();
        }
        return total;
    }

    public BigDecimal getTotalPrice() {
        if (cartDetails == null) {
            return BigDecimal.ZERO;
        }
        BigDecimal total = BigDecimal.ZERO;
        for (CartDetail item : cartDetails) {
            // Cần hàm getThanhTien() trong CartDetail
            total = total.add(item.getThanhTien());
        }
        return total;
    }
}
