package service;

import java.util.List;
import model.PhieuXuat;

/**
 *
 * @author Admin
 */
public interface PhieuXuatService {
    
    public List<PhieuXuat> getList();
    
    public int createOrUpdate(PhieuXuat phieuXuat);
    
    public int delete(int maPhieuXuat);
    
    public boolean checkMaNhanVien(int maNhanVien);
    
    public boolean checkMaKhachHang(int maKhachHang);
    
    public boolean checkMaSanPham(int maSanPham);
}
