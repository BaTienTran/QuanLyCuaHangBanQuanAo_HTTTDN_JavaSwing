/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package GUI.NQuyen;

import BUS.LichSuChucVuBUS;
import BUS.NhanVienBUS;
import BUS.NhomQuyenBUS;
import DTO.LichSuChucVuDTO;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author PC
 */
public class LichSuChucVu extends javax.swing.JFrame {

    /**
     * Creates new form LichSuChucVu
     */
    public LichSuChucVu() {
        initComponents();
        setLocationRelativeTo(null);
        hienThiListNhomQuyen();
    }

    public void hienThiListNhomQuyen() {
        LichSuChucVuBUS lscvbus = new LichSuChucVuBUS();
        ArrayList<LichSuChucVuDTO> ds = lscvbus.getAllLichSuChucVuDTOs();
        NhanVienBUS nvbus = new NhanVienBUS();
        NhomQuyenBUS nqbus = new NhomQuyenBUS();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        
        DefaultTableModel model = (DefaultTableModel) tblLichSuChucVu.getModel();
        model.setRowCount(0);
        for (LichSuChucVuDTO lichSuChucVuDTO : ds) {
            String tennv = nvbus.selectByID(lichSuChucVuDTO.getManv()).getHoten();
            String chucvu = nqbus.selectByID(lichSuChucVuDTO.getManhomquyen()).getTennhomquyen();
            String ngaybatdau = lichSuChucVuDTO.getThoigianbatdau().format(formatter);
            String ngayketthuc = lichSuChucVuDTO.getThoigianketthuc().format(formatter);
            Object[] row = {
                lichSuChucVuDTO.getMals(),
                tennv,
                chucvu,
                ngaybatdau,
                ngayketthuc,
            };
            model.addRow(row);
        }

        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(SwingConstants.CENTER);

        for (int i = 0; i < tblLichSuChucVu.getColumnCount(); i++) {
            tblLichSuChucVu.getColumnModel().getColumn(i).setCellRenderer(centerRenderer);
        }
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        tblLichSuChucVu = new javax.swing.JTable();
        btnThoat = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        tblLichSuChucVu.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "Mã LSCV", "Nhân viên", "Nhóm quyền", "Thời gian bắt đầu", "Thời gian kết thúc"
            }
        ));
        jScrollPane1.setViewportView(tblLichSuChucVu);

        btnThoat.setBackground(new java.awt.Color(255, 0, 51));
        btnThoat.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        btnThoat.setForeground(new java.awt.Color(255, 255, 255));
        btnThoat.setText("Thoát");
        btnThoat.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnThoatActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 771, Short.MAX_VALUE)
                .addContainerGap())
            .addGroup(layout.createSequentialGroup()
                .addGap(350, 350, 350)
                .addComponent(btnThoat)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnThoat)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnThoatActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnThoatActionPerformed
        // TODO add your handling code here:
        dispose();
    }//GEN-LAST:event_btnThoatActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnThoat;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tblLichSuChucVu;
    // End of variables declaration//GEN-END:variables
}
