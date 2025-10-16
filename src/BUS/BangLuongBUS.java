/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BUS;

import DAO.BangLuongDAO;
import DTO.BangLuongDTO;
import java.sql.Date;
import java.time.LocalDateTime;

/**
 *
 * @author PC
 */
public class BangLuongBUS {
    BangLuongDAO bangLuongDAO = new BangLuongDAO();
    
    public int getSoLanCheckIn(LocalDateTime ngay, int manv) {
        return bangLuongDAO.getSoLanCheckIn(ngay, manv);
    }
    
    public int getSoLanXinNghi(LocalDateTime ngay, int manv) {
        return bangLuongDAO.getSoLanXinNghi(ngay, manv);
    }
    
    public int getSoLanViPham(LocalDateTime ngay, int manv) {
        return bangLuongDAO.getSoLanViPham(ngay, manv);
    }
    
    public boolean themBangLuong(BangLuongDTO bangLuongDTO){
        return bangLuongDAO.themBangLuong(bangLuongDTO);
    }
    
    public BangLuongDTO getBangLuongThang(String thangNam, int manv) {
        return bangLuongDAO.getBangLuongThang(thangNam, manv);
    }
    
    public BangLuongDTO getBangLuongThang(int mabangluong) {
        return bangLuongDAO.getBangLuongThang(mabangluong);
    }
    
    public int getMaxMaBangLuong() {
        return bangLuongDAO.getMaxMaBangLuong();
    }
    
    public String getMaxBangLuong(int manv) {
        return bangLuongDAO.getMaxBangLuong(manv);
    }
}
