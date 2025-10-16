/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BUS;

import DAO.PhuCapDAO;
import DTO.PhuCapDTO;

/**
 *
 * @author PC
 */
public class PhuCapBUS {
    PhuCapDAO phuCapDAO = new PhuCapDAO();
    
    public boolean themPhuCap(PhuCapDTO phuCapDTO){
        return phuCapDAO.themPhuCap(phuCapDTO);
    }
    
    public PhuCapDTO getPhuCap(int mabangluong) {
        return phuCapDAO.getPhuCap(mabangluong);
    }
    
    public boolean suaPhuCap(PhuCapDTO phuCapDTO){
        return phuCapDAO.suaPhuCap(phuCapDTO);
    }
}
