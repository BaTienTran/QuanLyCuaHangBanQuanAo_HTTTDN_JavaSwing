
package DTO;

public class NhomQuyenDTO {
    private int manhomquyen;
    private String tennhomquyen;
    private int trangthai;
    private int luongcoban;

    public NhomQuyenDTO() {
    }

    public NhomQuyenDTO(String tennhomquyen) {
        this.tennhomquyen = tennhomquyen;
    }

    public NhomQuyenDTO(int manhomquyen, String tennhomquyen, int trangthai, int luongcoban) {
        this.manhomquyen = manhomquyen;
        this.tennhomquyen = tennhomquyen;
        this.trangthai = trangthai;
        this.luongcoban = luongcoban;
    }

    public int getLuongcoban() {
        return luongcoban;
    }

    public void setLuongcoban(int luongcoban) {
        this.luongcoban = luongcoban;
    }
    
    
    
    public NhomQuyenDTO(int manhomquyen, String tennhomquyen, int luongcoban) {
        this.manhomquyen = manhomquyen;
        this.tennhomquyen = tennhomquyen;
        this.luongcoban = luongcoban;
    }

    public NhomQuyenDTO(int manhomquyen, String tennhomquyen) {
        this.manhomquyen = manhomquyen;
        this.tennhomquyen = tennhomquyen;
    }

    public int getManhomquyen() {
        return manhomquyen;
    }

    public void setManhomquyen(int manhomquyen) {
        this.manhomquyen = manhomquyen;
    }

    public String getTennhomquyen() {
        return tennhomquyen;
    }

    public void setTennhomquyen(String tennhomquyen) {
        this.tennhomquyen = tennhomquyen;
    }

    public int getTrangthai() {
        return trangthai;
    }

    public void setTrangthai(int trangthai) {
        this.trangthai = trangthai;
    }
    
}
