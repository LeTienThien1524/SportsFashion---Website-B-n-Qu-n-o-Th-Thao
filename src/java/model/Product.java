/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 *
 * @author Le Tien Thien
 */
public class Product {

    private String MaSP;
    private String TenSP;
    private String MaDM;
    private BigDecimal Gia;
    private String MoTa;
    private String HinhAnh;

    private List<ProductDetail> details;

    private int tongSL;

    public Product() {
        this.tongSL = 0;
    }

    public Product(String MaSP, String TenSP, String MaDM, BigDecimal Gia, String MoTa, String HinhAnh) {
        this.MaSP = MaSP;
        this.TenSP = TenSP;
        this.MaDM = MaDM;
        this.Gia = Gia;
        this.MoTa = MoTa;
        this.HinhAnh = HinhAnh;
        this.tongSL = 0;
    }

    public List<ProductDetail> getDetails() {
        return details;
    }

    public void setDetails(List<ProductDetail> details) {
        this.details = details;
    }

    public int getTongSL() {
        return tongSL;
    }

    public void setTongSL(int tongSL) {
        this.tongSL = tongSL;
    }

    public String getMaSP() {
        return MaSP;
    }

    public void setMaSP(String MaSP) {
        this.MaSP = MaSP;
    }

    public String getTenSP() {
        return TenSP;
    }

    public void setTenSP(String TenSP) {
        this.TenSP = TenSP;
    }

    public String getMaDM() {
        return MaDM;
    }

    public void setMaDM(String MaDM) {
        this.MaDM = MaDM;
    }

    public BigDecimal getGia() {
        return Gia;
    }

    public void setGia(BigDecimal Gia) {
        this.Gia = Gia;
    }

    public String getMoTa() {
        return MoTa;
    }

    public void setMoTa(String MoTa) {
        this.MoTa = MoTa;
    }

    public String getHinhAnh() {
        return HinhAnh;
    }

    public void setHinhAnh(String HinhAnh) {
        this.HinhAnh = HinhAnh;
    }

    public int getStockForSize(String size) {
        if (details == null || size == null) {
            return 0; // Không có chi tiết hoặc không có size
        }

        for (ProductDetail detail : details) {
            // (Chúng ta cần so sánh 'size' một cách an toàn)
            if (size.equalsIgnoreCase(detail.getSize())) {
                return detail.getSoLuong();
            }
        }

        return 0; // Không tìm thấy size này
    }
}
