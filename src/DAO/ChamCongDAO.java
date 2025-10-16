/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

import DTO.ChamCongDTO;
import config.MySQLConnection;
import java.sql.*;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;

/**
 *
 * @author PC
 */
public class ChamCongDAO {
    Connection connection = MySQLConnection.getConnection();
    PreparedStatement pst;
    
    public ArrayList<ChamCongDTO> getAllChamCong(int manv){
        ArrayList<ChamCongDTO> arr = new ArrayList<ChamCongDTO>();
        if(connection!=null){
            try {
                String sql = "select * from chamcong where manv = ? order by tgcheckin desc";
                pst = connection.prepareStatement(sql);
                pst.setInt(1, manv);
                ResultSet rs = pst.executeQuery();
                while(rs.next()){
                    ChamCongDTO chamCongDTO = new ChamCongDTO();
                    chamCongDTO.setManv(rs.getInt("manv"));
                    chamCongDTO.setCheckin(rs.getTimestamp("tgcheckin").toLocalDateTime());
                    //chamCongDTO.setCheckout(rs.getTimestamp("tgcheckout").toLocalDateTime());
                    Timestamp checkoutTs = rs.getTimestamp("tgcheckout");
                    if (checkoutTs != null) {
                        chamCongDTO.setCheckout(checkoutTs.toLocalDateTime());
                    } else {
                        chamCongDTO.setCheckout(null); // Hoặc bạn có thể bỏ dòng này nếu DTO mặc định là null
                    }
                    arr.add(chamCongDTO);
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
        return arr;
    }
    
    public ArrayList<ChamCongDTO> getAllChamCong(){
        ArrayList<ChamCongDTO> arr = new ArrayList<ChamCongDTO>();
        if(connection!=null){
            try {
                String sql = "select * from chamcong order by tgcheckin desc";
                pst = connection.prepareStatement(sql);
                ResultSet rs = pst.executeQuery();
                while(rs.next()){
                    ChamCongDTO chamCongDTO = new ChamCongDTO();
                    chamCongDTO.setManv(rs.getInt("manv"));
                    chamCongDTO.setCheckin(rs.getTimestamp("tgcheckin").toLocalDateTime());
                    //chamCongDTO.setCheckout(rs.getTimestamp("tgcheckout").toLocalDateTime());
                    Timestamp checkoutTs = rs.getTimestamp("tgcheckout");
                    if (checkoutTs != null) {
                        chamCongDTO.setCheckout(checkoutTs.toLocalDateTime());
                    } else {
                        chamCongDTO.setCheckout(null); // Hoặc bạn có thể bỏ dòng này nếu DTO mặc định là null
                    }
                    chamCongDTO.setVipham(rs.getInt("vipham"));
                    arr.add(chamCongDTO);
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
        return arr;
    }
    
    public boolean checkin(int manv){
        boolean result = false;
        connection = MySQLConnection.getConnection();
        if(connection!=null){
            try {
                String sql = "insert into chamcong (manv, tgcheckin, vipham) values(?,?,?)";
                pst = connection.prepareStatement(sql);
                pst.setInt(1, manv);
                pst.setTimestamp(2, Timestamp.valueOf(LocalDateTime.now()));
                int vipham = 0;
                if(!isBefore8AM(LocalDateTime.now())){
                    vipham = 1;
                }
                pst.setInt(3, vipham);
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
    
    public boolean isBefore8AM(LocalDateTime dateTime) {
        LocalTime eightAM = LocalTime.of(8, 0);
        return dateTime.toLocalTime().isBefore(eightAM);
    }
    
    public boolean isAfter5PM(LocalDateTime dateTime) {
        LocalTime fivePM = LocalTime.of(17, 0);
        return dateTime.toLocalTime().isAfter(fivePM);
    }

    public boolean checkout(int manv){
        boolean thanhCong = false;
        try {
            ChamCongDTO chamCongDTO = getChamCong(manv);
            int vipham = chamCongDTO.getVipham();
                if(!isAfter5PM(LocalDateTime.now())){
                    vipham +=1;
                }
            connection = MySQLConnection.getConnection();
            String query = "UPDATE chamcong SET tgcheckout=?, vipham=? WHERE manv=? and date(tgcheckin) = curdate()";
            pst = connection.prepareStatement(query);            
            pst.setTimestamp(1, Timestamp.valueOf(LocalDateTime.now()));
            pst.setInt(2, vipham);
            pst.setInt(3, manv);
            int rowAff = pst.executeUpdate();
            if (rowAff > 0) {
                thanhCong = true;
            }
        } catch (Exception e) {
            e.printStackTrace();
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
    
    public ChamCongDTO getChamCong(int manv) {
        ChamCongDTO result = null;
        try {
            connection = MySQLConnection.getConnection();
            String sql = "SELECT * FROM chamcong WHERE manv=? order by tgcheckin desc limit 1";
            pst = connection.prepareStatement(sql);
            pst.setInt(1, manv);
            ResultSet rs = (ResultSet) pst.executeQuery();
            while (rs.next()) {
                ChamCongDTO chamCongDTO = new ChamCongDTO();
                chamCongDTO.setManv(rs.getInt("manv"));
                chamCongDTO.setCheckin(rs.getTimestamp("tgcheckin").toLocalDateTime());
                Timestamp checkoutTs = rs.getTimestamp("tgcheckout");
                if (checkoutTs != null) {
                    chamCongDTO.setCheckout(checkoutTs.toLocalDateTime());
                } else {
                    chamCongDTO.setCheckout(null); // Hoặc bạn có thể bỏ dòng này nếu DTO mặc định là null
                }
                chamCongDTO.setVipham(rs.getInt("vipham"));
                result = chamCongDTO;
            }
        } catch (Exception e) {
            e.printStackTrace();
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
    
    public ChamCongDTO getNVChamCongHomNay(int manv, Date ngay) {
        ChamCongDTO result = null;
        try {
            connection = MySQLConnection.getConnection();
            String sql = "SELECT * FROM chamcong WHERE DATE(tgcheckin) = ? and manv = ?";
            pst = connection.prepareStatement(sql);
            pst.setDate(1, new java.sql.Date(ngay.getTime())); 
            pst.setInt(2, manv);
            ResultSet rs = (ResultSet) pst.executeQuery();
            while (rs.next()) {
                ChamCongDTO chamCongDTO = new ChamCongDTO();
                chamCongDTO.setManv(rs.getInt("manv"));
                chamCongDTO.setCheckin(rs.getTimestamp("tgcheckin").toLocalDateTime());
                Timestamp checkoutTs = rs.getTimestamp("tgcheckout");
                if (checkoutTs != null) {
                    chamCongDTO.setCheckout(checkoutTs.toLocalDateTime());
                } else {
                    chamCongDTO.setCheckout(null); // Hoặc bạn có thể bỏ dòng này nếu DTO mặc định là null
                }
                chamCongDTO.setVipham(rs.getInt("vipham"));
                result = chamCongDTO;
            }
        } catch (Exception e) {
            e.printStackTrace();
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
    
    //SELECT COUNT(*) FROM `chamcong` WHERE manv = 1 and month(tgcheckin) = 4
}
