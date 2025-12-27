/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author Le Tien Thien
 */
public class Category {

    private String MaDM;
    private String TenDM;
    private String MaDMCha;

    public Category() {
    }

    public Category(String MaDM, String TenDM, String MaDMCha) {
        this.MaDM = MaDM;
        this.TenDM = TenDM;
        this.MaDMCha = MaDMCha;
    }

    public String getMaDM() {
        return MaDM;
    }

    public void setMaDM(String MaDM) {
        this.MaDM = MaDM;
    }

    public String getTenDM() {
        return TenDM;
    }

    public void setTenDM(String TenDM) {
        this.TenDM = TenDM;
    }

    public String getMaDMCha() {
        return MaDMCha;
    }

    public void setMaDMCha(String MaDMCha) {
        this.MaDMCha = MaDMCha;
    }
}
