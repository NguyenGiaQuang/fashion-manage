package model;

/**
 *
 * @author Nguyen Gia Quang
 */
public class SanPham {
    
    private int MaSanPham;
    private String TenSanPham;
    private int MaThuongHieu;
    private int MaLoai;
    private double Gia;
    private int SoLuong;
    
    private String KichCo;
    private String MauSac;
    private String ChatLieu;

    public int getMaSanPham() {
        return MaSanPham;
    }

    public void setMaSanPham(int MaSanPham) {
        this.MaSanPham = MaSanPham;
    }

    public String getTenSanPham() {
        return TenSanPham;
    }

    public void setTenSanPham(String TenSanPham) {
        this.TenSanPham = TenSanPham;
    }

    public int getMaThuongHieu() {
        return MaThuongHieu;
    }

    public void setMaThuongHieu(int MaThuongHieu) {
        this.MaThuongHieu = MaThuongHieu;
    }

    public int getMaLoai() {
        return MaLoai;
    }

    public void setMaLoai(int MaLoai) {
        this.MaLoai = MaLoai;
    }

    public double getGia() {
        return Gia;
    }

    public void setGia(double Gia) {
        this.Gia = Gia;
    }

    public int getSoLuong() {
        return SoLuong;
    }

    public void setSoLuong(int SoLuong) {
        this.SoLuong = SoLuong;
    }

    public String getKichCo() {
        return KichCo;
    }

    public void setKichCo(String KichCo) {
        this.KichCo = KichCo;
    }

    public String getMauSac() {
        return MauSac;
    }

    public void setMauSac(String MauSac) {
        this.MauSac = MauSac;
    }

    public String getChatLieu() {
        return ChatLieu;
    }

    public void setChatLieu(String ChatLieu) {
        this.ChatLieu = ChatLieu;
    }
    
    @Override
    public String toString() {
        return MaSanPham + " - " + TenSanPham;
    }
    
    
}
