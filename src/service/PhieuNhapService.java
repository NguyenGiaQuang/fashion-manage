package service;

import java.util.List;
import model.PhieuNhap;

/**
 *
 * @author Admin
 */
public interface PhieuNhapService {
    
    public List<PhieuNhap> getList();
    
    public int createOrUpdate(PhieuNhap phieuNhap);
    
    public int delete(int maPhieuNhap);
    
    public boolean checkMaNhanVien(int maNhanVien);
    
    public boolean checkMaCungCap(int maCungCap);
    
    public boolean checkMaSanPham(int maSanPham);
}
