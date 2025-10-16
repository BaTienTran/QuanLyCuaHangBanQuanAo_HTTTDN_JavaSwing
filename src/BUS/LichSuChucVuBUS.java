/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BUS;

import DAO.LichSuChucVuDAO;
import DTO.LichSuChucVuDTO;
import java.util.ArrayList;

/**
 *
 * @author PC
 */
public class LichSuChucVuBUS {
    LichSuChucVuDAO lichSuChucVuDAO = new LichSuChucVuDAO();
    
    public ArrayList<LichSuChucVuDTO> getAllLichSuChucVuDTOs(){
        return lichSuChucVuDAO.getAllLichSuChucVuDTOs();
    }
}
