/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BUS;

import DAO.NangLucDAO;
import DTO.NangLucDTO;
import java.util.ArrayList;

/**
 *
 * @author PC
 */
public class NangLucBUS {
    NangLucDAO nangLucDAO = new NangLucDAO();
    
    public ArrayList<NangLucDTO> getNangLuc(int manv){
        return nangLucDAO.getNangLuc(manv);
    }
    
    public boolean themNangLuc(ArrayList<NangLucDTO> nangLucDTOs){
        return nangLucDAO.themNangLuc(nangLucDTOs);
    }
    
    public boolean suaNangLuc(ArrayList<NangLucDTO> nangLucDTOs){
        return nangLucDAO.suaNangLuc(nangLucDTOs);
    }
    
    public int getDiemNangLuc(int mabangluong) {
        return nangLucDAO.getDiemNangLuc(mabangluong);
    }
}
