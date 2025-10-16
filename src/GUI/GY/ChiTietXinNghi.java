/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package GUI.GY;

import BUS.NhanVienBUS;
import BUS.XinNghiBUS;
import DTO.XinNghiDTO;
import GUI.GhiNhanGopY;
import com.toedter.calendar.JDateChooser;
import javax.swing.JOptionPane;

/**
 *
 * @author PC
 */
public class ChiTietXinNghi extends javax.swing.JFrame {

    /**
     * Creates new form ChiTietXinNghi
     */
    XinNghiDTO xinNghiDTO;
    GhiNhanGopY ghiNhanGopY = new GhiNhanGopY();
    
    public ChiTietXinNghi(int maxn, GhiNhanGopY ghiNhanGopYs) {
        initComponents();
        setLocationRelativeTo(null);
        this.ghiNhanGopY = ghiNhanGopYs;
        XinNghiBUS xinNghiBUS = new XinNghiBUS();
        xinNghiDTO = xinNghiBUS.getXinNghiDTO(maxn);
        
        LoadDaTa();
    }

    public void LoadDaTa(){
        NhanVienBUS nvbus = new NhanVienBUS();
        String tennv = nvbus.selectByID(xinNghiDTO.getManv()).getHoten();
        txtHoTen.setText(tennv);
        int kieunghi = xinNghiDTO.getKieu();
        switch(kieunghi){
            case 1: 
                rdOmdau.setSelected(true);
                break;
            case 2:
                rdThaiSan.setSelected(true);
                break;
            case 3:
                rdNghiviec.setSelected(true);
                break;
            default:
                rdThaiSan.setSelected(true);
                break;
        }
        String lydo = xinNghiDTO.getLydo();
        txtLyDo.setText(lydo);
        JDateChooser ngaysinh = new JDateChooser();
        pnlXinNghiTuNgay.setDate(xinNghiDTO.getXinnghitungay());
        pnlXinNghiDenNgay.setDate(xinNghiDTO.getXinnghidenngay());
        int trangthai = xinNghiDTO.getTrangthai();
        switch(trangthai){
            case 1: 
                rdChuaDuyet.setSelected(true);
                break;
            case 2:
                rdDaDuyet.setSelected(true);
                break;
            default:
                rdChoNghi.setSelected(true);
                break;
        }
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        buttonGroup1 = new javax.swing.ButtonGroup();
        buttonGroup2 = new javax.swing.ButtonGroup();
        jPanel3 = new javax.swing.JPanel();
        jScrollPane2 = new javax.swing.JScrollPane();
        txtLyDo = new javax.swing.JTextArea();
        jLabel12 = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        pnlXinNghiTuNgay = new com.toedter.calendar.JDateChooser();
        rdOmdau = new javax.swing.JRadioButton();
        rdThaiSan = new javax.swing.JRadioButton();
        rdNghiviec = new javax.swing.JRadioButton();
        rdKhac = new javax.swing.JRadioButton();
        jLabel16 = new javax.swing.JLabel();
        pnlXinNghiDenNgay = new com.toedter.calendar.JDateChooser();
        btnUpdate = new javax.swing.JButton();
        btnCancel = new javax.swing.JButton();
        jLabel14 = new javax.swing.JLabel();
        rdChuaDuyet = new javax.swing.JRadioButton();
        rdDaDuyet = new javax.swing.JRadioButton();
        rdChoNghi = new javax.swing.JRadioButton();
        jLabel15 = new javax.swing.JLabel();
        txtHoTen = new javax.swing.JTextField();
        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        jPanel3.setBackground(new java.awt.Color(255, 255, 255));

        txtLyDo.setColumns(10);
        txtLyDo.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        txtLyDo.setLineWrap(true);
        txtLyDo.setRows(3);
        txtLyDo.setText("em xin phép được nghỉ để thi công chức");
        txtLyDo.setWrapStyleWord(true);
        txtLyDo.setEnabled(false);
        jScrollPane2.setViewportView(txtLyDo);

        jLabel12.setText("Lý do");

        jLabel13.setText("Từ ngày");

        pnlXinNghiTuNgay.setDateFormatString("dd/MM/yyyy");
        pnlXinNghiTuNgay.setEnabled(false);

        buttonGroup1.add(rdOmdau);
        rdOmdau.setText("Ốm đau");
        rdOmdau.setEnabled(false);

        buttonGroup1.add(rdThaiSan);
        rdThaiSan.setText("Thai sản");
        rdThaiSan.setEnabled(false);

        buttonGroup1.add(rdNghiviec);
        rdNghiviec.setText("Nghỉ việc");
        rdNghiviec.setEnabled(false);

        buttonGroup1.add(rdKhac);
        rdKhac.setSelected(true);
        rdKhac.setText("Khác");
        rdKhac.setEnabled(false);

        jLabel16.setText("Đến hết ngày");

        pnlXinNghiDenNgay.setDateFormatString("dd/MM/yyyy");
        pnlXinNghiDenNgay.setEnabled(false);

        btnUpdate.setBackground(new java.awt.Color(0, 102, 255));
        btnUpdate.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        btnUpdate.setForeground(new java.awt.Color(255, 255, 255));
        btnUpdate.setText("Lưu thông tin");
        btnUpdate.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnUpdateActionPerformed(evt);
            }
        });

        btnCancel.setBackground(new java.awt.Color(204, 0, 102));
        btnCancel.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        btnCancel.setForeground(new java.awt.Color(255, 255, 255));
        btnCancel.setText("Hủy bỏ");
        btnCancel.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCancelActionPerformed(evt);
            }
        });

        jLabel14.setText("Trạng thái");

        buttonGroup2.add(rdChuaDuyet);
        rdChuaDuyet.setSelected(true);
        rdChuaDuyet.setText("Chưa duyệt");

        buttonGroup2.add(rdDaDuyet);
        rdDaDuyet.setText("Đã duyệt");

        buttonGroup2.add(rdChoNghi);
        rdChoNghi.setText("Nghỉ việc");

        jLabel15.setText("Họ tên");

        txtHoTen.setText("Nguyễn Vân A");
        txtHoTen.setEnabled(false);

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(32, 32, 32)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addComponent(jLabel13, javax.swing.GroupLayout.PREFERRED_SIZE, 53, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(pnlXinNghiTuNgay, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(35, 35, 35)
                                .addComponent(jLabel16, javax.swing.GroupLayout.PREFERRED_SIZE, 78, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(pnlXinNghiDenNgay, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addComponent(jLabel14)
                                .addGap(39, 39, 39)
                                .addComponent(rdChuaDuyet)
                                .addGap(18, 18, 18)
                                .addComponent(rdDaDuyet)
                                .addGap(18, 18, 18)
                                .addComponent(rdChoNghi, javax.swing.GroupLayout.PREFERRED_SIZE, 77, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel3Layout.createSequentialGroup()
                                    .addComponent(jLabel15, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGap(18, 18, 18)
                                    .addComponent(txtHoTen))
                                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel3Layout.createSequentialGroup()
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
                                            .addComponent(rdKhac, javax.swing.GroupLayout.PREFERRED_SIZE, 57, javax.swing.GroupLayout.PREFERRED_SIZE)))))))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(109, 109, 109)
                        .addComponent(btnUpdate, javax.swing.GroupLayout.PREFERRED_SIZE, 126, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(40, 40, 40)
                        .addComponent(btnCancel, javax.swing.GroupLayout.PREFERRED_SIZE, 129, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(0, 93, Short.MAX_VALUE))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(13, 13, 13)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel15)
                    .addComponent(txtHoTen, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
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
                .addGap(54, 54, 54)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel14)
                    .addComponent(rdChuaDuyet)
                    .addComponent(rdDaDuyet)
                    .addComponent(rdChoNghi))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 75, Short.MAX_VALUE)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnUpdate, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnCancel, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(30, 30, 30))
        );

        jPanel1.setBackground(new java.awt.Color(204, 51, 0));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("CHI TIẾT XIN NGHỈ");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(98, 98, 98)
                .addComponent(jLabel1)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(41, 41, 41)
                .addComponent(jLabel1)
                .addContainerGap(43, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 12, Short.MAX_VALUE))
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnUpdateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUpdateActionPerformed
        XinNghiDTO xndto = new XinNghiDTO();
        xndto.setMaxinnghi(xinNghiDTO.getMaxinnghi());
        xndto.setManv(xinNghiDTO.getManv());
        xndto.setKieu(xinNghiDTO.getKieu());
        
        int trangthaidon = 0;
        if(rdChuaDuyet.isSelected()) trangthaidon = 1;
        if(rdDaDuyet.isSelected()) trangthaidon = 2;
        if(rdChoNghi.isSelected()) trangthaidon = 3;
        
        xndto.setTrangthai(trangthaidon);
        
        XinNghiBUS xnbus = new XinNghiBUS();
        boolean thanhCong = xnbus.suaXinNghi(xndto);
        if (thanhCong) {
            JOptionPane.showMessageDialog(null, "Đã thay đổi trạng thái đơn xin nghỉ của nhân viên", "Thông báo", JOptionPane.INFORMATION_MESSAGE);
            ghiNhanGopY.hienThiListXinNghi();
            dispose();
        }
    }//GEN-LAST:event_btnUpdateActionPerformed

    private void btnCancelActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCancelActionPerformed
        dispose();
    }//GEN-LAST:event_btnCancelActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCancel;
    private javax.swing.JButton btnUpdate;
    private javax.swing.ButtonGroup buttonGroup1;
    private javax.swing.ButtonGroup buttonGroup2;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane2;
    private com.toedter.calendar.JDateChooser pnlXinNghiDenNgay;
    private com.toedter.calendar.JDateChooser pnlXinNghiTuNgay;
    private javax.swing.JRadioButton rdChoNghi;
    private javax.swing.JRadioButton rdChuaDuyet;
    private javax.swing.JRadioButton rdDaDuyet;
    private javax.swing.JRadioButton rdKhac;
    private javax.swing.JRadioButton rdNghiviec;
    private javax.swing.JRadioButton rdOmdau;
    private javax.swing.JRadioButton rdThaiSan;
    private javax.swing.JTextField txtHoTen;
    private javax.swing.JTextArea txtLyDo;
    // End of variables declaration//GEN-END:variables
}
