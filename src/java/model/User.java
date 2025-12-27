/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author Le Tien Thien
 */
public class User {

    private int MaND;
    private String TenND;
    private String MatKhau;
    private String Email;
    private String SoDienThoai;
    private String DiaChi;
    private String Quyen;

    public User() {
    }

    public User(int MaND, String TenND, String MatKhau, String Email, String SoDienThoai, String DiaChi, String Quyen) {
        this.MaND = MaND;
        this.TenND = TenND;
        this.MatKhau = MatKhau;
        this.Email = Email;
        this.SoDienThoai = SoDienThoai;
        this.DiaChi = DiaChi;
        this.Quyen = Quyen;
    }

    public User(String tenND, String email, String soDienThoai, String diaChi, String quyen) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    public int getMaND() {
        return MaND;
    }

    public void setMaND(int MaND) {
        this.MaND = MaND;
    }

    public String getTenND() {
        return TenND;
    }

    public void setTenND(String TenND) {
        this.TenND = TenND;
    }

    public String getMatKhau() {
        return MatKhau;
    }

    public void setMatKhau(String MatKhau) {
        this.MatKhau = MatKhau;
    }

    public String getEmail() {
        return Email;
    }

    public void setEmail(String Email) {
        this.Email = Email;
    }

    public String getSoDienThoai() {
        return SoDienThoai;
    }

    public void setSoDienThoai(String SoDienThoai) {
        this.SoDienThoai = SoDienThoai;
    }

    public String getDiaChi() {
        return DiaChi;
    }

    public void setDiaChi(String DiaChi) {
        this.DiaChi = DiaChi;
    }

    public String getQuyen() {
        return Quyen;
    }

    public void setQuyen(String Quyen) {
        this.Quyen = Quyen;
    }
}
