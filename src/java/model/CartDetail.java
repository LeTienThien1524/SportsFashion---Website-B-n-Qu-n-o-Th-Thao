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
public class CartDetail {

    private int MaGH;
    private String MaSP;
    private String Size;
    private int SoLuong;

    private String TenSP;
    private String HinhAnh;
    private BigDecimal Gia;

    public CartDetail() {
    }

    public CartDetail(int MaGH, String MaSP, String Size, int SoLuong) {
        this.MaGH = MaGH;
        this.MaSP = MaSP;
        this.Size = Size;
        this.SoLuong = SoLuong;
    }

    public int getMaGH() {
        return MaGH;
    }

    public void setMaGH(int MaGH) {
        this.MaGH = MaGH;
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

    public String getTenSP() {
        return TenSP;
    }

    public String getHinhAnh() {
        return HinhAnh;
    }

    public BigDecimal getGia() {
        return Gia;
    }

    public void setTenSP(String TenSP) {
        this.TenSP = TenSP;
    }

    public void setHinhAnh(String HinhAnh) {
        this.HinhAnh = HinhAnh;
    }

    public void setGia(BigDecimal Gia) {
        this.Gia = Gia;
    }

    public BigDecimal getThanhTien() {
        if (Gia == null) {
            return BigDecimal.ZERO;
        }
        return Gia.multiply(new BigDecimal(SoLuong));
    }
}
