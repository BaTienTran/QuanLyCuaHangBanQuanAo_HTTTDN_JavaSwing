/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DTO;

/**
 *
 * @author PC
 */
public class BangLuongDTO {
    private int mabangluong;
    private int manv;
    private int luongchucvu;
    private int songaydilam;
    private int songaynghiphep;
    private int nghikhongphep;
    private int ditrevesom;
    private String ngay;

    public BangLuongDTO() {
    }

    public BangLuongDTO(int manv, int luongchucvu, int songaydilam, int songaynghiphep, int nghikhongphep, int ditrevesom, String ngay) {
        this.manv = manv;
        this.luongchucvu = luongchucvu;
        this.songaydilam = songaydilam;
        this.songaynghiphep = songaynghiphep;
        this.nghikhongphep = nghikhongphep;
        this.ditrevesom = ditrevesom;
        this.ngay = ngay;
    }

    public BangLuongDTO(int mabangluong, int manv, int luongchucvu, int songaydilam, int songaynghiphep, int nghikhongphep, int ditrevesom, String ngay) {
        this.mabangluong = mabangluong;
        this.manv = manv;
        this.luongchucvu = luongchucvu;
        this.songaydilam = songaydilam;
        this.songaynghiphep = songaynghiphep;
        this.nghikhongphep = nghikhongphep;
        this.ditrevesom = ditrevesom;
        this.ngay = ngay;
    }

    public int getMabangluong() {
        return mabangluong;
    }

    public void setMabangluong(int mabangluong) {
        this.mabangluong = mabangluong;
    }

    
    
    public int getSongaydilam() {
        return songaydilam;
    }

    public void setSongaydilam(int songaydilam) {
        this.songaydilam = songaydilam;
    }

    public int getSongaynghiphep() {
        return songaynghiphep;
    }

    public void setSongaynghiphep(int songaynghiphep) {
        this.songaynghiphep = songaynghiphep;
    }



    public int getManv() {
        return manv;
    }

    public void setManv(int manv) {
        this.manv = manv;
    }

    public int getLuongchucvu() {
        return luongchucvu;
    }

    public void setLuongchucvu(int luongchucvu) {
        this.luongchucvu = luongchucvu;
    }

    public int getNghikhongphep() {
        return nghikhongphep;
    }

    public void setNghikhongphep(int nghikhongphep) {
        this.nghikhongphep = nghikhongphep;
    }

    public int getDitrevesom() {
        return ditrevesom;
    }

    public void setDitrevesom(int ditrevesom) {
        this.ditrevesom = ditrevesom;
    }

    public String getNgay() {
        return ngay;
    }

    public void setNgay(String ngay) {
        this.ngay = ngay;
    }
    
}
