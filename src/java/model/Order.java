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
public class Order {

    private String MaDH;
    private int MaND;
    private Date NgayDat;
    private String TrangThai;
    private BigDecimal TongTien;
    private String TenNguoiNhan;
    private String SoDienThoai;
    private String DiaChiGiaoHang;
    private String PhuongThucTT;

    // List chi tiết giỏ hàng kèm thông tin sản phẩm
    private List<OrderDetail> orderDetails;

    // getter và setter
    public List<OrderDetail> getOrderDetails() {
        return orderDetails;
    }

    public void setOrderDetails(List<OrderDetail> orderDetails) {
        this.orderDetails = orderDetails;
    }

    public Order() {
    }

    public Order(String MaDH, int MaND, Date NgayDat, String TrangThai, BigDecimal TongTien) {
        this.MaDH = MaDH;
        this.MaND = MaND;
        this.NgayDat = NgayDat;
        this.TrangThai = TrangThai;
        this.TongTien = TongTien;
    }

    public String getMaDH() {
        return MaDH;
    }

    public int getMaND() {
        return MaND;
    }

    public Date getNgayDat() {
        return NgayDat;
    }

    public String getTrangThai() {
        return TrangThai;
    }

    public BigDecimal getTongTien() {
        return TongTien;
    }

    public String getTenNguoiNhan() {
        return TenNguoiNhan;
    }

    public String getSoDienThoai() {
        return SoDienThoai;
    }

    public String getDiaChiGiaoHang() {
        return DiaChiGiaoHang;
    }

    public String getPhuongThucTT() {
        return PhuongThucTT;
    }

    public void setMaDH(String MaDH) {
        this.MaDH = MaDH;
    }

    public void setMaND(int MaND) {
        this.MaND = MaND;
    }

    public void setNgayDat(Date NgayDat) {
        this.NgayDat = NgayDat;
    }

    public void setTrangThai(String TrangThai) {
        this.TrangThai = TrangThai;
    }

    public void setTongTien(BigDecimal TongTien) {
        this.TongTien = TongTien;
    }

    public void setTenNguoiNhan(String TenNguoiNhan) {
        this.TenNguoiNhan = TenNguoiNhan;
    }

    public void setSoDienThoai(String SoDienThoai) {
        this.SoDienThoai = SoDienThoai;
    }

    public void setDiaChiGiaoHang(String DiaChiGiaoHang) {
        this.DiaChiGiaoHang = DiaChiGiaoHang;
    }

    public void setPhuongThucTT(String PhuongThucTT) {
        this.PhuongThucTT = PhuongThucTT;
    }
}
