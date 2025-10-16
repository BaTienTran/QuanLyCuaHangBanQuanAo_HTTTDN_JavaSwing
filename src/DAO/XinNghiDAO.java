/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

import DTO.XinNghiDTO;
import config.MySQLConnection;
import java.sql.*;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.util.ArrayList;

/**
 *
 * @author PC
 */
public class XinNghiDAO {
    Connection connection = MySQLConnection.getConnection();
    PreparedStatement pst;
    
    public boolean themXinNghi(XinNghiDTO xinNghiDTO) {
        boolean result = false;
        if (connection != null) {
            try {
                String dateString = new SimpleDateFormat("yyyy-MM-dd").format(xinNghiDTO.getXinnghitungay());
                java.sql.Date sqlDate = java.sql.Date.valueOf(dateString);

                String sql = "insert into xinnghi (manv, xinnghitungay, xinnghidenngay, kieu, lydo) values(?,?,?,?,?)";
                pst = connection.prepareStatement(sql);
                pst.setInt(1, xinNghiDTO.getManv());
                pst.setDate(2, sqlDate);

                // Xử lý xinnghidenngay có thể null
                if (xinNghiDTO.getXinnghidenngay() != null) {
                    String dateString2 = new SimpleDateFormat("yyyy-MM-dd").format(xinNghiDTO.getXinnghidenngay());
                    java.sql.Date sqlDate2 = java.sql.Date.valueOf(dateString2);
                    pst.setDate(3, sqlDate2);
                } else {
                    pst.setNull(3, java.sql.Types.DATE);
                }

                pst.setInt(4, xinNghiDTO.getKieu());
                pst.setString(5, xinNghiDTO.getLydo());

                if (pst.executeUpdate() >= 1) {
                    result = true;
                }
            } catch (Exception e) {
                System.out.println("Lỗi khi thêm xin nghỉ: " + e.getMessage());
            } finally {
                try {
                    if (pst != null) {
                        pst.close();
                    }
                    if (connection != null) {
                        connection.close();
                    }
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
            }
        }
        return result;
    }

    
    public ArrayList<XinNghiDTO> getAllXinNghi(int manv) {
        ArrayList<XinNghiDTO> listXinNghi = new ArrayList<>();
        connection = MySQLConnection.getConnection();
        String query = "SELECT * FROM xinnghi WHERE manv = ? order by ngaynopdon desc";
        try {
            pst = connection.prepareStatement(query);
            pst.setInt(1, manv);
            ResultSet rs = pst.executeQuery();
            while (rs.next()) {
                XinNghiDTO xinNghiDTO = new XinNghiDTO();
                xinNghiDTO.setManv(rs.getInt("manv"));
                xinNghiDTO.setNgaynopdon(rs.getTimestamp("ngaynopdon").toLocalDateTime());
                xinNghiDTO.setXinnghitungay(rs.getDate("xinnghitungay"));
                xinNghiDTO.setXinnghidenngay(rs.getDate("xinnghidenngay"));
                xinNghiDTO.setKieu(rs.getInt("kieu"));
                xinNghiDTO.setLydo(rs.getString("lydo"));
                xinNghiDTO.setTrangthai(rs.getInt("trangthai"));
                listXinNghi.add(xinNghiDTO);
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
        return listXinNghi;
    }
    
    public ArrayList<XinNghiDTO> getAllXinNghiCaCongTy() {
        ArrayList<XinNghiDTO> listXinNghi = new ArrayList<>();
        connection = MySQLConnection.getConnection();
        String query = "SELECT * FROM xinnghi order by ngaynopdon desc";
        try {
            pst = connection.prepareStatement(query);
            ResultSet rs = pst.executeQuery();
            while (rs.next()) {
                XinNghiDTO xinNghiDTO = new XinNghiDTO();
                xinNghiDTO.setMaxinnghi(rs.getInt("maxinnghi"));
                xinNghiDTO.setManv(rs.getInt("manv"));
                xinNghiDTO.setNgaynopdon(rs.getTimestamp("ngaynopdon").toLocalDateTime());
                xinNghiDTO.setXinnghitungay(rs.getDate("xinnghitungay"));
                xinNghiDTO.setXinnghidenngay(rs.getDate("xinnghidenngay"));
                xinNghiDTO.setKieu(rs.getInt("kieu"));
                xinNghiDTO.setLydo(rs.getString("lydo"));
                xinNghiDTO.setTrangthai(rs.getInt("trangthai"));
                listXinNghi.add(xinNghiDTO);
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
        return listXinNghi;
    }
    
    public boolean kiemTraDuocNghi(int manv, Date ngay) {
        connection = MySQLConnection.getConnection();
        String query = "SELECT * FROM xinnghi WHERE ? BETWEEN xinnghitungay AND xinnghidenngay AND manv = ?";

        try {
            PreparedStatement ps = connection.prepareStatement(query);
            ps.setDate(1, new java.sql.Date(ngay.getTime()));  // ngày truyền vào
            ps.setInt(2, manv);                                // mã nhân viên
            ResultSet rs = ps.executeQuery();
            return rs.next(); // có kết quả tức là đang trong khoảng nghỉ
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
                    ex.printStackTrace();
                }
            }
        return false;
    }
    
    public XinNghiDTO getXinNghiDTO(int maxn) {
        XinNghiDTO result = null;
        try {
            connection = MySQLConnection.getConnection();
            String sql = "SELECT * FROM xinnghi WHERE maxinnghi=?";
            pst = connection.prepareStatement(sql);
            pst.setInt(1, maxn);
            ResultSet rs = (ResultSet) pst.executeQuery();
            while (rs.next()) {
                int ma = rs.getInt("maxinnghi");
                int manv = rs.getInt("manv");
                LocalDateTime ngaynopdon = rs.getTimestamp("ngaynopdon").toLocalDateTime();
                Date xinnghitungay = rs.getDate("xinnghitungay");
                Date xinnghidenngay = rs.getDate("xinnghidenngay");
                int kieu = rs.getInt("kieu");
                String lydo = rs.getString("lydo");
                int trangthai = rs.getInt("trangthai");
                result = new XinNghiDTO(ma, manv,ngaynopdon, xinnghitungay, xinnghidenngay, kieu, lydo, trangthai);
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
    
    public boolean suaXinNghi(XinNghiDTO xinNghiDTO){
        boolean thanhCong = false;
        try {
            connection = MySQLConnection.getConnection();
            String query = "UPDATE xinnghi SET trangthai=? WHERE maxinnghi=?";
            pst = connection.prepareStatement(query);            
            pst.setInt(1, xinNghiDTO.getTrangthai());
            pst.setInt(2, xinNghiDTO.getMaxinnghi());
            int rowAff = pst.executeUpdate();
            MySQLConnection.closeConnection(connection);
            if (rowAff > 0) {
                thanhCong = true;
            }          
            if(xinNghiDTO.getKieu() == 3){
                String querynv = "update taikhoan set trangthai=0 where manv=?";
                connection = MySQLConnection.getConnection();
                pst = connection.prepareStatement(querynv);            
                pst.setInt(1, xinNghiDTO.getManv());
                if(pst.executeUpdate() > 0){
                    thanhCong = true;
                }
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
}
