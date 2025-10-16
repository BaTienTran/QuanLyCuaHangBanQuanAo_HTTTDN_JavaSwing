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
public class ChamCongDTO {
    private int manv;
    private LocalDateTime checkin;
    private LocalDateTime checkout;
    private int vipham;

    public ChamCongDTO() {
    }

    public ChamCongDTO(int manv, LocalDateTime checkin, LocalDateTime checkout) {
        this.manv = manv;
        this.checkin = checkin;
        this.checkout = checkout;
    }

    public ChamCongDTO(int manv, LocalDateTime checkin) {
        this.manv = manv;
        this.checkin = checkin;
    }

    public ChamCongDTO(int manv, LocalDateTime checkin, LocalDateTime checkout, int vipham) {
        this.manv = manv;
        this.checkin = checkin;
        this.checkout = checkout;
        this.vipham = vipham;
    }

    public int getVipham() {
        return vipham;
    }

    public void setVipham(int vipham) {
        this.vipham = vipham;
    }

    
    public int getManv() {
        return manv;
    }

    public void setManv(int manv) {
        this.manv = manv;
    }

    public LocalDateTime getCheckin() {
        return checkin;
    }

    public void setCheckin(LocalDateTime checkin) {
        this.checkin = checkin;
    }

    public LocalDateTime getCheckout() {
        return checkout;
    }

    public void setCheckout(LocalDateTime checkout) {
        this.checkout = checkout;
    }
    
}
