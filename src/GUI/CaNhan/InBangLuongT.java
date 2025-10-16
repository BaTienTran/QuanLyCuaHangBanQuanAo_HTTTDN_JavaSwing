package GUI.CaNhan;

import BUS.BangLuongBUS;
import BUS.NangLucBUS;
import BUS.NhanVienBUS;
import BUS.PhuCapBUS;
import GUI.Component.Export.*;
import DAO.ChiTietPhieuNhapDAO;
import DAO.ChiTietPhieuXuatDAO;
import DAO.KhachHangDAO;
import DAO.NhaCungCapDAO;
import DAO.NhanVienDAO;
import DAO.PhieuNhapDAO;
import DAO.PhieuXuatDAO;
import DAO.SanPhamDAO;
import DTO.BangLuongDTO;
import DTO.ChiTietPhieuNhapDTO;
import DTO.ChiTietPhieuXuatDTO;
import DTO.PhieuNhapDTO;
import DTO.PhieuXuatDTO;
import DTO.PhuCapDTO;
import DTO.SanPhamDTO;
import com.itextpdf.text.Chunk;
import java.awt.Desktop;
import java.awt.FileDialog;
import java.awt.Point;
import java.awt.Rectangle;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.Element;
import com.itextpdf.text.pdf.BaseFont;
import com.itextpdf.text.Font;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.Phrase;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;

public class InBangLuongT {

    DecimalFormat formatter = new DecimalFormat("###,###,###");
    SimpleDateFormat formatDate = new SimpleDateFormat("dd/MM/YYYY HH:mm");
    Document document = new Document();
    FileOutputStream file;
    JFrame jf = new JFrame();
    FileDialog fd = new FileDialog(jf, "Xuất pdf", FileDialog.SAVE);
    Font fontNormal10;
    Font fontBold15;
    Font fontBold25;
    Font fontBoldItalic15;


    public InBangLuongT() {
        try {
            fontNormal10 = new Font(BaseFont.createFont("lib/TimesNewRoman/SVN-Times New Roman.ttf", BaseFont.IDENTITY_H, BaseFont.EMBEDDED), 12, Font.NORMAL);
            fontBold25 = new Font(BaseFont.createFont("lib/TimesNewRoman/SVN-Times New Roman Bold.ttf", BaseFont.IDENTITY_H, BaseFont.EMBEDDED), 25, Font.NORMAL);
            fontBold15 = new Font(BaseFont.createFont("lib/TimesNewRoman/SVN-Times New Roman Bold.ttf", BaseFont.IDENTITY_H, BaseFont.EMBEDDED), 15, Font.NORMAL);
            fontBoldItalic15 = new Font(BaseFont.createFont("lib/TimesNewRoman/SVN-Times New Roman Bold Italic.ttf", BaseFont.IDENTITY_H, BaseFont.EMBEDDED), 15, Font.NORMAL);
        } catch (DocumentException | FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException ex) {
            Logger.getLogger(InBangLuongT.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public void chooseURL(String url) {
        try {
            document.close();
            document = new Document();
            file = new FileOutputStream(url);
            PdfWriter writer = PdfWriter.getInstance(document, file);
            document.open();
        } catch (FileNotFoundException ex) {
            JOptionPane.showMessageDialog(null, "Khong tim thay duong dan file " + url);
        } catch (DocumentException ex) {
            JOptionPane.showMessageDialog(null, "Khong goi duoc document !");
        }
    }

    public void setTitle(String title) {
        try {
            Paragraph pdfTitle = new Paragraph(new Phrase(title, fontBold25));
            pdfTitle.setAlignment(Element.ALIGN_CENTER);
            document.add(pdfTitle);
            document.add(Chunk.NEWLINE);
        } catch (DocumentException ex) {
            ex.printStackTrace();
        }
    }

    private String getFile(String name) {
        fd.pack();
        fd.setSize(800, 600);
        fd.validate();
        Rectangle rect = jf.getContentPane().getBounds();
        double width = fd.getBounds().getWidth();
        double height = fd.getBounds().getHeight();
        double x = rect.getCenterX() - (width / 2);
        double y = rect.getCenterY() - (height / 2);
        Point leftCorner = new Point();
        leftCorner.setLocation(x, y);
        fd.setLocation(leftCorner);
        fd.setFile(name);
        fd.setVisible(true);
        String url = fd.getDirectory() + fd.getFile();
        if (url.equals("null")) {
            return null;
        }
        return url;
    }

    private void openFile(String file) {
        try {
            File path = new File(file);
            Desktop.getDesktop().open(path);
        } catch (IOException e) {
            System.out.println(e);
        }
    }

    public static Chunk createWhiteSpace(int length) {
        StringBuilder builder = new StringBuilder();
        for (int i = 0; i < length; i++) {
            builder.append(" ");
        }
        return new Chunk(builder.toString());
    }

    public void bangLuongThang(int maBangLuong) {
        String url = "";
        try {
            fd.setTitle("In bảng lương tháng");
            fd.setLocationRelativeTo(null);
            url = getFile(maBangLuong + "");
            if (url.equals("nullnull")) {
                return;
            }
            url = url + ".pdf";
            file = new FileOutputStream(url);
            document = new Document();
            PdfWriter writer = PdfWriter.getInstance(document, file);
            document.open();

            Paragraph company = new Paragraph("Hệ thống quản lý cửa hàng bán quần áo", fontBold15);
            company.add(new Chunk(createWhiteSpace(15)));
            Date today = new Date(System.currentTimeMillis());
            company.add(new Chunk("Thời gian in bảng lương: " + formatDate.format(today), fontNormal10));
            company.setAlignment(Element.ALIGN_LEFT);
            document.add(company);
            // Thêm tên công ty vào file PDF
            document.add(Chunk.NEWLINE);
            
            BangLuongBUS bangLuongBUS = new BangLuongBUS();
            BangLuongDTO bangLuongDTO = bangLuongBUS.getBangLuongThang(maBangLuong);
            Paragraph header = new Paragraph("PHIẾU LƯƠNG THÁNG "+bangLuongDTO.getNgay(), fontBold25);
            header.setAlignment(Element.ALIGN_CENTER);
            document.add(header);
            
            document.add(new Paragraph("    "));
            
            NhanVienBUS nvbus = new NhanVienBUS();
            String ten = nvbus.selectByID(bangLuongDTO.getManv()).getHoten();
            Paragraph tennv = new Paragraph("Tên nhân viên: "+ten, fontNormal10);
            document.add(tennv);
            
            
            
            document.add(new Paragraph("    "));
            
            int luongchucvu = bangLuongDTO.getLuongchucvu();
            int songaydilam = bangLuongDTO.getSongaydilam();
            int songaynghiphep = bangLuongDTO.getSongaynghiphep();
            long tongA = luongchucvu * (songaydilam + songaynghiphep);
                  
//            document.add(new Paragraph("            (1) Lương chức vụ:          "+luongchucvu, fontNormal10));
//            document.add(new Paragraph("            (2a) Số ngày đi làm:        "+songaydilam, fontNormal10));
//            document.add(new Paragraph("            (2b) Số ngày nghỉ phép:  "+songaynghiphep, fontNormal10));

            PdfPTable tablea = new PdfPTable(2);
            tablea.setWidths(new float[]{4, 1}); // Cột trái 80%, phải 20%
            tablea.setWidthPercentage(100); // Chiếm toàn dòng

            // Format tiền Việt Nam
            NumberFormat vndFormat = NumberFormat.getCurrencyInstance(new Locale("vi", "VN"));

            // Dòng tổng phụ cấp
            Paragraph aLabel = new Paragraph("A. Lương cơ bản = (1) * (2a + 2b) = "+vndFormat.format(tongA), fontNormal10);
            document.add(aLabel);  
            document.add(new Paragraph("    "));

            // Thêm từng dòng vào bảng
            tablea.addCell(new Phrase("    (1) Lương chức vụ:", fontNormal10));
            tablea.addCell(new Phrase(vndFormat.format(luongchucvu), fontNormal10));

            tablea.addCell(new Phrase("    (2a) Số ngày đi làm:", fontNormal10));
            tablea.addCell(new Phrase(vndFormat.format(songaydilam), fontNormal10));

            tablea.addCell(new Phrase("    (2b) Số ngày nghỉ phép:", fontNormal10));
            tablea.addCell(new Phrase(vndFormat.format(songaynghiphep), fontNormal10));

            // Thêm bảng vào tài liệu
            document.add(tablea);
            document.add(new Paragraph("    "));

            // Phần B
            PhuCapBUS pcbus = new PhuCapBUS();
            PhuCapDTO pcdto = pcbus.getPhuCap(maBangLuong);
            int pc3 = pcdto.getAntrua();
            int pc4 = pcdto.getDilai();
            int pc5 = pcdto.getBaohiem();
            int pc6 = pcdto.getConnho();
            int pc7 = pcdto.getKhac();
            long tongB = pc3+pc4+pc5+pc6+pc7;

            PdfPTable tableb = new PdfPTable(2);
            tableb.setWidths(new float[]{4, 1}); // Cột trái 80%, phải 20%
            tableb.setWidthPercentage(100); // Chiếm toàn dòng


            // Dòng tổng phụ cấp
            Paragraph bLabel = new Paragraph("B. Phụ cấp = (3) + (4) + (5) + (6) + (7) = " + vndFormat.format(tongB), fontNormal10);
            document.add(bLabel);
            document.add(new Paragraph("    "));

            // Thêm từng dòng vào bảng
            tableb.addCell(new Phrase("    (3) Ăn trưa:", fontNormal10));
            tableb.addCell(new Phrase(vndFormat.format(pc3), fontNormal10));

            tableb.addCell(new Phrase("    (4) Đi lại:", fontNormal10));
            tableb.addCell(new Phrase(vndFormat.format(pc4), fontNormal10));

            tableb.addCell(new Phrase("    (5) Bảo hiểm:", fontNormal10));
            tableb.addCell(new Phrase(vndFormat.format(pc5), fontNormal10));

            tableb.addCell(new Phrase("    (6) Con nhỏ:", fontNormal10));
            tableb.addCell(new Phrase(vndFormat.format(pc6), fontNormal10));

            tableb.addCell(new Phrase("    (7) Khác:", fontNormal10));
            tableb.addCell(new Phrase(vndFormat.format(pc7), fontNormal10));

            // Thêm bảng vào tài liệu
            document.add(tableb);
            document.add(new Paragraph("    "));

            // Phần C
            PdfPTable tablec = new PdfPTable(2);
            tablec.setWidths(new float[]{4, 1}); // Cột trái 80%, phải 20%
            tablec.setWidthPercentage(100); // Chiếm toàn dòng
            
            NangLucBUS nlbus = new NangLucBUS();
            int diem = nlbus.getDiemNangLuc(maBangLuong);
            float diemChia100 = (float) diem/100;
            float tongCTinh = tongA * (1 + diemChia100);
            int tongC = (int) tongCTinh;
            Paragraph cLabel = new Paragraph("C. Năng lực = A * (1 + (8)/100) = "+vndFormat.format(tongC), fontNormal10);
            document.add(cLabel);
            document.add(new Paragraph("    "));
            //document.add(new Paragraph("            (8) Điểm năng lực:  "+diem, fontNormal10));
            tablec.addCell(new Phrase("    (8) Điểm năng lực:", fontNormal10));
            tablec.addCell(new Phrase(vndFormat.format(diem), fontNormal10));
            document.add(tablec);
            document.add(new Paragraph("    "));

            // Phần D
            PdfPTable tabled = new PdfPTable(2);
            tabled.setWidths(new float[]{4, 1}); // Cột trái 80%, phải 20%
            tabled.setWidthPercentage(100); // Chiếm toàn dòng
            int nghikhongphep = bangLuongDTO.getNghikhongphep();
            int ditrevesom = bangLuongDTO.getDitrevesom();
            long tongD = nghikhongphep*50000 + ditrevesom*10000;
            Paragraph dLabel = new Paragraph("D. Vị phạm = 50.000 * (9) + 10.000 * (10) = "+vndFormat.format(tongD), fontNormal10);
            document.add(dLabel);
            document.add(new Paragraph("    "));
            //document.add(new Paragraph("            (9) Nghi không phép:    "+nghikhongphep, fontNormal10));
            //document.add(new Paragraph("            (10) Đi trễ về sớm:         "+ditrevesom, fontNormal10));

            tabled.addCell(new Phrase("    (9) Nghi không phép:", fontNormal10));
            tabled.addCell(new Phrase(vndFormat.format(nghikhongphep), fontNormal10));

            tabled.addCell(new Phrase("    (10) Đi trễ về sớm:", fontNormal10));
            tabled.addCell(new Phrase(vndFormat.format(ditrevesom), fontNormal10));
            tabled.addCell(new Phrase(vndFormat.format(diem), fontNormal10));
            document.add(tabled);
            document.add(new Paragraph("    "));
            

            // Tổng thuclinh
            long tongtl = tongA + tongB + tongC - tongD;
            Paragraph totalLabel = new Paragraph("  Tổng thực lĩnh = A + B + C - D = "+vndFormat.format(tongtl), fontBold15);
            document.add(totalLabel);


            document.close();
            writer.close();
            openFile(url);

        } catch (DocumentException | FileNotFoundException ex) {
            JOptionPane.showMessageDialog(null, "Lỗi khi ghi file " + url);
        }

    }

}
