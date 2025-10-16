/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;
import DTO.PhuCapDTO;
import config.MySQLConnection;
import java.sql.*;
/**
 *
 * @author PC
 */
public class PhuCapDAO {
    Connection connection = MySQLConnection.getConnection();
    PreparedStatement pst;
    
    public boolean themPhuCap(PhuCapDTO phuCapDTO){
        boolean result = false;
        if(connection!=null){
            try {
                String sql = "insert into phucap (mabangluong, antrua, dilai, baohiem, connho, khac) values(?,?,?,?,?,?)";
                pst = connection.prepareStatement(sql);
                pst.setInt(1, phuCapDTO.getMabangluong());
                pst.setInt(2, phuCapDTO.getAntrua());
                pst.setInt(3, phuCapDTO.getDilai());
                pst.setInt(4, phuCapDTO.getBaohiem());
                pst.setInt(5, phuCapDTO.getConnho());
                pst.setInt(6, phuCapDTO.getKhac());
                if(pst.executeUpdate()>=1){
                    result = true;
                }
            } catch (Exception e) {
                System.out.println(e);
            } finally {
                try {
                    if (pst != null) {
                        pst.close();
                    }
                    if (connection != null) {
                        connection.close();
                    }
                } catch (SQLException ex) {
                    ex.printStackTrace(); // In ra lỗi nếu có lỗi khi đóng kết nối
                }
            }
        }
        return result;
    }
    
    public PhuCapDTO getPhuCap(int mabangluong) {
        PhuCapDTO result = null;
        try {
            connection = MySQLConnection.getConnection();
            String sql = "SELECT * FROM phucap WHERE mabangluong=?";
            pst = connection.prepareStatement(sql);
            pst.setInt(1, mabangluong);
            ResultSet rs = (ResultSet) pst.executeQuery();
            while (rs.next()) {
                int ma = rs.getInt("mabangluong");
                int antrua = rs.getInt("antrua");
                int dilai = rs.getInt("dilai");
                int baohiem = rs.getInt("baohiem");
                int connho = rs.getInt("connho");
                int khac = rs.getInt("khac");
                result = new PhuCapDTO(ma, antrua, dilai, baohiem, connho, khac);
            }
        } catch (Exception e) {
            System.out.println(e);
        }  finally {
                try {
                    if (pst != null) {
                        pst.close();
                    }
                    if (connection != null) {
                        connection.close();
                    }
                } catch (SQLException ex) {
                    ex.printStackTrace(); // In ra lỗi nếu có lỗi khi đóng kết nối
                }
            }
        return result;
    }
    
    public boolean suaPhuCap(PhuCapDTO phuCapDTO){
        boolean thanhCong = false;
        try {
            connection = MySQLConnection.getConnection();
            String query = "UPDATE phucap SET antrua=?, dilai=?, baohiem=? , connho=?, khac=? WHERE mabangluong=?";
            pst = connection.prepareStatement(query);
            pst.setInt(1, phuCapDTO.getAntrua());
            pst.setInt(2, phuCapDTO.getDilai());
            pst.setInt(3, phuCapDTO.getBaohiem());
            pst.setInt(4, phuCapDTO.getConnho());
            pst.setInt(5, phuCapDTO.getKhac());
            pst.setInt(6, phuCapDTO.getMabangluong());
            int rowAff = pst.executeUpdate();
            if (rowAff > 0) {
                thanhCong = true;
            }
        } catch (Exception e) {
            System.out.println(e);
        } finally {
                try {
                    if (pst != null) {
                        pst.close();
                    }
                    if (connection != null) {
                        connection.close();
                    }
                } catch (SQLException ex) {
                    ex.printStackTrace(); // In ra lỗi nếu có lỗi khi đóng kết nối
                }
            }
        return thanhCong;
    }
}
