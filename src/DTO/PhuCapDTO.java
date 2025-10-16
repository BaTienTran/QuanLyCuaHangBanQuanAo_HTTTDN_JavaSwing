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
public class PhuCapDTO {
    private int mabangluong;
    private int antrua;
    private int dilai;
    private int baohiem;
    private int connho;
    private int khac;

    public PhuCapDTO() {
    }

    public PhuCapDTO(int mabangluong, int antrua, int dilai, int baohiem, int connho, int khac) {
        this.mabangluong = mabangluong;
        this.antrua = antrua;
        this.dilai = dilai;
        this.baohiem = baohiem;
        this.connho = connho;
        this.khac = khac;
    }

    public int getMabangluong() {
        return mabangluong;
    }

    public void setMabangluong(int mabangluong) {
        this.mabangluong = mabangluong;
    }

    public int getAntrua() {
        return antrua;
    }

    public void setAntrua(int antrua) {
        this.antrua = antrua;
    }

    public int getDilai() {
        return dilai;
    }

    public void setDilai(int dilai) {
        this.dilai = dilai;
    }

    public int getBaohiem() {
        return baohiem;
    }

    public void setBaohiem(int baohiem) {
        this.baohiem = baohiem;
    }

    public int getConnho() {
        return connho;
    }

    public void setConnho(int connho) {
        this.connho = connho;
    }

    public int getKhac() {
        return khac;
    }

    public void setKhac(int khac) {
        this.khac = khac;
    }

    
    
}
