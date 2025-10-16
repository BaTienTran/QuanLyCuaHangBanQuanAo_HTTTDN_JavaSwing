/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

import DTO.LichSuChucVuDTO;
import config.MySQLConnection;
import java.sql.*;
import java.util.ArrayList;


/**
 *
 * @author PC
 */
public class LichSuChucVuDAO {
    private Connection connection;
    private PreparedStatement pst;
    
    public ArrayList<LichSuChucVuDTO> getAllLichSuChucVuDTOs(){
        ArrayList<LichSuChucVuDTO> list = new ArrayList<>();
        connection = MySQLConnection.getConnection();
        String query = "SELECT * FROM lichsuchucvu";
        try {
            pst = connection.prepareStatement(query);
            ResultSet rs = pst.executeQuery();
            while (rs.next()) {
                LichSuChucVuDTO lichSuChucVuDTO = new LichSuChucVuDTO();
                lichSuChucVuDTO.setMals(rs.getInt("mals"));
                lichSuChucVuDTO.setManv(rs.getInt("manv"));
                lichSuChucVuDTO.setManhomquyen(rs.getInt("manhomquyen"));
                lichSuChucVuDTO.setThoigianbatdau(rs.getTimestamp("thoigianbatdau").toLocalDateTime());
                lichSuChucVuDTO.setThoigianketthuc(rs.getTimestamp("thoigianketthuc").toLocalDateTime());
                list.add(lichSuChucVuDTO);
            }
        } catch (SQLException e) {
            System.out.println(e);
        }
        return list;
    }
}
