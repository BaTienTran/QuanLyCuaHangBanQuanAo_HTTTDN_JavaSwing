/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

import DTO.BangLuongDTO;
import config.MySQLConnection;
import java.sql.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;

/**
 *
 * @author PC
 */
public class BangLuongDAO {
    Connection connection;
    PreparedStatement pst;
    
    public int getSoLanCheckIn(LocalDateTime ngay, int manv) {
        int result = 0;
        Connection connection = null;
        PreparedStatement pst = null;
        ResultSet rs = null;

        // Lưu ý: getMonth() trả về 0-11 và getYear() trả về số năm trừ 1900
        int thang = ngay.getMonthValue()-1;
        int nam = ngay.getYear();
        if(thang == 0){
            thang = 12;
            nam = ngay.getYear() - 1;
        }
        

        try {
            connection = MySQLConnection.getConnection();
            String sql = "SELECT COUNT(*) FROM chamcong WHERE manv = ? AND MONTH(tgcheckin) = ? AND YEAR(tgcheckin) = ?";
            pst = connection.prepareStatement(sql);
            pst.setInt(1, manv);
            pst.setInt(2, thang);
            pst.setInt(3, nam);

            rs = pst.executeQuery();
            if (rs.next()) {
                result = rs.getInt(1); // lấy COUNT(*) từ cột đầu tiên
            }
        } catch (Exception e) {
            System.out.println("Lỗi: " + e);
        } finally {
            try {
                if (rs != null) rs.close();
                if (pst != null) pst.close();
                if (connection != null) connection.close();
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
        }

        return result;
    }

    public int getSoLanXinNghi(LocalDateTime ngay, int manv) {
        int result = 0;
        Connection connection = null;
        PreparedStatement pst = null;
        ResultSet rs = null;

        try {
            connection = MySQLConnection.getConnection();

            // Tính ngày đầu và cuối tháng
            LocalDate firstDay = ngay.toLocalDate().withDayOfMonth(1);
            LocalDate lastDay = firstDay.withDayOfMonth(firstDay.lengthOfMonth());

            String sql = "SELECT SUM( " +
                         "    CASE " +
                         "        WHEN LEAST(xinnghidenngay, ?) >= GREATEST(xinnghitungay, ?) " +
                         "        THEN DATEDIFF(LEAST(xinnghidenngay, ?), GREATEST(xinnghitungay, ?)) + 1 " +
                         "        ELSE 0 " +
                         "    END " +
                         ") AS songaydanghi " +
                         "FROM xinnghi " +
                         "WHERE xinnghidenngay >= ? AND xinnghitungay <= ? AND manv = ?";

            pst = connection.prepareStatement(sql);
            // Đặt tham số theo thứ tự xuất hiện trong SQL
            pst.setDate(1, java.sql.Date.valueOf(lastDay));   // LEAST(..., lastDay)
            pst.setDate(2, java.sql.Date.valueOf(firstDay));  // GREATEST(..., firstDay)
            pst.setDate(3, java.sql.Date.valueOf(lastDay));   // lại LEAST
            pst.setDate(4, java.sql.Date.valueOf(firstDay));  // lại GREATEST
            pst.setDate(5, java.sql.Date.valueOf(firstDay));  // WHERE xinnghidenngay >= ?
            pst.setDate(6, java.sql.Date.valueOf(lastDay));   // WHERE xinnghitungay <= ?
            pst.setInt(7, manv);                              // manv

            rs = pst.executeQuery();
            if (rs.next()) {
                result = rs.getInt(1); // lấy giá trị SUM(...)
            }

        } catch (Exception e) {
            System.out.println("Lỗi: " + e);
        } finally {
            try {
                if (rs != null) rs.close();
                if (pst != null) pst.close();
                if (connection != null) connection.close();
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
        }

        return result;
    }

    public int getSoLanViPham(LocalDateTime ngay, int manv) {
        int result = 0;
        Connection connection = null;
        PreparedStatement pst = null;
        ResultSet rs = null;

        // Lưu ý: getMonth() trả về 0-11 và getYear() trả về số năm trừ 1900
        int thang = ngay.getMonthValue()-1;
        int nam = ngay.getYear();
        if(thang == 0){
            thang = 12;
            nam = ngay.getYear() - 1;
        }
        

        try {
            connection = MySQLConnection.getConnection();
            //String sql = "SELECT COUNT(*) FROM chamcong WHERE manv = ? AND MONTH(tgcheckin) = ? AND YEAR(tgcheckin) = ?";
            String sql = "SELECT sum(vipham) FROM `chamcong` WHERE manv = ? and month(tgcheckin) = ? and year(tgcheckin) = ?";
            pst = connection.prepareStatement(sql);
            pst.setInt(1, manv);
            pst.setInt(2, thang);
            pst.setInt(3, nam);

            rs = pst.executeQuery();
            if (rs.next()) {
                result = rs.getInt(1); // lấy COUNT(*) từ cột đầu tiên
            }
        } catch (Exception e) {
            System.out.println("Lỗi: " + e);
        } finally {
            try {
                if (rs != null) rs.close();
                if (pst != null) pst.close();
                if (connection != null) connection.close();
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
        }

        return result;
    }
    
    public boolean themBangLuong(BangLuongDTO bangLuongDTO){
        boolean result = false;
        connection = MySQLConnection.getConnection();
        if(connection!=null){
            try {
                String sql = "insert into bangluong (manv, luongchucvu, songaydilam, songaynghiphep, nghikhongphep, ditrevesom, ngay) values(?,?,?,?,?,?,?)";
                pst = connection.prepareStatement(sql);
                pst.setInt(1, bangLuongDTO.getManv());
                pst.setInt(2, bangLuongDTO.getLuongchucvu());
                pst.setInt(3, bangLuongDTO.getSongaydilam());
                pst.setInt(4, bangLuongDTO.getSongaynghiphep());
                pst.setInt(5, bangLuongDTO.getNghikhongphep());
                pst.setInt(6, bangLuongDTO.getDitrevesom());
                pst.setString(7, bangLuongDTO.getNgay());
                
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
    
//    public ArrayList<BangLuongDTO> getAllBangLuongNam(LocalDateTime nam){
//        ArrayList<BangLuongDTO> arr = new ArrayList<BangLuongDTO>();
//        connection = MySQLConnection.getConnection();
//        if(connection!=null){
//            try {
//                String sql = "select * from bangluong order by tgcheckin desc";
//                pst = connection.prepareStatement(sql);
//                ResultSet rs = pst.executeQuery();
//                while(rs.next()){
//                    ChamCongDTO chamCongDTO = new ChamCongDTO();
//                    chamCongDTO.setManv(rs.getInt("manv"));
//                    chamCongDTO.setCheckin(rs.getTimestamp("tgcheckin").toLocalDateTime());
//                    //chamCongDTO.setCheckout(rs.getTimestamp("tgcheckout").toLocalDateTime());
//                    Timestamp checkoutTs = rs.getTimestamp("tgcheckout");
//                    if (checkoutTs != null) {
//                        chamCongDTO.setCheckout(checkoutTs.toLocalDateTime());
//                    } else {
//                        chamCongDTO.setCheckout(null); // Hoặc bạn có thể bỏ dòng này nếu DTO mặc định là null
//                    }
//                    chamCongDTO.setVipham(rs.getInt("vipham"));
//                    arr.add(chamCongDTO);
//                }
//            } catch (Exception e) {
//                System.out.println(e);
//            } finally {
//                try {
//                    if (pst != null) {
//                        pst.close();
//                    }
//                    if (connection != null) {
//                        connection.close();
//                    }
//                } catch (SQLException ex) {
//                    ex.printStackTrace(); // In ra lỗi nếu có lỗi khi đóng kết nối
//                }
//            }
//           }
//        return arr;
//    }
    
    public BangLuongDTO getBangLuongThang(String thangNam, int manv) {
        BangLuongDTO result = null;
        try {
            connection = MySQLConnection.getConnection();
            String sql = "SELECT * FROM bangluong WHERE manv=? and ngay=?";
            pst = connection.prepareStatement(sql);
            pst.setInt(1, manv);
            pst.setString(2, thangNam);
            ResultSet rs = (ResultSet) pst.executeQuery();
            while (rs.next()) {
                BangLuongDTO bangLuongDTO = new BangLuongDTO();
                bangLuongDTO.setMabangluong(rs.getInt("mabangluong"));
                bangLuongDTO.setManv(rs.getInt("manv"));
                bangLuongDTO.setLuongchucvu(rs.getInt("luongchucvu"));
                bangLuongDTO.setSongaydilam(rs.getInt("songaydilam"));
                bangLuongDTO.setSongaynghiphep(rs.getInt("songaynghiphep"));
                bangLuongDTO.setNghikhongphep(rs.getInt("nghikhongphep"));
                bangLuongDTO.setDitrevesom(rs.getInt("ditrevesom"));
                bangLuongDTO.setNgay(rs.getString("ngay"));
                result = bangLuongDTO;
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
    
    public BangLuongDTO getBangLuongThang(int mabangluong) {
        BangLuongDTO result = null;
        try {
            connection = MySQLConnection.getConnection();
            String sql = "SELECT * FROM bangluong WHERE mabangluong=?";
            pst = connection.prepareStatement(sql);
            pst.setInt(1, mabangluong);
            ResultSet rs = (ResultSet) pst.executeQuery();
            while (rs.next()) {
                BangLuongDTO bangLuongDTO = new BangLuongDTO();
                bangLuongDTO.setMabangluong(rs.getInt("mabangluong"));
                bangLuongDTO.setManv(rs.getInt("manv"));
                bangLuongDTO.setLuongchucvu(rs.getInt("luongchucvu"));
                bangLuongDTO.setSongaydilam(rs.getInt("songaydilam"));
                bangLuongDTO.setSongaynghiphep(rs.getInt("songaynghiphep"));
                bangLuongDTO.setNghikhongphep(rs.getInt("nghikhongphep"));
                bangLuongDTO.setDitrevesom(rs.getInt("ditrevesom"));
                bangLuongDTO.setNgay(rs.getString("ngay"));
                result = bangLuongDTO;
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
    
    public int getMaxMaBangLuong() {
        int maxMaBangLuong = -1;
        try {
            connection = MySQLConnection.getConnection();
            String sql = "SELECT MAX(mabangluong) AS maxMa FROM bangluong";
            pst = connection.prepareStatement(sql);
            ResultSet rs = pst.executeQuery();
            if (rs.next()) {
                maxMaBangLuong = rs.getInt("maxMa");
            }
        } catch (SQLException e) {
            System.out.println("Lỗi khi lấy mã bảng lương lớn nhất: " + e.getMessage());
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
        return maxMaBangLuong;
    }
    
    public String getMaxBangLuong(int manv) {
        String maxBangLuong = "";
        try {
            connection = MySQLConnection.getConnection();
            String sql = "SELECT ngay FROM bangluong WHERE mabangluong = (SELECT MAX(mabangluong) FROM bangluong where manv = ?)";
            pst = connection.prepareStatement(sql);
            pst.setInt(1, manv);
            ResultSet rs = pst.executeQuery();
            if (rs.next()) {
                maxBangLuong = rs.getString("ngay");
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
        return maxBangLuong;
    }
}
