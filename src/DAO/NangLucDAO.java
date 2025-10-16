/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

import DTO.NangLucDTO;
import config.MySQLConnection;
import java.sql.*;
import java.util.ArrayList;
/**
 *
 * @author PC
 */
public class NangLucDAO {
    private Connection connection;
    private PreparedStatement pst;
    
    public ArrayList<NangLucDTO> getNangLuc(int mabangluong){
        ArrayList<NangLucDTO> list = new ArrayList<>();
        try {
            connection = MySQLConnection.getConnection();
            String sql = "select * from nangluc where mabangluong = ?";
            pst = connection.prepareStatement(sql);
            pst.setInt(1, mabangluong);
            ResultSet rs = pst.executeQuery();
            while(rs.next()){
                NangLucDTO nangLucDTO = new NangLucDTO();
                nangLucDTO.setMabangluong(rs.getInt("mabangluong"));
                nangLucDTO.setSonangluc(rs.getInt("sonangluc"));
                nangLucDTO.setMuc(rs.getInt("muc"));
                list.add(nangLucDTO);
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
        return list;
    }
    
    public boolean themNangLuc(ArrayList<NangLucDTO> nangLucDTOs){
        boolean result = true;
        try {
            connection = MySQLConnection.getConnection();
            String sql = "insert into nangluc (mabangluong, sonangluc, muc) values(?,?,?)";
            pst = connection.prepareStatement(sql);
            for(NangLucDTO nangluc : nangLucDTOs){
                pst.setInt(1, nangluc.getMabangluong());
                pst.setInt(2, nangluc.getSonangluc());
                pst.setInt(3, nangluc.getMuc());
                if(pst.executeUpdate() == 0) result = false;
            }
        } catch (Exception e) {
            System.out.println(e);
            result = false;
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
        return result;
    }
    
    public boolean suaNangLuc(ArrayList<NangLucDTO> nangLucDTOs){
        boolean result = true;
        try {
            connection = MySQLConnection.getConnection();
            String sql = "update nangluc set muc=? where mabangluong=? and sonangluc=?";
            pst = connection.prepareStatement(sql);
            for(NangLucDTO nangluc : nangLucDTOs){
                pst.setInt(1, nangluc.getMuc());
                pst.setInt(2, nangluc.getMabangluong());
                pst.setInt(3, nangluc.getSonangluc());
                if(pst.executeUpdate() == 0) result = false;
            }
        } catch (Exception e) {
            System.out.println(e);
            result = false;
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
        return result;
    }
    
    public int getDiemNangLuc(int mabangluong) {
        int diem = 0;
        try {
            connection = MySQLConnection.getConnection();
            String sql = "SELECT SUM(muc) as sumn FROM `nangluc` WHERE mabangluong = ?";
            pst = connection.prepareStatement(sql);
            pst.setInt(1, mabangluong);
            ResultSet rs = pst.executeQuery();
            if (rs.next()) {
                diem = rs.getInt("sumn");
            }
        } catch (SQLException e) {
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
        return diem*2;
    }
}
