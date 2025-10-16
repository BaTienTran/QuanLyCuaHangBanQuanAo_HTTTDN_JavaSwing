/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DTO;

import java.time.LocalDateTime;

/**
 *
 * @author PC
 */
public class LichSuChucVuDTO {
    private int mals;
    private int manv;
    private int manhomquyen;
    private LocalDateTime thoigianbatdau;
    private LocalDateTime thoigianketthuc;

    public LichSuChucVuDTO() {
    }

    public LichSuChucVuDTO(int mals, int manv, int manhomquyen, LocalDateTime thoigianbatdau, LocalDateTime thoigianketthuc) {
        this.mals = mals;
        this.manv = manv;
        this.manhomquyen = manhomquyen;
        this.thoigianbatdau = thoigianbatdau;
        this.thoigianketthuc = thoigianketthuc;
    }

    public int getMals() {
        return mals;
    }

    public void setMals(int mals) {
        this.mals = mals;
    }

    public int getManv() {
        return manv;
    }

    public void setManv(int manv) {
        this.manv = manv;
    }

    public int getManhomquyen() {
        return manhomquyen;
    }

    public void setManhomquyen(int manhomquyen) {
        this.manhomquyen = manhomquyen;
    }

    public LocalDateTime getThoigianbatdau() {
        return thoigianbatdau;
    }

    public void setThoigianbatdau(LocalDateTime thoigianbatdau) {
        this.thoigianbatdau = thoigianbatdau;
    }

    public LocalDateTime getThoigianketthuc() {
        return thoigianketthuc;
    }

    public void setThoigianketthuc(LocalDateTime thoigianketthuc) {
        this.thoigianketthuc = thoigianketthuc;
    }
    
}
