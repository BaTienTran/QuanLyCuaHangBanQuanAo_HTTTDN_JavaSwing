/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package GUI.CaNhan;

import BUS.BangLuongBUS;
import BUS.ChamCongBUS;
import BUS.NangLucBUS;
import BUS.NhanVienBUS;
import BUS.PhuCapBUS;
import BUS.TaiKhoanBUS;
import BUS.XinNghiBUS;
import DTO.BangLuongDTO;
import DTO.ChamCongDTO;
import DTO.NangLucDTO;
import DTO.NhanVienDTO;
import DTO.PhuCapDTO;
import DTO.TaiKhoanDTO;
import DTO.XinNghiDTO;
import GUI.NVien.ThemNhanVien;
import GUI.TaiKhoan;
import com.formdev.flatlaf.extras.FlatSVGIcon;
import com.toedter.calendar.JDateChooser;
import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.Period;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Date;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.regex.Pattern;
import javax.swing.ButtonModel;
import javax.swing.JComboBox;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author PC
 */
public class CaNhannv extends javax.swing.JFrame {

    int manv;
    LocalDateTime ngaytaotk = null;
    
    public CaNhannv(NhanVienDTO tk) {
        initComponents();
        setLocationRelativeTo(null);
        manv = tk.getManv();
        hienThiChamCong();
        LoadDuLieu(tk);
        hienThiLichSuXinNghi();
        
        TaiKhoanBUS taiKhoanBUS = new TaiKhoanBUS();
        TaiKhoanDTO taiKhoanDTO = taiKhoanBUS.selectByID(manv);
        ngaytaotk = taiKhoanDTO.getNgay();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        String formattedDate = taiKhoanDTO.getNgay().format(formatter);
        lblNgayTaoTK.setText("Thời điểm tạo tài khoản: "+formattedDate);
        
        hienThiComboboxLuongNam(cbbNam);
        hienThiBangLuong();
    }

    
    public void hienThiBangLuong(){
        BangLuongBUS blbus = new BangLuongBUS();
        PhuCapBUS pcbus = new PhuCapBUS();
        NangLucBUS nlbus = new NangLucBUS();
        
        String thang = "thang";
        String nam = cbbNam.getSelectedItem()+"";
        if(Integer.parseInt(cbbThang.getSelectedItem()+"") <=9 ){
            thang = "0"+cbbThang.getSelectedItem();
        } else thang = cbbThang.getSelectedItem()+"";
        String thangNam = thang+nam;
        BangLuongDTO bangLuongDTO = blbus.getBangLuongThang(thangNam, manv);
        if(bangLuongDTO == null){
            JOptionPane.showMessageDialog(null, "Tháng này không có bảng lương");
            return;
        }
        txtMaBangLuong.setText(bangLuongDTO.getMabangluong()+"");
        txtMaBangLuongNgay.setText(bangLuongDTO.getNgay()+"");
        int mabangluong = bangLuongDTO.getMabangluong();
        
        int luongchucvu = bangLuongDTO.getLuongchucvu();
        int songaydilam = bangLuongDTO.getSongaydilam();
        int songaynghiphep = bangLuongDTO.getSongaynghiphep();
        txtA1.setText(luongchucvu+"");
        txtA2a.setText(songaydilam+"");
        txtA2b.setText((songaynghiphep+""));
        txtA.setText(luongchucvu * (songaydilam + songaynghiphep)+"");
        
        PhuCapDTO pcdto = pcbus.getPhuCap(mabangluong);
        int pc3 = pcdto.getAntrua();
        int pc4 = pcdto.getDilai();
        int pc5 = pcdto.getBaohiem();
        int pc6 = pcdto.getConnho();
        int pc7 = pcdto.getKhac();
        txtB3.setText(pc3+"");
        txtB4.setText(pc4+"");
        txtB5.setText(pc5+"");
        txtB6.setText(pc6+"");
        txtB7.setText(pc7+"");
        txtB.setText(pc3+pc4+pc5+pc6+pc7+"");
        
        int diem = nlbus.getDiemNangLuc(mabangluong);
        long sumA = Integer.parseInt(txtA.getText());
        float diemChia100 = (float) diem/100;
        float sumC = sumA*(1+diemChia100);
        int sumCC = (int) sumC;
        txtC8.setText(diem+"");
        txtC.setText(sumCC+"");
        
        int nghikhongphep = bangLuongDTO.getNghikhongphep();
        int ditrevesom = bangLuongDTO.getDitrevesom();
        txtD9.setText(nghikhongphep+"");
        txtD10.setText(ditrevesom+"");
        txtD.setText(nghikhongphep*50000 + ditrevesom*10000 +"");
        
        txtABCD.setText(Integer.parseInt(txtA.getText()) + Integer.parseInt(txtB.getText()) + Integer.parseInt(txtC.getText()) - Integer.parseInt(txtD.getText()) + "");
    }
    
    public void hienThiComboboxLuongNam(JComboBox jcbb){
        ArrayList<Integer> listnam = new ArrayList<>();
        int nambatdau = ngaytaotk.getYear();
        for(int namhientai = LocalDateTime.now().getYear(); namhientai >= nambatdau; namhientai--){
            listnam.add(namhientai);
        }
        for(Integer nam: listnam){
            jcbb.addItem(nam+"");
        }    
    }
    
    public void hienThiComboboxLuongThang(JComboBox jcbbThang, JComboBox jcbbNam){
        jcbbThang.removeAllItems();
        ArrayList<Integer> listthang = new ArrayList<>();
        int selectedNam = Integer.parseInt(jcbbNam.getSelectedItem().toString());

        if (selectedNam == LocalDateTime.now().getYear()) {
            for (int thanghientai = LocalDateTime.now().getMonthValue(); thanghientai >= 1; thanghientai--) {
                jcbbThang.removeAllItems();
                if(thanghientai == 1) break;
                listthang.add(thanghientai-1);
            }
        } else if (selectedNam == ngaytaotk.getYear()) {
            for (int i = 12; i >= ngaytaotk.getMonthValue(); i--) {
                jcbbThang.removeAllItems();
                listthang.add(i);
            }
        } else {
            for(int i = 12; i>=1; i--){
                jcbbThang.removeAllItems();
                listthang.add(i);
            }
        }
        for(Integer thang: listthang){
            jcbbThang.addItem(thang+"");
        }
    }
    
    public void hienThiChamCong(){
        DefaultTableModel dtm = (DefaultTableModel) tblLichSuchamcong.getModel();
        dtm.setRowCount(0);
        ChamCongBUS ccbus = new ChamCongBUS();
        ArrayList<ChamCongDTO> listChamCongDTOs = ccbus.getAllChamCong(manv);
        for(ChamCongDTO chamCongDTO : listChamCongDTOs){
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
            String ngayStr = chamCongDTO.getCheckin().format(formatter);
            String ngayout;
            if(chamCongDTO.getCheckout() != null){
                ngayout = chamCongDTO.getCheckout().format(formatter);
            } else {
                ngayout = "null";
            }
            Object[] row = {
                ngayStr,
                ngayout,
            };
            dtm.addRow(row);
        }
        
        //         Tạo renderer để hiển thị nội dung ở giữa ô
        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(SwingConstants.CENTER);

        // Áp dụng renderer cho từng cột trong bảng
        for (int i = 0; i < tblLichSuchamcong.getColumnCount(); i++) {
            tblLichSuchamcong.getColumnModel().getColumn(i).setCellRenderer(centerRenderer);
        }
    }
    
    public void hienThiLichSuXinNghi(){
        DefaultTableModel dtm = (DefaultTableModel) tblLichSuXinNghi.getModel();
        dtm.setRowCount(0);
        XinNghiBUS xinNghiBUS = new XinNghiBUS();
        ArrayList<XinNghiDTO> listxiNghiDTOs = xinNghiBUS.getAllXinNghi(manv);
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        for(XinNghiDTO xinNghiDTO : listxiNghiDTOs){
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
            String ngayStr = xinNghiDTO.getNgaynopdon().format(formatter);
            String tungay = sdf.format(xinNghiDTO.getXinnghitungay());
            String denngay = "null";
            if(xinNghiDTO.getXinnghidenngay() != null){
                denngay = sdf.format(xinNghiDTO.getXinnghidenngay());
            }
            String trangthai = "null";
            if(xinNghiDTO.getTrangthai() == 1) {
                trangthai = "Chưa duyệt";
            } else if(xinNghiDTO.getTrangthai() == 2){
                trangthai = "Đã chấp nhận";
            } else trangthai = "Đã từ chối";
            Object[] row = {
                ngayStr,
                tungay,
                denngay,
                trangthai,
            };
            dtm.addRow(row);
        }
        
        //         Tạo renderer để hiển thị nội dung ở giữa ô
        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(SwingConstants.CENTER);

        // Áp dụng renderer cho từng cột trong bảng
        for (int i = 0; i < tblLichSuXinNghi.getColumnCount(); i++) {
            tblLichSuXinNghi.getColumnModel().getColumn(i).setCellRenderer(centerRenderer);
        }
    }
    
    private void LoadDuLieu(NhanVienDTO nhanVienDTO) {   
        txtTenNV.setText(String.valueOf(nhanVienDTO.getHoten()));
        if (nhanVienDTO.getGioitinh() == 1) {
            rdbMale.setSelected(true);
        } else {
            rdbFemale.setSelected(true);
        }
        pnlNgaySinh.setDate(nhanVienDTO.getNgaysinh());
        txtSDT.setText(String.valueOf(nhanVienDTO.getSdt()));
        txtEmail.setText(String.valueOf(nhanVienDTO.getEmail()));

    }

    
    
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        btnGroupGioiTinh = new javax.swing.ButtonGroup();
        buttonGroup1 = new javax.swing.ButtonGroup();
        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        btnCheckin = new javax.swing.JButton();
        btnCheckout = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblLichSuchamcong = new javax.swing.JTable();
        jPanel2 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        txtTenNV = new javax.swing.JTextField();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        txtSDT = new javax.swing.JTextField();
        jLabel11 = new javax.swing.JLabel();
        txtEmail = new javax.swing.JTextField();
        rdbMale = new javax.swing.JRadioButton();
        rdbFemale = new javax.swing.JRadioButton();
        pnlNgaySinh = new com.toedter.calendar.JDateChooser();
        btnSuaThongTin = new javax.swing.JButton();
        btnLuuThongTin = new javax.swing.JButton();
        jPanel3 = new javax.swing.JPanel();
        jLabel4 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        txtXinNghi = new javax.swing.JTextArea();
        jLabel12 = new javax.swing.JLabel();
        btnXinNghi = new javax.swing.JButton();
        jLabel13 = new javax.swing.JLabel();
        pnlXinNghiTuNgay = new com.toedter.calendar.JDateChooser();
        jScrollPane3 = new javax.swing.JScrollPane();
        tblLichSuXinNghi = new javax.swing.JTable();
        rdOmdau = new javax.swing.JRadioButton();
        rdThaiSan = new javax.swing.JRadioButton();
        rdNghiviec = new javax.swing.JRadioButton();
        rdKhac = new javax.swing.JRadioButton();
        jLabel16 = new javax.swing.JLabel();
        pnlXinNghiDenNgay = new com.toedter.calendar.JDateChooser();
        jPanel9 = new javax.swing.JPanel();
        jPanel16 = new javax.swing.JPanel();
        jLabel26 = new javax.swing.JLabel();
        cbbNam = new javax.swing.JComboBox<>();
        cbbThang = new javax.swing.JComboBox<>();
        lblNgayTaoTK = new javax.swing.JLabel();
        jLabel27 = new javax.swing.JLabel();
        jLabel33 = new javax.swing.JLabel();
        jLabel34 = new javax.swing.JLabel();
        jLabel35 = new javax.swing.JLabel();
        txtA = new javax.swing.JTextField();
        jLabel36 = new javax.swing.JLabel();
        jLabel37 = new javax.swing.JLabel();
        jLabel38 = new javax.swing.JLabel();
        txtB = new javax.swing.JTextField();
        jPanel17 = new javax.swing.JPanel();
        jLabel39 = new javax.swing.JLabel();
        txtB3 = new javax.swing.JTextField();
        jLabel40 = new javax.swing.JLabel();
        txtB4 = new javax.swing.JTextField();
        jLabel41 = new javax.swing.JLabel();
        txtB5 = new javax.swing.JTextField();
        jLabel42 = new javax.swing.JLabel();
        txtB6 = new javax.swing.JTextField();
        jLabel43 = new javax.swing.JLabel();
        txtB7 = new javax.swing.JTextField();
        jLabel44 = new javax.swing.JLabel();
        txtC = new javax.swing.JTextField();
        jPanel18 = new javax.swing.JPanel();
        jLabel45 = new javax.swing.JLabel();
        txtC8 = new javax.swing.JTextField();
        jPanel19 = new javax.swing.JPanel();
        jLabel46 = new javax.swing.JLabel();
        txtD9 = new javax.swing.JTextField();
        jLabel47 = new javax.swing.JLabel();
        txtD10 = new javax.swing.JTextField();
        jPanel20 = new javax.swing.JPanel();
        jLabel48 = new javax.swing.JLabel();
        txtA1 = new javax.swing.JTextField();
        jLabel49 = new javax.swing.JLabel();
        txtA2a = new javax.swing.JTextField();
        jLabel52 = new javax.swing.JLabel();
        txtA2b = new javax.swing.JTextField();
        jLabel50 = new javax.swing.JLabel();
        txtD = new javax.swing.JTextField();
        jLabel51 = new javax.swing.JLabel();
        txtABCD = new javax.swing.JTextField();
        btnInLuongThang = new javax.swing.JButton();
        jLabel5 = new javax.swing.JLabel();
        txtMaBangLuong = new javax.swing.JTextField();
        txtMaBangLuongNgay = new javax.swing.JTextField();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        jLabel1.setText("Chấm công:");

        jLabel3.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        jLabel3.setText("Lịch sử chấm công:");

        btnCheckin.setBackground(new java.awt.Color(0, 204, 0));
        btnCheckin.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnCheckin.setForeground(new java.awt.Color(255, 255, 255));
        btnCheckin.setText("Check-in");
        btnCheckin.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCheckinActionPerformed(evt);
            }
        });

        btnCheckout.setBackground(new java.awt.Color(204, 204, 0));
        btnCheckout.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnCheckout.setForeground(new java.awt.Color(255, 255, 255));
        btnCheckout.setText("Check-out");
        btnCheckout.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCheckoutActionPerformed(evt);
            }
        });

        tblLichSuchamcong.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null},
                {null, null},
                {null, null},
                {null, null}
            },
            new String [] {
                "Thời gian check-in", "Thời gian check-out"
            }
        ));
        jScrollPane1.setViewportView(tblLichSuchamcong);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 361, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 139, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(btnCheckin)
                        .addGap(18, 18, 18)
                        .addComponent(btnCheckout))
                    .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 205, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(btnCheckin)
                    .addComponent(btnCheckout))
                .addGap(37, 37, 37)
                .addComponent(jLabel3)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 189, Short.MAX_VALUE)
                .addContainerGap())
        );

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));

        jLabel2.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        jLabel2.setText("Thông tin cá nhân");

        jLabel7.setText("Họ và tên");

        txtTenNV.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txtTenNV.setEnabled(false);

        jLabel8.setText("Giới tính");

        jLabel9.setText("Ngày sinh");

        jLabel10.setText("Số điện thoại");

        txtSDT.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txtSDT.setEnabled(false);

        jLabel11.setText("Email");

        txtEmail.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txtEmail.setEnabled(false);

        btnGroupGioiTinh.add(rdbMale);
        rdbMale.setText("Nam");
        rdbMale.setEnabled(false);

        btnGroupGioiTinh.add(rdbFemale);
        rdbFemale.setText("Nữ");
        rdbFemale.setEnabled(false);

        pnlNgaySinh.setDateFormatString("dd/MM/yyyy");
        pnlNgaySinh.setEnabled(false);

        btnSuaThongTin.setBackground(new java.awt.Color(0, 102, 255));
        btnSuaThongTin.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnSuaThongTin.setForeground(new java.awt.Color(255, 255, 255));
        btnSuaThongTin.setText("Sửa thông tin");
        btnSuaThongTin.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSuaThongTinActionPerformed(evt);
            }
        });

        btnLuuThongTin.setBackground(new java.awt.Color(204, 0, 102));
        btnLuuThongTin.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnLuuThongTin.setForeground(new java.awt.Color(255, 255, 255));
        btnLuuThongTin.setText("Lưu thông tin");
        btnLuuThongTin.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLuuThongTinActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(74, 74, 74)
                .addComponent(rdbMale)
                .addGap(34, 34, 34)
                .addComponent(rdbFemale, javax.swing.GroupLayout.PREFERRED_SIZE, 49, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel2Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 223, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel2Layout.createSequentialGroup()
                        .addGap(26, 26, 26)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtTenNV)
                            .addComponent(txtEmail, javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(txtSDT, javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addComponent(btnSuaThongTin)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(btnLuuThongTin)
                                .addGap(37, 37, 37))
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 72, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel8, javax.swing.GroupLayout.PREFERRED_SIZE, 72, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel9, javax.swing.GroupLayout.PREFERRED_SIZE, 72, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel10, javax.swing.GroupLayout.PREFERRED_SIZE, 72, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel11, javax.swing.GroupLayout.PREFERRED_SIZE, 72, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(pnlNgaySinh, javax.swing.GroupLayout.PREFERRED_SIZE, 285, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(0, 0, Short.MAX_VALUE)))))
                .addContainerGap(59, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel7)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtTenNV, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel8)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(rdbMale)
                    .addComponent(rdbFemale))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel9)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(pnlNgaySinh, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jLabel10)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtSDT, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel11)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtEmail, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnSuaThongTin)
                    .addComponent(btnLuuThongTin))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jPanel3.setBackground(new java.awt.Color(255, 255, 255));

        jLabel4.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        jLabel4.setText("Xin nghỉ");

        jLabel6.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        jLabel6.setText("Lịch sử xin nghỉ");

        txtXinNghi.setColumns(10);
        txtXinNghi.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        txtXinNghi.setLineWrap(true);
        txtXinNghi.setRows(3);
        txtXinNghi.setWrapStyleWord(true);
        jScrollPane2.setViewportView(txtXinNghi);

        jLabel12.setText("Lý do");

        btnXinNghi.setBackground(new java.awt.Color(0, 102, 255));
        btnXinNghi.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnXinNghi.setForeground(new java.awt.Color(255, 255, 255));
        btnXinNghi.setText("Nộp đơn xin nghỉ");
        btnXinNghi.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnXinNghiActionPerformed(evt);
            }
        });

        jLabel13.setText("Từ ngày");

        pnlXinNghiTuNgay.setDateFormatString("dd/MM/yyyy");

        tblLichSuXinNghi.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Ngày nộp đơn", "Từ ngày", "Đến ngày", "Trạng thái"
            }
        ));
        jScrollPane3.setViewportView(tblLichSuXinNghi);

        buttonGroup1.add(rdOmdau);
        rdOmdau.setText("Ốm đau");

        buttonGroup1.add(rdThaiSan);
        rdThaiSan.setText("Thai sản");

        buttonGroup1.add(rdNghiviec);
        rdNghiviec.setText("Nghỉ việc");

        buttonGroup1.add(rdKhac);
        rdKhac.setSelected(true);
        rdKhac.setText("Khác");

        jLabel16.setText("Đến hết ngày");

        pnlXinNghiDenNgay.setDateFormatString("dd/MM/yyyy");

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 91, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(32, 32, 32)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addComponent(jLabel12, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(16, 16, 16)
                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 323, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGroup(jPanel3Layout.createSequentialGroup()
                                        .addComponent(rdOmdau)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                        .addComponent(rdThaiSan)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(rdNghiviec, javax.swing.GroupLayout.PREFERRED_SIZE, 77, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(rdKhac, javax.swing.GroupLayout.PREFERRED_SIZE, 57, javax.swing.GroupLayout.PREFERRED_SIZE))))
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(btnXinNghi)
                                    .addGroup(jPanel3Layout.createSequentialGroup()
                                        .addComponent(jLabel13, javax.swing.GroupLayout.PREFERRED_SIZE, 53, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(pnlXinNghiTuNgay, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(35, 35, 35)
                                        .addComponent(jLabel16, javax.swing.GroupLayout.PREFERRED_SIZE, 78, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(pnlXinNghiDenNgay, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                .addGap(0, 6, Short.MAX_VALUE))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel4)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel12)
                    .addComponent(rdOmdau)
                    .addComponent(rdThaiSan)
                    .addComponent(rdNghiviec)
                    .addComponent(rdKhac))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 134, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(pnlXinNghiTuNgay, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel13)
                    .addComponent(pnlXinNghiDenNgay, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel16))
                .addGap(18, 18, 18)
                .addComponent(btnXinNghi)
                .addGap(114, 114, 114)
                .addComponent(jLabel6)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 271, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jPanel16.setBackground(new java.awt.Color(255, 255, 255));

        jLabel26.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        jLabel26.setText("Bảng lương");

        cbbNam.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cbbNamActionPerformed(evt);
            }
        });

        cbbThang.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cbbThangActionPerformed(evt);
            }
        });

        lblNgayTaoTK.setText("Ngày tạo tài khoản:");

        jLabel27.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel27.setText("B. Phụ cấp");

        jLabel33.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel33.setForeground(new java.awt.Color(204, 0, 0));
        jLabel33.setText("Tổng thực lĩnh");

        jLabel34.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel34.setText("A. Lương cơ bản");

        jLabel35.setText("= (1) * (2a + 2b) =");

        txtA.setEnabled(false);

        jLabel36.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel36.setText("C. Năng lực");

        jLabel37.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel37.setText("D. Vi phạm");

        jLabel38.setText("= (3) + (4) + (5) + (6) + (7) =");

        txtB.setEnabled(false);

        jLabel39.setText("Ăn trưa (3):");

        txtB3.setEnabled(false);

        jLabel40.setText("Đi lại (4):");

        txtB4.setEnabled(false);
        txtB4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtB4ActionPerformed(evt);
            }
        });

        jLabel41.setText("Bảo hiểm (5):");

        txtB5.setEnabled(false);
        txtB5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtB5ActionPerformed(evt);
            }
        });

        jLabel42.setText("Con nhỏ (6):");

        txtB6.setEnabled(false);

        jLabel43.setText("Khác (7):");

        txtB7.setEnabled(false);

        javax.swing.GroupLayout jPanel17Layout = new javax.swing.GroupLayout(jPanel17);
        jPanel17.setLayout(jPanel17Layout);
        jPanel17Layout.setHorizontalGroup(
            jPanel17Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel17Layout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addGroup(jPanel17Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel17Layout.createSequentialGroup()
                        .addGap(213, 213, 213)
                        .addGroup(jPanel17Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel17Layout.createSequentialGroup()
                                .addComponent(jLabel40)
                                .addGap(43, 43, 43)
                                .addGroup(jPanel17Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(txtB6, javax.swing.GroupLayout.PREFERRED_SIZE, 94, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(txtB4, javax.swing.GroupLayout.PREFERRED_SIZE, 94, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addComponent(jLabel42)))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel17Layout.createSequentialGroup()
                        .addGroup(jPanel17Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(jPanel17Layout.createSequentialGroup()
                                .addComponent(jLabel43)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(txtB7, javax.swing.GroupLayout.PREFERRED_SIZE, 85, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel17Layout.createSequentialGroup()
                                .addComponent(jLabel39, javax.swing.GroupLayout.PREFERRED_SIZE, 64, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(txtB3, javax.swing.GroupLayout.PREFERRED_SIZE, 85, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(0, 0, Short.MAX_VALUE))
                            .addGroup(jPanel17Layout.createSequentialGroup()
                                .addComponent(jLabel41)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(txtB5)))
                        .addGap(231, 231, 231)))
                .addGap(17, 17, 17))
        );
        jPanel17Layout.setVerticalGroup(
            jPanel17Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel17Layout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addGroup(jPanel17Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel39)
                    .addComponent(txtB3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel40)
                    .addComponent(txtB4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel17Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel41)
                    .addComponent(txtB5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel42)
                    .addComponent(txtB6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(15, 15, 15)
                .addGroup(jPanel17Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel43)
                    .addComponent(txtB7, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(20, Short.MAX_VALUE))
        );

        jLabel44.setText("= A * (1 + (8)/100) =");

        txtC.setEnabled(false);

        jLabel45.setText("Điểm năng lực (8):");

        txtC8.setEnabled(false);

        javax.swing.GroupLayout jPanel18Layout = new javax.swing.GroupLayout(jPanel18);
        jPanel18.setLayout(jPanel18Layout);
        jPanel18Layout.setHorizontalGroup(
            jPanel18Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel18Layout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addComponent(jLabel45, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(34, 34, 34)
                .addComponent(txtC8, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
        );
        jPanel18Layout.setVerticalGroup(
            jPanel18Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel18Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel18Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtC8, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel45))
                .addContainerGap(8, Short.MAX_VALUE))
        );

        jLabel46.setText("Nghỉ không phép (9):");

        txtD9.setEnabled(false);

        jLabel47.setText("Đi trễ về sớm (10):");

        txtD10.setEnabled(false);

        javax.swing.GroupLayout jPanel19Layout = new javax.swing.GroupLayout(jPanel19);
        jPanel19.setLayout(jPanel19Layout);
        jPanel19Layout.setHorizontalGroup(
            jPanel19Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel19Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel19Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel46, javax.swing.GroupLayout.PREFERRED_SIZE, 113, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel47, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel19Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(txtD9, javax.swing.GroupLayout.DEFAULT_SIZE, 71, Short.MAX_VALUE)
                    .addComponent(txtD10))
                .addContainerGap())
        );
        jPanel19Layout.setVerticalGroup(
            jPanel19Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel19Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel19Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtD9, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel46))
                .addGap(18, 18, 18)
                .addGroup(jPanel19Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel47)
                    .addComponent(txtD10, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jLabel48.setText("Lương chức vụ (1):");

        txtA1.setEnabled(false);

        jLabel49.setText("Số ngày đi làm (2a):");

        txtA2a.setEnabled(false);

        jLabel52.setText("Số ngày nghỉ phép (2b):");

        txtA2b.setEnabled(false);

        javax.swing.GroupLayout jPanel20Layout = new javax.swing.GroupLayout(jPanel20);
        jPanel20.setLayout(jPanel20Layout);
        jPanel20Layout.setHorizontalGroup(
            jPanel20Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel20Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel20Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel48, javax.swing.GroupLayout.PREFERRED_SIZE, 109, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel49))
                .addGap(18, 18, 18)
                .addGroup(jPanel20Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel20Layout.createSequentialGroup()
                        .addComponent(txtA1, javax.swing.GroupLayout.PREFERRED_SIZE, 87, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(jPanel20Layout.createSequentialGroup()
                        .addComponent(txtA2a, javax.swing.GroupLayout.PREFERRED_SIZE, 87, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 26, Short.MAX_VALUE)
                        .addComponent(jLabel52)
                        .addGap(18, 18, 18)
                        .addComponent(txtA2b, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(23, 23, 23))))
        );
        jPanel20Layout.setVerticalGroup(
            jPanel20Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel20Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel20Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel48)
                    .addComponent(txtA1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel20Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel49)
                    .addComponent(txtA2a, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel52)
                    .addComponent(txtA2b, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(12, Short.MAX_VALUE))
        );

        jLabel50.setText("= 50.000 * (9) + 10.000 * (10) =");

        txtD.setEnabled(false);

        jLabel51.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel51.setText("= A + B + C - D =");

        txtABCD.setEnabled(false);

        btnInLuongThang.setBackground(new java.awt.Color(255, 51, 0));
        btnInLuongThang.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnInLuongThang.setForeground(new java.awt.Color(255, 255, 255));
        btnInLuongThang.setText("In bảng lương");
        btnInLuongThang.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnInLuongThangActionPerformed(evt);
            }
        });

        jLabel5.setText("Mã bảng lương:");

        txtMaBangLuong.setEnabled(false);

        txtMaBangLuongNgay.setEnabled(false);

        javax.swing.GroupLayout jPanel16Layout = new javax.swing.GroupLayout(jPanel16);
        jPanel16.setLayout(jPanel16Layout);
        jPanel16Layout.setHorizontalGroup(
            jPanel16Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel16Layout.createSequentialGroup()
                .addGroup(jPanel16Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel16Layout.createSequentialGroup()
                        .addGap(14, 14, 14)
                        .addGroup(jPanel16Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel16Layout.createSequentialGroup()
                                .addComponent(jLabel36)
                                .addGap(18, 18, 18)
                                .addComponent(jLabel44)
                                .addGap(18, 18, 18)
                                .addComponent(txtC, javax.swing.GroupLayout.PREFERRED_SIZE, 77, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel16Layout.createSequentialGroup()
                                .addComponent(jLabel34)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jLabel35, javax.swing.GroupLayout.PREFERRED_SIZE, 113, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(txtA, javax.swing.GroupLayout.PREFERRED_SIZE, 102, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel16Layout.createSequentialGroup()
                                .addComponent(jLabel27)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jLabel38)
                                .addGap(2, 2, 2)
                                .addComponent(txtB, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel16Layout.createSequentialGroup()
                                .addGroup(jPanel16Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(jPanel18, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGroup(jPanel16Layout.createSequentialGroup()
                                        .addComponent(jLabel37)
                                        .addGap(18, 18, 18)
                                        .addComponent(jLabel50)))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(txtD, javax.swing.GroupLayout.PREFERRED_SIZE, 83, javax.swing.GroupLayout.PREFERRED_SIZE))))
                    .addGroup(jPanel16Layout.createSequentialGroup()
                        .addGap(23, 23, 23)
                        .addComponent(jPanel20, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel16Layout.createSequentialGroup()
                        .addGap(84, 84, 84)
                        .addGroup(jPanel16Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel16Layout.createSequentialGroup()
                                .addComponent(cbbNam, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(34, 34, 34)
                                .addComponent(cbbThang, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel16Layout.createSequentialGroup()
                                .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 93, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(txtMaBangLuong, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(30, 30, 30)
                        .addGroup(jPanel16Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtMaBangLuongNgay, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnInLuongThang))))
                .addContainerGap(9, Short.MAX_VALUE))
            .addGroup(jPanel16Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel26, javax.swing.GroupLayout.PREFERRED_SIZE, 132, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(73, 73, 73)
                .addComponent(lblNgayTaoTK, javax.swing.GroupLayout.PREFERRED_SIZE, 276, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel16Layout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(jLabel33)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel51)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtABCD, javax.swing.GroupLayout.PREFERRED_SIZE, 132, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(21, 21, 21))
            .addGroup(jPanel16Layout.createSequentialGroup()
                .addGroup(jPanel16Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel16Layout.createSequentialGroup()
                        .addGap(24, 24, 24)
                        .addComponent(jPanel17, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel16Layout.createSequentialGroup()
                        .addGap(54, 54, 54)
                        .addComponent(jPanel19, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(0, 0, Short.MAX_VALUE))
        );
        jPanel16Layout.setVerticalGroup(
            jPanel16Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel16Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel16Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel26)
                    .addComponent(lblNgayTaoTK, javax.swing.GroupLayout.PREFERRED_SIZE, 16, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel16Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(txtMaBangLuong, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtMaBangLuongNgay, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 26, Short.MAX_VALUE)
                .addGroup(jPanel16Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(cbbNam, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cbbThang, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnInLuongThang))
                .addGroup(jPanel16Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel16Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jLabel34)
                        .addComponent(jLabel35))
                    .addGroup(jPanel16Layout.createSequentialGroup()
                        .addGap(5, 5, 5)
                        .addComponent(txtA, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jPanel20, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(jPanel16Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel27)
                    .addComponent(jLabel38)
                    .addComponent(txtB, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel17, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel16Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel36)
                    .addComponent(jLabel44)
                    .addComponent(txtC, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel18, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel16Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel37)
                    .addComponent(jLabel50)
                    .addComponent(txtD, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jPanel19, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(jPanel16Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel33)
                    .addComponent(jLabel51)
                    .addComponent(txtABCD, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(63, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout jPanel9Layout = new javax.swing.GroupLayout(jPanel9);
        jPanel9.setLayout(jPanel9Layout);
        jPanel9Layout.setHorizontalGroup(
            jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel9Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel16, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        jPanel9Layout.setVerticalGroup(
            jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel9Layout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(jPanel16, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel9, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jPanel9, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                        .addComponent(jPanel3, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                            .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGap(18, 18, 18)
                            .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnCheckinActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCheckinActionPerformed
        // TODO add your handling code here:
        ChamCongBUS ccbus = new ChamCongBUS();     
        ChamCongDTO chamCongGanNhat = ccbus.getChamCong(manv);

        if (chamCongGanNhat != null && chamCongGanNhat.getCheckin() != null) {
            LocalDateTime ngaymoinhattrongdb = chamCongGanNhat.getCheckin();
            LocalDateTime homnay = LocalDateTime.now();

            if (ngaymoinhattrongdb.toLocalDate().equals(homnay.toLocalDate())) {
                JOptionPane.showMessageDialog(null, "Hôm nay đã checkin lúc " + ngaymoinhattrongdb.toLocalTime());
                btnCheckin.setEnabled(false);
                return;
            }
        }

        // Nếu chưa checkin hôm nay hoặc không có dữ liệu chấm công gần nhất
        boolean thanhCong = ccbus.checkin(manv);
        if (thanhCong) {
            JOptionPane.showMessageDialog(null, "Check-in thành công", "Thông báo", JOptionPane.INFORMATION_MESSAGE);
        }
        hienThiChamCong();
    }//GEN-LAST:event_btnCheckinActionPerformed

    private void btnCheckoutActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCheckoutActionPerformed
        // TODO add your handling code here:
        ChamCongBUS ccbus = new ChamCongBUS();     
        ChamCongDTO chamCongGanNhat = ccbus.getChamCong(manv);

        if (chamCongGanNhat != null && chamCongGanNhat.getCheckin() != null) {
            LocalDateTime ngaymoinhattrongdb = chamCongGanNhat.getCheckin();
            LocalDateTime ngaymoinhattrongdbcheckout = chamCongGanNhat.getCheckout();
            LocalDateTime homnay = LocalDateTime.now();

            if (ngaymoinhattrongdb.toLocalDate().equals(homnay.toLocalDate())) {
                if (ngaymoinhattrongdbcheckout == null) {
                    boolean thanhCong = ccbus.checkout(manv);
                    if (thanhCong) {
                        JOptionPane.showMessageDialog(null, "Check-out thành công", "Thông báo", JOptionPane.INFORMATION_MESSAGE);
                        btnCheckout.setEnabled(false);
                        hienThiChamCong();
                    }
                } else {
                    JOptionPane.showMessageDialog(null, "Hôm nay đã checkout lúc " + ngaymoinhattrongdbcheckout.toLocalTime());
                    btnCheckout.setEnabled(false);
                }
            } else {
                JOptionPane.showMessageDialog(null, "Hôm nay chưa checkin");
            }
        } else {
            JOptionPane.showMessageDialog(null, "Chưa có dữ liệu chấm công hôm nay");
        }
    }//GEN-LAST:event_btnCheckoutActionPerformed

    private void btnSuaThongTinActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSuaThongTinActionPerformed
        // TODO add your handling code here:
        txtTenNV.setEnabled(true);
        rdbFemale.setEnabled(true);
        rdbMale.setEnabled(true);
        pnlNgaySinh.setEnabled(true);
        txtSDT.setEnabled(true);
        txtEmail.setEnabled(true);
    }//GEN-LAST:event_btnSuaThongTinActionPerformed

    private void btnLuuThongTinActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLuuThongTinActionPerformed
        // TODO add your handling code here:
        Date ngaysinh = pnlNgaySinh.getDate();
        if(txtTenNV.getText().isEmpty() || txtEmail.getText().isEmpty() || txtSDT.getText().isEmpty() || ngaysinh == null){
            JOptionPane.showMessageDialog(null, "Vui lòng nhập đủ thông tin");
            return;
        }
        if(!isValidName(txtTenNV.getText())){
            JOptionPane.showMessageDialog(null, "Tên không được chứa số hoặc ký tự đặc biệt, chỉ chữ và khoảng trắng");
            return;
        }
        if(!isValidPhone(txtSDT.getText())){
            JOptionPane.showMessageDialog(null, "Số điện thoại phải bắt đầu bằng số 0 và có đúng 10 chữ số");
            return;
        }
        if(!isValidEmail(txtEmail.getText())){
            JOptionPane.showMessageDialog(null, "Hãy nhập Email đúng định dạng");
            return;
        }
        JTextField textField = (JTextField) pnlNgaySinh.getDateEditor().getUiComponent();
        String input = textField.getText().trim();
        if (!input.matches("\\d{2}/\\d{2}/\\d{4}")) {
            JOptionPane.showMessageDialog(null, "Ngày sinh không đúng định dạng dd/MM/yyyy");
            return;
        }

        Date date = pnlNgaySinh.getDate();
        if (date == null) {
            JOptionPane.showMessageDialog(null, "Ngày sinh không hợp lệ hoặc chưa chọn");
            return;
        }

        LocalDate ngaySinh = date.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
        if (!isValidNgaySinh(ngaySinh)) {
            JOptionPane.showMessageDialog(null, "Ngày sinh không hợp lệ");
            return;
        }
        
        //Sua nhan vien
        NhanVienDTO nhanVienDTO = new NhanVienDTO();
        nhanVienDTO.setManv(manv);
        nhanVienDTO.setHoten(txtTenNV.getText());
        nhanVienDTO.setGioitinh(rdbMale.isSelected() ? 1 : 0);
        Date ngsinh = pnlNgaySinh.getDate();
        nhanVienDTO.setNgaysinh(ngsinh);
        nhanVienDTO.setSdt(txtSDT.getText());
        nhanVienDTO.setEmail(txtEmail.getText());
        NhanVienBUS nhanVienBUS = new NhanVienBUS();
        boolean thanhCong = nhanVienBUS.suaNhanVien(nhanVienDTO);
        if(thanhCong){
            JOptionPane.showMessageDialog(null, "Thay đổi thông tin thành công", "Thông báo", JOptionPane.INFORMATION_MESSAGE);
            txtTenNV.setEnabled(false);
            rdbFemale.setEnabled(false);
            rdbMale.setEnabled(false);
            pnlNgaySinh.setEnabled(false);
            txtSDT.setEnabled(false);
            txtEmail.setEnabled(false);
        }

        
    }//GEN-LAST:event_btnLuuThongTinActionPerformed

    private void btnXinNghiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnXinNghiActionPerformed
        // TODO add your handling code here:
        if(rdNghiviec.isSelected()){
            pnlXinNghiDenNgay.setEnabled(false);
            pnlXinNghiTuNgay.setEnabled(false);
            pnlXinNghiTuNgay.setDate(new java.util.Date());
            pnlXinNghiDenNgay.setDate(null);
        } else {
            pnlXinNghiDenNgay.setEnabled(true);
            pnlXinNghiTuNgay.setEnabled(true);
            JTextField textField = (JTextField) pnlXinNghiTuNgay.getDateEditor().getUiComponent();
            String input = textField.getText().trim();
            JTextField textField2 = (JTextField) pnlXinNghiDenNgay.getDateEditor().getUiComponent();
            String input2 = textField2.getText().trim();
            if (!input.matches("\\d{2}/\\d{2}/\\d{4}") || !input2.matches("\\d{2}/\\d{2}/\\d{4}")) {
                JOptionPane.showMessageDialog(null, "Ngày xin nghỉ không đúng định dạng dd/MM/yyyy");
                return;
            }

            Date date = pnlXinNghiTuNgay.getDate();
            Date date2 = pnlXinNghiDenNgay.getDate();
            if (date == null || date2 == null) {
                JOptionPane.showMessageDialog(null, "Vui lòng chọn ngày.");
                return;
            }

            LocalDate ngay = date.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
            LocalDate ngay2 = date2.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
            if (!isValidNgayTrong90Ngay(ngay) || !isValidNgayTrong90Ngay(ngay2)) {
                JOptionPane.showMessageDialog(null, "Ngày phải sau hôm nay và không quá 90 ngày.");
                return;
            }

            if(!isNgay1SauNgay2(ngay2, ngay)){
                JOptionPane.showMessageDialog(null, "Ngày nghỉ chưa hợp lệ");
                return;
            }
        }
        
        if(!isValidDoDaiNoiDung(txtXinNghi.getText())){
            JOptionPane.showMessageDialog(null, "Lý do xin nghỉ phải từ 10-250 ký tự");
            return;
        }

        XinNghiDTO xinNghiDTO = new XinNghiDTO();
        xinNghiDTO.setManv(manv);
        xinNghiDTO.setXinnghitungay(pnlXinNghiTuNgay.getDate());
        xinNghiDTO.setXinnghidenngay(pnlXinNghiDenNgay.getDate());
        int kieu = 0;
        if(rdOmdau.isSelected()){
            kieu = 1;
        } else if(rdThaiSan.isSelected()){
            kieu = 2;
        } else if(rdNghiviec.isSelected()){
            kieu = 3;
        } else if(rdKhac.isSelected()){
            kieu = 4;
        }
        xinNghiDTO.setKieu(kieu);
        xinNghiDTO.setLydo(txtXinNghi.getText());
        XinNghiBUS xnbus = new XinNghiBUS();
        boolean thanhCong = xnbus.themXinNghi(xinNghiDTO);
        if(thanhCong){
            JOptionPane.showMessageDialog(null, "Đã thêm đơn xin nghỉ, hãy đợi phản hồi từ Quản lý", "Thông báo", JOptionPane.INFORMATION_MESSAGE);
            hienThiLichSuXinNghi();
            txtXinNghi.setText("");
            pnlXinNghiTuNgay.setDate(null);
            pnlXinNghiDenNgay.setDate(null);
            rdKhac.setSelected(true);
        }
        
    }//GEN-LAST:event_btnXinNghiActionPerformed

    private void cbbNamActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbbNamActionPerformed
        // TODO add your handling code here:
        cbbThang.removeAllItems();
        hienThiComboboxLuongThang(cbbThang, cbbNam);
    }//GEN-LAST:event_cbbNamActionPerformed

    private void cbbThangActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbbThangActionPerformed
        // TODO add your handling code here:
        if(cbbNam.getSelectedItem() != null && cbbThang.getSelectedItem() != null){
            hienThiBangLuong();
        }
    }//GEN-LAST:event_cbbThangActionPerformed

    private void txtB4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtB4ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtB4ActionPerformed

    private void txtB5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtB5ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtB5ActionPerformed

    private void btnInLuongThangActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnInLuongThangActionPerformed
        // TODO add your handling code here:
        if(txtMaBangLuong.getText().equals("")){
            JOptionPane.showMessageDialog(null, "Chưa có bảng lương được chọn");
            return;
        }
        InBangLuongT inBangLuongT = new InBangLuongT();
        inBangLuongT.bangLuongThang(Integer.parseInt(txtMaBangLuong.getText()));
    }//GEN-LAST:event_btnInLuongThangActionPerformed
    public static boolean isNgay1SauNgay2(LocalDate ngay1, LocalDate ngay2) {
        if (ngay1 == null || ngay2 == null) return false;
        return ngay1.isAfter(ngay2) || ngay1.isEqual(ngay2);
    }

    public static boolean isValidNgayTrong90Ngay(LocalDate ngay) {
        if (ngay == null) return false;

        LocalDate today = LocalDate.now();
        LocalDate maxNgay = today.plusDays(90); // ngày hiện tại + 90 ngày

        // Ngày phải sau hôm nay và không vượt quá 90 ngày
        return ngay.isAfter(today) && (ngay.isBefore(maxNgay) || ngay.isEqual(maxNgay));
    }

    public static boolean isValidDoDaiNoiDung(String noiDung) {
        if (noiDung == null) return false;

        // Trim bỏ khoảng trắng đầu cuối và đếm ký tự thật
        int length = noiDung.trim().length();

        return length >= 10 && length <= 250;
    }
    
    public static boolean isValidName(String name) {
    // Tên không được chứa số hoặc ký tự đặc biệt, chỉ chữ và khoảng trắng
        String regex = "^[a-zA-ZÀ-Ỹà-ỹ\\s]{2,50}$";
        return name != null && name.matches(regex);
    }

    public static boolean isValidPhone(String phone) {
    // Bắt đầu bằng số 0 và có đúng 10 chữ số
        String regex = "^0\\d{9}$";
        return phone != null && phone.matches(regex);
    }

    public static boolean isValidEmail(String email) {
        String regex = "^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,}$";
        return email != null && email.matches(regex);
    }

    public static boolean isValidNgaySinh(LocalDate ngaySinh) {
        if (ngaySinh == null) return false;

        LocalDate today = LocalDate.now();

        // Không được lớn hơn ngày hiện tại
        if (ngaySinh.isAfter(today)) return false;

        // Tính tuổi
        Period age = Period.between(ngaySinh, today);
        int years = age.getYears();

        // Phải đủ 18 tuổi và không quá 100 tuổi
        return years >= 18 && years <= 100;
    }
    
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCheckin;
    private javax.swing.JButton btnCheckout;
    private javax.swing.ButtonGroup btnGroupGioiTinh;
    private javax.swing.JButton btnInLuongThang;
    private javax.swing.JButton btnLuuThongTin;
    private javax.swing.JButton btnSuaThongTin;
    private javax.swing.JButton btnXinNghi;
    private javax.swing.ButtonGroup buttonGroup1;
    private javax.swing.JComboBox<String> cbbNam;
    private javax.swing.JComboBox<String> cbbThang;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel26;
    private javax.swing.JLabel jLabel27;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel33;
    private javax.swing.JLabel jLabel34;
    private javax.swing.JLabel jLabel35;
    private javax.swing.JLabel jLabel36;
    private javax.swing.JLabel jLabel37;
    private javax.swing.JLabel jLabel38;
    private javax.swing.JLabel jLabel39;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel40;
    private javax.swing.JLabel jLabel41;
    private javax.swing.JLabel jLabel42;
    private javax.swing.JLabel jLabel43;
    private javax.swing.JLabel jLabel44;
    private javax.swing.JLabel jLabel45;
    private javax.swing.JLabel jLabel46;
    private javax.swing.JLabel jLabel47;
    private javax.swing.JLabel jLabel48;
    private javax.swing.JLabel jLabel49;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel50;
    private javax.swing.JLabel jLabel51;
    private javax.swing.JLabel jLabel52;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel16;
    private javax.swing.JPanel jPanel17;
    private javax.swing.JPanel jPanel18;
    private javax.swing.JPanel jPanel19;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel20;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel9;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JLabel lblNgayTaoTK;
    private com.toedter.calendar.JDateChooser pnlNgaySinh;
    private com.toedter.calendar.JDateChooser pnlXinNghiDenNgay;
    private com.toedter.calendar.JDateChooser pnlXinNghiTuNgay;
    private javax.swing.JRadioButton rdKhac;
    private javax.swing.JRadioButton rdNghiviec;
    private javax.swing.JRadioButton rdOmdau;
    private javax.swing.JRadioButton rdThaiSan;
    private javax.swing.JRadioButton rdbFemale;
    private javax.swing.JRadioButton rdbMale;
    private javax.swing.JTable tblLichSuXinNghi;
    private javax.swing.JTable tblLichSuchamcong;
    private javax.swing.JTextField txtA;
    private javax.swing.JTextField txtA1;
    private javax.swing.JTextField txtA2a;
    private javax.swing.JTextField txtA2b;
    private javax.swing.JTextField txtABCD;
    private javax.swing.JTextField txtB;
    private javax.swing.JTextField txtB3;
    private javax.swing.JTextField txtB4;
    private javax.swing.JTextField txtB5;
    private javax.swing.JTextField txtB6;
    private javax.swing.JTextField txtB7;
    private javax.swing.JTextField txtC;
    private javax.swing.JTextField txtC8;
    private javax.swing.JTextField txtD;
    private javax.swing.JTextField txtD10;
    private javax.swing.JTextField txtD9;
    private javax.swing.JTextField txtEmail;
    private javax.swing.JTextField txtMaBangLuong;
    private javax.swing.JTextField txtMaBangLuongNgay;
    private javax.swing.JTextField txtSDT;
    private javax.swing.JTextField txtTenNV;
    private javax.swing.JTextArea txtXinNghi;
    // End of variables declaration//GEN-END:variables
}
