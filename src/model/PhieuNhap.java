package model;

import java.util.Date;

/**
 *
 * @author Nguyen Gia Quang
 */
public class PhieuNhap {
    
    private int MaPhieuNhap;
    private int MaNhanvien;
    private int MaCungCap;
    private Date NgayNhap;
    
    private int MaSanPham;
    private int SoLuongNhap;
    private double DonGia;

    public int getMaPhieuNhap() {
        return MaPhieuNhap;
    }

    public void setMaPhieuNhap(int MaPhieuNhap) {
        this.MaPhieuNhap = MaPhieuNhap;
    }

    public int getMaNhanvien() {
        return MaNhanvien;
    }

    public void setMaNhanvien(int MaNhanvien) {
        this.MaNhanvien = MaNhanvien;
    }

    public int getMaCungCap() {
        return MaCungCap;
    }

    public void setMaCungCap(int MaCungCap) {
        this.MaCungCap = MaCungCap;
    }

    public Date getNgayNhap() {
        return NgayNhap;
    }

    public void setNgayNhap(Date NgayNhap) {
        this.NgayNhap = NgayNhap;
    }

    public int getMaSanPham() {
        return MaSanPham;
    }

    public void setMaSanPham(int MaSanPham) {
        this.MaSanPham = MaSanPham;
    }

    public int getSoLuongNhap() {
        return SoLuongNhap;
    }

    public void setSoLuongNhap(int SoLuongNhap) {
        this.SoLuongNhap = SoLuongNhap;
    }

    public double getDonGia() {
        return DonGia;
    }

    public void setDonGia(double DonGia) {
        this.DonGia = DonGia;
    }
    
    
}
