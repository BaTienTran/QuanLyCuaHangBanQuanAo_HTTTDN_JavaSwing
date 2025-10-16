/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BUS;

import DAO.ChamCongDAO;
import DTO.ChamCongDTO;
import java.sql.Date;
import java.util.ArrayList;

/**
 *
 * @author PC
 */
public class ChamCongBUS {
    ChamCongDAO chamCongDAO = new ChamCongDAO();
    
    public ArrayList<ChamCongDTO> getAllChamCong(int manv){
        return chamCongDAO.getAllChamCong(manv);
    }
    
    public ArrayList<ChamCongDTO> getAllChamCong(){
        return chamCongDAO.getAllChamCong();
    }
    
    public boolean checkin(int manv){
        return chamCongDAO.checkin(manv);
    }
    
    public boolean checkout(int manv){
        return chamCongDAO.checkout(manv);
    }
    
    public ChamCongDTO getChamCong(int manv) {
        return chamCongDAO.getChamCong(manv);
    }
    
    public ChamCongDTO getNVChamCongHomNay(int manv, Date ngay) {
        return chamCongDAO.getNVChamCongHomNay(manv, ngay);
    }
}
