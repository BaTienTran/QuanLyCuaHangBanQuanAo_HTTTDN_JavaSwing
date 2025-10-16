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
public class NangLucDTO {
    private int mabangluong;
    private int sonangluc;
    private int muc;

    public NangLucDTO() {
    }

    public NangLucDTO(int mabangluong, int sonangluc, int muc) {
        this.mabangluong = mabangluong;
        this.sonangluc = sonangluc;
        this.muc = muc;
    }

    public int getMabangluong() {
        return mabangluong;
    }

    public void setMabangluong(int mabangluong) {
        this.mabangluong = mabangluong;
    }

    public int getSonangluc() {
        return sonangluc;
    }

    public void setSonangluc(int sonangluc) {
        this.sonangluc = sonangluc;
    }

    public int getMuc() {
        return muc;
    }

    public void setMuc(int muc) {
        this.muc = muc;
    }

    
    
}
