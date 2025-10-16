/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package GUI.TKhoan;

import BUS.ChamCongBUS;
import BUS.NhanVienBUS;
import BUS.TaiKhoanBUS;
import BUS.XinNghiBUS;
import DTO.ChamCongDTO;
import DTO.NhanVienDTO;
import DTO.TaiKhoanDTO;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.sql.Date;
import java.time.LocalDate;
import javax.swing.JComboBox;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author PC
 */
public class ChamCong extends javax.swing.JFrame {

    /**
     * Creates new form ChamCong
     */
    LocalDateTime now = LocalDateTime.now();
    Date date = java.sql.Date.valueOf(now.toLocalDate());   
        
    public ChamCong() {
        initComponents();
        setLocationRelativeTo(null);
        hienThiChamCong(date);
        hienThiComboboxLuongNam(cbNam);
        
    }


    public void hienThiComboboxLuongNam(JComboBox jcbb){
        cbNam.removeAllItems();
        ArrayList<Integer> listnam = new ArrayList<>();
        int nambatdau = 2020;
        for(int namhientai = LocalDateTime.now().getYear(); namhientai >= nambatdau; namhientai--){
            listnam.add(namhientai);
        }
        for(Integer nam: listnam){
            jcbb.addItem(nam+"");
        }    
    }
    
    public void hienThiComboboxLuongThang(JComboBox jcbbThang, JComboBox jcbbNam){
        cbThang.removeAllItems();
        ArrayList<Integer> listthang = new ArrayList<>();
        if(jcbbNam.getSelectedItem() != null){
            int selectedNam = Integer.parseInt(jcbbNam.getSelectedItem().toString());

            if (selectedNam == LocalDateTime.now().getYear()) {
                for (int thanghientai = LocalDateTime.now().getMonthValue(); thanghientai >= 1; thanghientai--) {
                    listthang.add(thanghientai);
                }
            } else if (selectedNam == 2020) {
                for (int i = 12; i >= 1; i--) {               
                    listthang.add(i);
                }
            } else {
                for(int i = 12; i>=1; i--){
                    listthang.add(i);
                }
            }
            for(Integer thang: listthang){
                if(thang <= 9){
                    jcbbThang.addItem("0"+thang);
                } else jcbbThang.addItem(thang+"");
            }
        }
    }
    
    public void hienThiComboboxNgay(){
        if(cbThang.getSelectedItem() != null && cbNam.getSelectedItem() != null){
            cbNgay.removeAllItems();
            ArrayList<Integer> listngay = new ArrayList<>();
            int selectedThang = Integer.parseInt(cbThang.getSelectedItem().toString());
            int selectedNam = Integer.parseInt(cbNam.getSelectedItem().toString());
            int thanghientai = LocalDateTime.now().getMonthValue();
            int homnay = LocalDate.now().getDayOfMonth();
            if(selectedThang == thanghientai){
                
                for(int i = homnay; i>= 1; i--){
                    listngay.add(i);
                }
            }
            else if(selectedThang == 1 || selectedThang == 3 || selectedThang == 5 || selectedThang == 7 || selectedThang == 8 || selectedThang == 10 || selectedThang == 12){
                for(int i = 31; i>=1; i--){
                    listngay.add(i);
                }
            } else if(selectedThang == 2){
                int k = laNamNhuan(selectedNam)? 29 : 28;
                for(int i = k; i>=1; i--){
                    listngay.add(i);
                }
            } else {
                for(int i = 30; i>=1; i--){
                    listngay.add(i);
                }
            }
            for(Integer ngay: listngay){
                if(ngay <= 9){
                    cbNgay.addItem("0"+ngay);
                } else cbNgay.addItem(ngay+"");
            }
        }
        
    }
    
    public boolean laNamNhuan(int nam) {
        return (nam % 4 == 0 && nam % 100 != 0) || (nam % 400 == 0);
    }

    public void hienThiChamCong(Date ngay) {
        TaiKhoanBUS taiKhoanBus = new TaiKhoanBUS();
        ArrayList<TaiKhoanDTO> ds = taiKhoanBus.getAllTaiKhoanTonTaiTheoThoiGian(ngay);
        DefaultTableModel model = (DefaultTableModel) tblChamCong.getModel();
        NhanVienBUS nhanVienBUS = new NhanVienBUS();
        ChamCongBUS chamCongBUS = new ChamCongBUS();
//        LocalDateTime now = LocalDateTime.now();
//        Date date = java.sql.Date.valueOf(now.toLocalDate());
        XinNghiBUS xinNghiBUS = new XinNghiBUS();
        model.setRowCount(0);
        for (TaiKhoanDTO taiKhoan : ds) {
            NhanVienDTO tennv = nhanVienBUS.selectByID(taiKhoan.getManv());
            ChamCongDTO chamCongDTO = chamCongBUS.getNVChamCongHomNay(taiKhoan.getManv(), ngay);
            LocalDateTime tgci = null;
            LocalDateTime tgco = null;
            int ditre = -1;
            String vipham;
            boolean dcnghi = false;

            if (chamCongDTO != null) {
                tgci = chamCongDTO.getCheckin();
                tgco = chamCongDTO.getCheckout();              
                ditre = chamCongDTO.getVipham();

                switch (ditre) {
                    case 0:
                        vipham = "0";
                        break;
                    case -1:
                        vipham = "Nghỉ";
                        break;
                    default:
                        vipham = ditre + "";
                        break;
                }

                dcnghi = xinNghiBUS.kiemTraDuocNghi(chamCongDTO.getManv(), ngay);
            } else {
                vipham = "Nghỉ";
                dcnghi = xinNghiBUS.kiemTraDuocNghi(taiKhoan.getManv(), ngay);
            }

            Object[] row = {
                taiKhoan.getManv(),
                tennv.getHoten(),
                tgci == null ? "null" : tgci,
                tgco == null ? "null" : tgco,
                vipham,
                dcnghi ? "Nghỉ có phép" : "Không được nghỉ",
            };
            model.addRow(row);
        }


        // Tạo renderer để hiển thị nội dung ở giữa ô
        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(SwingConstants.CENTER);

        // Áp dụng renderer cho từng cột trong bảng
        for (int i = 0; i < tblChamCong.getColumnCount(); i++) {
            tblChamCong.getColumnModel().getColumn(i).setCellRenderer(centerRenderer);
        }
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        cbNam = new javax.swing.JComboBox<>();
        cbThang = new javax.swing.JComboBox<>();
        cbNgay = new javax.swing.JComboBox<>();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblChamCong = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setBackground(new java.awt.Color(255, 255, 255));

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));

        cbNam.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { " " }));
        cbNam.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cbNamActionPerformed(evt);
            }
        });

        cbThang.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { " " }));
        cbThang.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cbThangActionPerformed(evt);
            }
        });

        cbNgay.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { " " }));
        cbNgay.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cbNgayActionPerformed(evt);
            }
        });

        jLabel1.setText("Năm");

        jLabel2.setText("Tháng");

        jLabel3.setText("Ngày");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(243, 243, 243)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(cbNam, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(28, 28, 28)
                .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(cbThang, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(32, 32, 32)
                .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(cbNgay, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addGap(0, 43, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(cbNam, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cbThang, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cbNgay, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel1)
                    .addComponent(jLabel2)
                    .addComponent(jLabel3))
                .addGap(27, 27, 27))
        );

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));

        jScrollPane1.setBackground(new java.awt.Color(254, 255, 255));

        tblChamCong.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Mã nhân viên", "Tên nhân viên", "Thời gian checkin", "Thời gian checkout", "Đi trễ về sớm", "Được nghỉ"
            }
        ));
        jScrollPane1.setViewportView(tblChamCong);

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 1091, Short.MAX_VALUE)
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 499, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 6, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void cbNamActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbNamActionPerformed
        // TODO add your handling code here:
        if(cbNam.getSelectedItem() != null){
            hienThiComboboxLuongThang(cbThang, cbNam);
        }
    }//GEN-LAST:event_cbNamActionPerformed

    private void cbThangActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbThangActionPerformed
        // TODO add your handling code here:
        if(cbThang.getSelectedItem() != null && cbNam.getSelectedItem() != null){
            hienThiComboboxNgay();
        }
    }//GEN-LAST:event_cbThangActionPerformed

    private void cbNgayActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbNgayActionPerformed
        // TODO add your handling code here:
        if(cbThang.getSelectedItem() != null && cbNam.getSelectedItem() != null && cbNgay.getSelectedItem() != null){
            String dateStr = cbNam.getSelectedItem().toString() + "-" + cbThang.getSelectedItem().toString() + "-" + cbNgay.getSelectedItem().toString(); // "2025-04-21"
            LocalDate date = LocalDate.parse(dateStr); // Theo định dạng mặc định yyyy-MM-dd
            java.sql.Date sqlDate = java.sql.Date.valueOf(date);
            hienThiChamCong(sqlDate);
        }
    }//GEN-LAST:event_cbNgayActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JComboBox<String> cbNam;
    private javax.swing.JComboBox<String> cbNgay;
    private javax.swing.JComboBox<String> cbThang;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tblChamCong;
    // End of variables declaration//GEN-END:variables
}
