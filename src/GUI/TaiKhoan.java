package GUI;

import BUS.NhanVienBUS;
import BUS.TaiKhoanBUS;
//import DAO.NhomQuyenDAO;
import DAO.TaiKhoanDAO;
import DTO.TaiKhoanDTO;
import GUI.TKhoan.ChamCong;
import GUI.TKhoan.ChonNhanVien;
import GUI.TKhoan.DanhGiaNhanVien;
import GUI.TKhoan.ThemTaiKhoan;
import GUI.TKhoan.SuaTaiKhoan;
import GUI.TKhoan.XemBangLuong;
import com.formdev.flatlaf.extras.FlatSVGIcon;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.io.IOException;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableModel;

public class TaiKhoan extends javax.swing.JPanel implements ActionListener {

    /**
     * Creates new form TaiKhoan
     */
    DefaultTableModel tblModel;
    TaiKhoanBUS taiKhoanBus = new TaiKhoanBUS();
    ThemTaiKhoan themTaiKhoan;
    SuaTaiKhoan suaTaiKhoan;
    ChonNhanVien chonNhanVien;
    ArrayList<TaiKhoanDTO> listTaiKhoan = taiKhoanBus.getAllTaiKhoan();
 

    public TaiKhoan(ArrayList<Integer> arr) {
        initComponents();
        if(arr.get(0) == 0) btnThemTK.setEnabled(false);
        if(arr.get(1) == 0) btnSuaTK.setEnabled(false);
        if(arr.get(2) == 0) btnXoaTK.setEnabled(false);
        addIcon();
        Color BackgroundColor = new Color(240, 247, 250);
        this.setOpaque(false);
        this.setBorder(new EmptyBorder(10, 10, 10, 10));
        setPreferredSize(new Dimension(1200, 800));

        pnlCenter.setBorder(new EmptyBorder(20, 0, 0, 0));

        pnlCenter.setBackground(BackgroundColor);
        tblTaiKhoan.setFocusable(false);
        tblTaiKhoan.setDefaultEditor(Object.class, null); // set ko cho sửa dữ liệu trên table
        tblTaiKhoan.getColumnModel().getColumn(1).setPreferredWidth(180);
        tblTaiKhoan.setFocusable(false);
        tblTaiKhoan.setAutoCreateRowSorter(true);

        btnThemTK.addActionListener(this);
        btnSuaTK.addActionListener(this);
        btnXoaTK.addActionListener(this);
        btnXuatExcelTK.addActionListener(this);

        setLayout(new BorderLayout());
        setPreferredSize(new Dimension(1200, 800));
        this.add(pnlTop, BorderLayout.NORTH);
        this.add(pnlCenter, BorderLayout.CENTER);

        hienThiListTaiKhoan(listTaiKhoan);
    }

    public void hienThiListTaiKhoan(ArrayList<TaiKhoanDTO> listTaiKhoan) {
        taiKhoanBus = new TaiKhoanBUS();
        DefaultTableModel model = (DefaultTableModel) tblTaiKhoan.getModel();
        model.setRowCount(0);
        for (TaiKhoanDTO taiKhoan : listTaiKhoan) {
            String trangthai = null;
            if (taiKhoan.getTrangthai() == 1) {
                trangthai = "Hoạt động";
            } else if (taiKhoan.getTrangthai() == 0) {
                trangthai = "Ngưng hoạt động";
            }
            
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
            String ngayStr = taiKhoan.getNgay().format(formatter);
            
            NhanVienBUS nvbus = new NhanVienBUS();
            String tennv = nvbus.selectByID(taiKhoan.getManv()).getHoten();
            
            Object[] row = {
                taiKhoan.getManv(),
                tennv,
                taiKhoan.getUsername(),
                taiKhoanBus.selectTenNhomQuyenByMaNQ(taiKhoan.getManhomquyen()),
                trangthai,
                ngayStr};
            model.addRow(row);
        }

        // Tạo renderer để hiển thị nội dung ở giữa ô
        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(SwingConstants.CENTER);

        // Áp dụng renderer cho từng cột trong bảng
        for (int i = 0; i < tblTaiKhoan.getColumnCount(); i++) {
            tblTaiKhoan.getColumnModel().getColumn(i).setCellRenderer(centerRenderer);
        }
    }
    
    public void hienThiListTaiKhoan() {
        taiKhoanBus = new TaiKhoanBUS();
        ArrayList<TaiKhoanDTO> ds = taiKhoanBus.getAllTaiKhoan();
        DefaultTableModel model = (DefaultTableModel) tblTaiKhoan.getModel();
        model.setRowCount(0);
        for (TaiKhoanDTO taiKhoan : ds) {
            String trangthai = null;
            if (taiKhoan.getTrangthai() == 1) {
                trangthai = "Hoạt động";
            } else if (taiKhoan.getTrangthai() == 0) {
                trangthai = "Ngưng hoạt động";
            }
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
            String ngayStr = taiKhoan.getNgay().format(formatter);
            
            NhanVienBUS nvbus = new NhanVienBUS();
            String tennv = nvbus.selectByID(taiKhoan.getManv()).getHoten();
            
            Object[] row = {
                taiKhoan.getManv(),
                tennv,
                taiKhoan.getUsername(),
                taiKhoanBus.selectTenNhomQuyenByMaNQ(taiKhoan.getManhomquyen()),
                trangthai,
                ngayStr};
            model.addRow(row);
        }

        // Tạo renderer để hiển thị nội dung ở giữa ô
        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(SwingConstants.CENTER);

        // Áp dụng renderer cho từng cột trong bảng
        for (int i = 0; i < tblTaiKhoan.getColumnCount(); i++) {
            tblTaiKhoan.getColumnModel().getColumn(i).setCellRenderer(centerRenderer);
        }
    }
    
    public void hienThiListTaiKhoanTheoTen(String key) {
        taiKhoanBus = new TaiKhoanBUS();
        listTaiKhoan = taiKhoanBus.getAllTaiKhoanTheoTen(key);
        DefaultTableModel model = (DefaultTableModel) tblTaiKhoan.getModel();
        model.setRowCount(0);
        for (TaiKhoanDTO taiKhoan : listTaiKhoan) {
            String trangthai = null;
            if (taiKhoan.getTrangthai() == 1) {
                trangthai = "Hoạt động";
            } else if (taiKhoan.getTrangthai() == 0) {
                trangthai = "Ngưng hoạt động";
            }
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
            String ngayStr = taiKhoan.getNgay().format(formatter);
            NhanVienBUS nvbus = new NhanVienBUS();
            String tennv = nvbus.selectByID(taiKhoan.getManv()).getHoten();
            Object[] row = {
                taiKhoan.getManv(),
                tennv,
                taiKhoan.getUsername(),
                taiKhoanBus.selectTenNhomQuyenByMaNQ(taiKhoan.getManhomquyen()),
                trangthai,
                ngayStr};
            model.addRow(row);
        }

        // Tạo renderer để hiển thị nội dung ở giữa ô
        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(SwingConstants.CENTER);

        // Áp dụng renderer cho từng cột trong bảng
        for (int i = 0; i < tblTaiKhoan.getColumnCount(); i++) {
            tblTaiKhoan.getColumnModel().getColumn(i).setCellRenderer(centerRenderer);
        }
    }

    private void addIcon() {
        btnThemTK.setIcon(new FlatSVGIcon("./icon/add.svg"));
        btnSuaTK.setIcon(new FlatSVGIcon("./icon/edit.svg"));
        btnXoaTK.setIcon(new FlatSVGIcon("./icon/delete.svg"));
        btnXuatExcelTK.setIcon(new FlatSVGIcon("./icon/export_excel.svg"));
        btnDanhGia.setIcon(new FlatSVGIcon("./icon/chamluong.svg"));
        jButton1.setIcon(new FlatSVGIcon("./icon/chamcong.svg"));
        btnBangLuong.setIcon(new FlatSVGIcon("./icon/bangluong.svg"));
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlTop = new javax.swing.JPanel();
        btnThemTK = new javax.swing.JButton();
        btnSuaTK = new javax.swing.JButton();
        btnXoaTK = new javax.swing.JButton();
        btnXuatExcelTK = new javax.swing.JButton();
        jButton1 = new javax.swing.JButton();
        btnDanhGia = new javax.swing.JButton();
        btnBangLuong = new javax.swing.JButton();
        pnlCenter = new javax.swing.JPanel();
        jScrollPane2 = new javax.swing.JScrollPane();
        tblTaiKhoan = new javax.swing.JTable();
        jLabel1 = new javax.swing.JLabel();
        txtTimKiem = new javax.swing.JTextField();

        setPreferredSize(new java.awt.Dimension(1200, 800));
        setRequestFocusEnabled(false);
        setLayout(new java.awt.BorderLayout());

        pnlTop.setBackground(new java.awt.Color(255, 255, 255));
        pnlTop.setPreferredSize(new java.awt.Dimension(1200, 70));

        btnThemTK.setText("Thêm");
        btnThemTK.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnThemTKActionPerformed(evt);
            }
        });
        pnlTop.add(btnThemTK);

        btnSuaTK.setText("Sửa");
        btnSuaTK.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSuaTKActionPerformed(evt);
            }
        });
        pnlTop.add(btnSuaTK);

        btnXoaTK.setText("Xóa");
        btnXoaTK.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnXoaTKActionPerformed(evt);
            }
        });
        pnlTop.add(btnXoaTK);

        btnXuatExcelTK.setText("Xuất excel");
        btnXuatExcelTK.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnXuatExcelTKActionPerformed(evt);
            }
        });
        pnlTop.add(btnXuatExcelTK);

        jButton1.setText("Chấm công");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        pnlTop.add(jButton1);

        btnDanhGia.setText("Chấm lương");
        btnDanhGia.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDanhGiaActionPerformed(evt);
            }
        });
        pnlTop.add(btnDanhGia);

        btnBangLuong.setText("Bảng lương");
        btnBangLuong.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBangLuongActionPerformed(evt);
            }
        });
        pnlTop.add(btnBangLuong);

        add(pnlTop, java.awt.BorderLayout.NORTH);

        pnlCenter.setBackground(new java.awt.Color(255, 255, 255));

        tblTaiKhoan.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Mã NV", "Tên nhân viên", "Tên đăng nhập", "Nhóm quyền", "Trạng thái", "Ngày tạo tài khoản"
            }
        ));
        jScrollPane2.setViewportView(tblTaiKhoan);

        jLabel1.setText("Tìm kiếm :");

        txtTimKiem.setPreferredSize(new java.awt.Dimension(200, 30));
        txtTimKiem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtTimKiemActionPerformed(evt);
            }
        });
        txtTimKiem.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txtTimKiemKeyPressed(evt);
            }
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtTimKiemKeyReleased(evt);
            }
        });

        javax.swing.GroupLayout pnlCenterLayout = new javax.swing.GroupLayout(pnlCenter);
        pnlCenter.setLayout(pnlCenterLayout);
        pnlCenterLayout.setHorizontalGroup(
            pnlCenterLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane2, javax.swing.GroupLayout.DEFAULT_SIZE, 879, Short.MAX_VALUE)
            .addGroup(pnlCenterLayout.createSequentialGroup()
                .addGap(310, 310, 310)
                .addComponent(jLabel1)
                .addGap(27, 27, 27)
                .addComponent(txtTimKiem, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        pnlCenterLayout.setVerticalGroup(
            pnlCenterLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlCenterLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlCenterLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtTimKiem, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel1))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.DEFAULT_SIZE, 525, Short.MAX_VALUE))
        );

        add(pnlCenter, java.awt.BorderLayout.CENTER);
    }// </editor-fold>//GEN-END:initComponents

    private void btnSuaTKActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSuaTKActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btnSuaTKActionPerformed

    private void btnXoaTKActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnXoaTKActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btnXoaTKActionPerformed

    private void txtTimKiemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtTimKiemActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtTimKiemActionPerformed

    private void btnXuatExcelTKActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnXuatExcelTKActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btnXuatExcelTKActionPerformed

    private void txtTimKiemKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtTimKiemKeyPressed
        // TODO add your handling code here:
//        if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
//            String keyword = txtTimKiem.getText().trim();
//            timKiemTaiKhoan(keyword);
//        }
    }//GEN-LAST:event_txtTimKiemKeyPressed

    private void btnThemTKActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnThemTKActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btnThemTKActionPerformed

    private void txtTimKiemKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtTimKiemKeyReleased
        // TODO add your handling code here:
        hienThiListTaiKhoanTheoTen(txtTimKiem.getText());
    }//GEN-LAST:event_txtTimKiemKeyReleased

    private void btnDanhGiaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDanhGiaActionPerformed
        // TODO add your handling code here:
        if(tblTaiKhoan.getSelectedRow() != -1){
           int row = tblTaiKhoan.getSelectedRow();
           TableModel model = tblTaiKhoan.getModel();
           int maNCC = Integer.parseInt(model.getValueAt(row, 0).toString());
           DanhGiaNhanVien danhGiaNhanVien = new DanhGiaNhanVien(maNCC);
           danhGiaNhanVien.setVisible(true);
       } else {
           JOptionPane.showMessageDialog(null, "Vui lòng chọn tài khoản");
       }
    }//GEN-LAST:event_btnDanhGiaActionPerformed

    private void btnBangLuongActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBangLuongActionPerformed
        // TODO add your handling code here:
        if(tblTaiKhoan.getSelectedRow() != -1){
           int row = tblTaiKhoan.getSelectedRow();
           TableModel model = tblTaiKhoan.getModel();
           int maNCC = Integer.parseInt(model.getValueAt(row, 0).toString());
            XemBangLuong xemBangLuong = new XemBangLuong(maNCC);
           xemBangLuong.setVisible(true);
       } else {
           JOptionPane.showMessageDialog(null, "Vui lòng chọn tài khoản");
       }
    }//GEN-LAST:event_btnBangLuongActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        // TODO add your handling code here:
        ChamCong chamCong = new ChamCong();
        chamCong.setVisible(true);
    }//GEN-LAST:event_jButton1ActionPerformed

        private void xoaTaiKhoan() {
            int selectedRow = tblTaiKhoan.getSelectedRow();
            if (selectedRow != -1) {
                int manv = (int) tblTaiKhoan.getValueAt(selectedRow, 0);

                // Hiển thị hộp thoại xác nhận
                int confirm = JOptionPane.showConfirmDialog(null, 
                    "Bạn có chắc chắn muốn xóa tài khoản này?", 
                    "Xác nhận xóa", 
                    JOptionPane.YES_NO_OPTION);

                if (confirm == JOptionPane.YES_OPTION) {
                    taiKhoanBus = new TaiKhoanBUS();
                    boolean thanhCong = taiKhoanBus.xoaTaiKhoan(manv);
                    if (thanhCong) {
                        JOptionPane.showMessageDialog(null, "Xóa tài khoản thành công");
                        listTaiKhoan = taiKhoanBus.getAllTaiKhoan();
                        hienThiListTaiKhoan(listTaiKhoan);
                    } else {
                        JOptionPane.showMessageDialog(null, "Xóa tài khoản lỗi");
                    }
                } else {
                    // Người dùng chọn không xóa
                    JOptionPane.showMessageDialog(null, "Hủy thao tác xóa tài khoản.");
                }
            } else {
                JOptionPane.showMessageDialog(null, "Vui lòng chọn tài khoản để xóa");
            }
        }


    private TaiKhoanDTO selectTaiKhoan() {
        int selectedRow = tblTaiKhoan.getSelectedRow();
        TaiKhoanDTO result = null;
        if (selectedRow != -1) {
            int manv = (int) tblTaiKhoan.getValueAt(selectedRow, 0);
            taiKhoanBus = new TaiKhoanBUS();
            result = taiKhoanBus.selectByID(manv);
        }
        return result;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnThemTK) {
            chonNhanVien = new ChonNhanVien(this);
            chonNhanVien.setLocationRelativeTo(null);
            chonNhanVien.setVisible(true);
        } else if (e.getSource() == btnXoaTK) {
            xoaTaiKhoan();
        } else if (e.getSource() == btnSuaTK) {
            if (selectTaiKhoan() != null) {
                suaTaiKhoan = new SuaTaiKhoan(this, selectTaiKhoan());
                suaTaiKhoan.setLocationRelativeTo(null);
                suaTaiKhoan.setVisible(true);
            } else {
                JOptionPane.showMessageDialog(null, "Vui lòng chọn tài khoản");
            }
        } else if (e.getSource() == btnXuatExcelTK) {
            XuatExcel xuatExcel = new XuatExcel();
            try {
                xuatExcel.exportJTableToExcel(tblTaiKhoan);
            } catch (IOException ex) {
                Logger.getLogger(TaiKhoan.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBangLuong;
    private javax.swing.JButton btnDanhGia;
    private javax.swing.JButton btnSuaTK;
    private javax.swing.JButton btnThemTK;
    private javax.swing.JButton btnXoaTK;
    private javax.swing.JButton btnXuatExcelTK;
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JPanel pnlCenter;
    private javax.swing.JPanel pnlTop;
    private javax.swing.JTable tblTaiKhoan;
    private javax.swing.JTextField txtTimKiem;
    // End of variables declaration//GEN-END:variables
}
