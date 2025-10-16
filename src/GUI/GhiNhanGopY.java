package GUI;

import BUS.GopYBUS;
import BUS.NhanVienBUS;
import BUS.XinNghiBUS;
import DAO.GopYDAO;
import DTO.GopYDTO;
import DTO.NhanVienDTO;
import DTO.XinNghiDTO;
import GUI.GY.ChiTietGopY;
import GUI.GY.ChiTietXinNghi;
import GUI.NVien.ChiTietNhanVien;
import javax.swing.*;
import com.formdev.flatlaf.extras.FlatSVGIcon;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableModel;

public class GhiNhanGopY extends javax.swing.JPanel implements ActionListener {

    
    DefaultTableModel tblModel;
    GopYBUS gopYBUS = new GopYBUS();
    GopYDAO gopYDAO = new GopYDAO();
    NhanVienBUS nhanVienBUS = new NhanVienBUS();
    ChiTietGopY chiTietGopY;
    ArrayList<GopYDTO> listGhiNhanGopY = gopYBUS.getAllGopy(); 

    public GhiNhanGopY(ArrayList<Integer> arr) {
        initComponents();
        if(arr.get(1) == 0) btnChiTietGY.setEnabled(false);
        addIcon();
        Color BackgroundColor = new Color(240, 247, 250);
        this.setOpaque(false);
        this.setBorder(new EmptyBorder(10, 10, 10, 10));
        setPreferredSize(new Dimension(1200, 800));

        pnlCenter.setBorder(new EmptyBorder(20, 0, 0, 0));

        pnlCenter.setBackground(BackgroundColor);
        tblGopY.setFocusable(false);
        tblGopY.setDefaultEditor(Object.class, null); // set ko cho sửa dữ liệu trên table
        tblGopY.getColumnModel().getColumn(1).setPreferredWidth(180);
        tblGopY.setFocusable(false);
        tblGopY.setAutoCreateRowSorter(true);

        btnChiTietGY.addActionListener(this);

        setLayout(new BorderLayout());
        setPreferredSize(new Dimension(1200, 800));
        this.add(pnlCenter, BorderLayout.CENTER);
        hienThiListGhiNhanGopY(listGhiNhanGopY);
        hienThiListXinNghi();
    }

    public GhiNhanGopY(){
        initComponents();
        addIcon();
        Color BackgroundColor = new Color(240, 247, 250);
        this.setOpaque(false);
        this.setBorder(new EmptyBorder(10, 10, 10, 10));
        setPreferredSize(new Dimension(1200, 800));

        pnlCenter.setBorder(new EmptyBorder(20, 0, 0, 0));

        pnlCenter.setBackground(BackgroundColor);
        tblGopY.setFocusable(false);
        tblGopY.setDefaultEditor(Object.class, null); // set ko cho sửa dữ liệu trên table
        tblGopY.getColumnModel().getColumn(1).setPreferredWidth(180);
        tblGopY.setFocusable(false);
        tblGopY.setAutoCreateRowSorter(true);

        btnChiTietGY.addActionListener(this);

        setLayout(new BorderLayout());
        setPreferredSize(new Dimension(1200, 800));
        this.add(pnlCenter, BorderLayout.CENTER);
        hienThiListGhiNhanGopY(listGhiNhanGopY);
        hienThiListXinNghi();
    }

    private void addIcon() {
        btnChiTietGY.setIcon(new FlatSVGIcon("./icon/detail.svg"));
        btnChiTietXinNghi.setIcon(new FlatSVGIcon("./icon/detail.svg"));
    }
    
    public void hienThiListGhiNhanGopY(ArrayList<GopYDTO> listGhiNhanGopY) {
        gopYBUS = new GopYBUS();
        gopYDAO = new GopYDAO();
        DefaultTableModel model = (DefaultTableModel) tblGopY.getModel();
        model.setRowCount(0);
        for (GopYDTO GopY : listGhiNhanGopY) {
            Object[] row = {
                GopY.getMaGopY(),    
                nhanVienBUS.selectByID(GopY.getNguoigui()).getHoten(),
                GopY.getNgaygui(),
                GopY.getTrangthai() == 1 ? "Chưa xem" : "Đã xem",
            };
            model.addRow(row);
        }
        // Tạo renderer để hiển thị nội dung ở giữa ô
        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(SwingConstants.CENTER);

        // Áp dụng renderer cho từng cột trong bảng
        for (int i = 0; i < tblGopY.getColumnCount(); i++) {
            tblGopY.getColumnModel().getColumn(i).setCellRenderer(centerRenderer);
        }
    }

    public void hienThiListGhiNhanGopY() {
        gopYBUS = new GopYBUS();
        gopYDAO = new GopYDAO();
        listGhiNhanGopY = gopYBUS.getAllGopy();
        DefaultTableModel model = (DefaultTableModel) tblGopY.getModel();
        model.setRowCount(0);
        for (GopYDTO GopY : listGhiNhanGopY) {
            Object[] row = {
                GopY.getMaGopY(),    
                GopY.getNguoigui(),
                GopY.getNgaygui(),
                GopY.getTrangthai() == 1 ? "Chưa xem" : "Đã xem",
            };
            model.addRow(row);
        }

        // Tạo renderer để hiển thị nội dung ở giữa ô
        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(SwingConstants.CENTER);

        // Áp dụng renderer cho từng cột trong bảng
        for (int i = 0; i < tblGopY.getColumnCount(); i++) {
            tblGopY.getColumnModel().getColumn(i).setCellRenderer(centerRenderer);
        }
    }
    
    public void hienThiListXinNghi() {
        XinNghiBUS xinNghiBUS = new XinNghiBUS();
        NhanVienBUS nvbus = new NhanVienBUS();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        
        ArrayList<XinNghiDTO> listxinnghi = xinNghiBUS.getAllXinNghiCaCongTy();
        DefaultTableModel model = (DefaultTableModel) tblXinNghi.getModel();
        model.setRowCount(0);
        for (XinNghiDTO xinNghiDTO : listxinnghi) {
            NhanVienDTO nvdto = nvbus.selectByID(xinNghiDTO.getManv());
            String tennv = nvdto.getHoten();
            
            String ngayStr = xinNghiDTO.getNgaynopdon().format(formatter);
            Object[] row = {
                xinNghiDTO.getMaxinnghi(),
                tennv,
                ngayStr,
                xinNghiDTO.getTrangthai() == 1 ? "Chưa xem" : "Đã xem",
            };
            model.addRow(row);
        }

        // Tạo renderer để hiển thị nội dung ở giữa ô
        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(SwingConstants.CENTER);

        // Áp dụng renderer cho từng cột trong bảng
        for (int i = 0; i < tblXinNghi.getColumnCount(); i++) {
            tblXinNghi.getColumnModel().getColumn(i).setCellRenderer(centerRenderer);
        }
    }
    
    public void lamMoiDuLieu(){
        listGhiNhanGopY = gopYBUS.getAllGopy();
        hienThiListGhiNhanGopY(listGhiNhanGopY);
        hienThiListXinNghi();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlCenter = new javax.swing.JPanel();
        jPanel1 = new javax.swing.JPanel();
        jScrollPane2 = new javax.swing.JScrollPane();
        tblXinNghi = new javax.swing.JTable();
        btnChiTietXinNghi = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblGopY = new javax.swing.JTable();
        btnChiTietGY = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();

        setBackground(new java.awt.Color(235, 235, 235));
        setPreferredSize(new java.awt.Dimension(1200, 800));
        setLayout(new java.awt.BorderLayout());

        pnlCenter.setBackground(new java.awt.Color(235, 235, 235));

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));

        tblXinNghi.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Mã xin nghỉ", "Tên nhân viên", "Ngày nộp đơn", "Trạng thái"
            }
        ));
        jScrollPane2.setViewportView(tblXinNghi);

        btnChiTietXinNghi.setText("Chi tiết đơn xin nghỉ");
        btnChiTietXinNghi.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnChiTietXinNghiActionPerformed(evt);
            }
        });

        jLabel1.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        jLabel1.setText("Ghi nhận nghỉ phép");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addContainerGap()
                                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 220, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGap(146, 146, 146)
                                .addComponent(btnChiTietXinNghi)))
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 531, Short.MAX_VALUE))
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btnChiTietXinNghi)
                .addGap(31, 31, 31)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 375, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(201, 201, 201))
        );

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));

        tblGopY.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Mã góp ý", "Người gửi", "Ngày gửi", "Trạng thái"
            }
        ));
        jScrollPane1.setViewportView(tblGopY);

        btnChiTietGY.setText("Chi tiết");
        btnChiTietGY.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnChiTietGYActionPerformed(evt);
            }
        });

        jLabel2.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        jLabel2.setText("Ghi nhận góp ý");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(23, 23, 23)
                        .addComponent(jLabel2))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(14, 14, 14)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 619, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(218, 218, 218)
                        .addComponent(btnChiTietGY)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(jLabel2)
                .addGap(1, 1, 1)
                .addComponent(btnChiTietGY)
                .addGap(38, 38, 38)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 375, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout pnlCenterLayout = new javax.swing.GroupLayout(pnlCenter);
        pnlCenter.setLayout(pnlCenterLayout);
        pnlCenterLayout.setHorizontalGroup(
            pnlCenterLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlCenterLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        pnlCenterLayout.setVerticalGroup(
            pnlCenterLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlCenterLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlCenterLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 535, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(259, Short.MAX_VALUE))
        );

        add(pnlCenter, java.awt.BorderLayout.CENTER);
    }// </editor-fold>//GEN-END:initComponents

    private void btnChiTietGYActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnChiTietGYActionPerformed
        
    }//GEN-LAST:event_btnChiTietGYActionPerformed

    private void btnChiTietXinNghiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnChiTietXinNghiActionPerformed
        if(tblXinNghi.getSelectedRow() != -1){
           int row = tblXinNghi.getSelectedRow();
           TableModel model = tblXinNghi.getModel();
           int maxn = Integer.parseInt(model.getValueAt(row, 0).toString());
           ChiTietXinNghi chiTietXinNghi = new ChiTietXinNghi(maxn, this);
           chiTietXinNghi.setVisible(true);
       } else {
           JOptionPane.showMessageDialog(null, "Vui lòng chọn đơn xin nghỉ");
       }
    }//GEN-LAST:event_btnChiTietXinNghiActionPerformed
    
    
       
    private GopYDTO selectGopY() {
        int selectedRow = tblGopY.getSelectedRow();
        GopYDTO result = null;
        if (selectedRow != -1) {
            int magy = (int) tblGopY.getValueAt(selectedRow, 0);
            gopYBUS = new GopYBUS();
            result = gopYBUS.findGopYByID(magy);
        }
        return result;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnChiTietGY) {
            if (selectGopY() != null) {
                chiTietGopY = new ChiTietGopY(selectGopY(), this);
                chiTietGopY.setLocationRelativeTo(null);
                chiTietGopY.setVisible(true);
            } else {
                JOptionPane.showMessageDialog(null, "Vui lòng chọn góp ý");
            }
        }
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnChiTietGY;
    private javax.swing.JButton btnChiTietXinNghi;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JPanel pnlCenter;
    private javax.swing.JTable tblGopY;
    private javax.swing.JTable tblXinNghi;
    // End of variables declaration//GEN-END:variables
}
