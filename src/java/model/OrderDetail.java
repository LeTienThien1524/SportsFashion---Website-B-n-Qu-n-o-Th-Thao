/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.math.BigDecimal;

/**
 *
 * @author Le Tien Thien
 */
public class OrderDetail {

    private String MaDH;
    private String MaSP;
    private String Size;
    private int SoLuong;
    private BigDecimal GiaBan;

    private String TenSP;
    private String HinhAnh;

    public OrderDetail() {
    }

    public OrderDetail(String MaDH, String MaSP, String Size, int SoLuong, BigDecimal GiaBan) {
        this.MaDH = MaDH;
        this.MaSP = MaSP;
        this.Size = Size;
        this.SoLuong = SoLuong;
        this.GiaBan = GiaBan;
    }

    public String getMaDH() {
        return MaDH;
    }

    public void setMaDH(String MaDH) {
        this.MaDH = MaDH;
    }

    public String getMaSP() {
        return MaSP;
    }

    public void setMaSP(String MaSP) {
        this.MaSP = MaSP;
    }

    public String getSize() {
        return Size;
    }

    public void setSize(String Size) {
        this.Size = Size;
    }

    public int getSoLuong() {
        return SoLuong;
    }

    public void setSoLuong(int SoLuong) {
        this.SoLuong = SoLuong;
    }

    public BigDecimal getGiaBan() {
        return GiaBan;
    }

    public void setGiaBan(BigDecimal GiaBan) {
        this.GiaBan = GiaBan;
    }

    public String getTenSP() {
        return TenSP;
    }

    public String getHinhAnh() {
        return HinhAnh;
    }

    public void setTenSP(String TenSP) {
        this.TenSP = TenSP;
    }

    public void setHinhAnh(String HinhAnh) {
        this.HinhAnh = HinhAnh;
    }
}
