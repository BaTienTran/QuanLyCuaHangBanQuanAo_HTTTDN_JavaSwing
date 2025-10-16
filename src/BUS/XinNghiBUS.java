/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BUS;

import DAO.XinNghiDAO;
import DTO.XinNghiDTO;
import java.sql.Date;
import java.util.ArrayList;

/**
 *
 * @author PC
 */
public class XinNghiBUS {
    XinNghiDAO xinNghiDAO = new XinNghiDAO();
    
    public boolean themXinNghi(XinNghiDTO xinNghiDTO){
        return xinNghiDAO.themXinNghi(xinNghiDTO);
    }
    
    public ArrayList<XinNghiDTO> getAllXinNghi(int manv) {
        return xinNghiDAO.getAllXinNghi(manv);
    }
    
    public ArrayList<XinNghiDTO> getAllXinNghiCaCongTy() {
        return xinNghiDAO.getAllXinNghiCaCongTy();
    }
    
    public boolean kiemTraDuocNghi(int manv, Date ngay) {
        return xinNghiDAO.kiemTraDuocNghi(manv, ngay);
    }
    
    public XinNghiDTO getXinNghiDTO(int maxn) {
        return xinNghiDAO.getXinNghiDTO(maxn);
    }
    
    public boolean suaXinNghi(XinNghiDTO xinNghiDTO){
        return xinNghiDAO.suaXinNghi(xinNghiDTO);
    }
}
