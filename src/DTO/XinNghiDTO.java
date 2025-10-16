/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DTO;

import java.time.LocalDateTime;
import java.util.Date;

/**
 *
 * @author PC
 */
public class XinNghiDTO {
    private int maxinnghi;
    private int manv;
    private LocalDateTime ngaynopdon;
    private Date xinnghitungay;
    private Date xinnghidenngay;
    private int kieu;
    private String lydo;
    private int trangthai;

    public XinNghiDTO() {
    }

    public XinNghiDTO(int maxinnghi, int manv, LocalDateTime ngaynopdon, Date xinnghitungay, Date xinnghidenngay, int kieu, String lydo, int trangthai) {
        this.maxinnghi = maxinnghi;
        this.manv = manv;
        this.ngaynopdon = ngaynopdon;
        this.xinnghitungay = xinnghitungay;
        this.xinnghidenngay = xinnghidenngay;
        this.kieu = kieu;
        this.lydo = lydo;
        this.trangthai = trangthai;
    }

    
    
    public XinNghiDTO(int manv, Date xinnghitungay, Date xinnghidenngay, int kieu, String lydo, int trangthai) {
        this.manv = manv;
        this.xinnghitungay = xinnghitungay;
        this.xinnghidenngay = xinnghidenngay;
        this.kieu = kieu;
        this.lydo = lydo;
        this.trangthai = trangthai;
    }

    public XinNghiDTO(int maxinnghi, int manv, int kieu, int trangthai) {
        this.maxinnghi = maxinnghi;
        this.manv = manv;
        this.kieu = kieu;
        this.trangthai = trangthai;
    }

     
    public int getMaxinnghi() {
        return maxinnghi;
    }

    public void setMaxinnghi(int maxinnghi) {
        this.maxinnghi = maxinnghi;
    }

    public int getManv() {
        return manv;
    }

    public void setManv(int manv) {
        this.manv = manv;
    }

    public LocalDateTime getNgaynopdon() {
        return ngaynopdon;
    }

    public void setNgaynopdon(LocalDateTime ngaynopdon) {
        this.ngaynopdon = ngaynopdon;
    }

    public Date getXinnghitungay() {
        return xinnghitungay;
    }

    public void setXinnghitungay(Date xinnghitungay) {
        this.xinnghitungay = xinnghitungay;
    }

    public Date getXinnghidenngay() {
        return xinnghidenngay;
    }

    public void setXinnghidenngay(Date xinnghidenngay) {
        this.xinnghidenngay = xinnghidenngay;
    }

    public int getKieu() {
        return kieu;
    }

    public void setKieu(int kieu) {
        this.kieu = kieu;
    }

    public String getLydo() {
        return lydo;
    }

    public void setLydo(String lydo) {
        this.lydo = lydo;
    }

    public int getTrangthai() {
        return trangthai;
    }

    public void setTrangthai(int trangthai) {
        this.trangthai = trangthai;
    }

    
    
    
}
