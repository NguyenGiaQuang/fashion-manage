package service;

import dao.PhieuXuatDAO;
import dao.PhieuXuatDAOImpl;
import java.util.List;
import model.PhieuXuat;

/**
 *
 * @author Admin
 */
public class PhieuXuatServiceImpl implements PhieuXuatService {
    
    private PhieuXuatDAO phieuXuatDAO = null;

    public PhieuXuatServiceImpl() {
        this.phieuXuatDAO = new PhieuXuatDAOImpl();
    }

    @Override
    public List<PhieuXuat> getList() {
        return phieuXuatDAO.getList();
    }

    @Override
    public int createOrUpdate(PhieuXuat phieuXuat) {
        return phieuXuatDAO.createOrUpdate(phieuXuat);
    }

    @Override
    public int delete(int maPhieuXuat) {
        return phieuXuatDAO.delete(maPhieuXuat);
    }

    @Override
    public boolean checkMaNhanVien(int maNhanVien) {
        return phieuXuatDAO.checkMaNhanVien(maNhanVien);
    }

    @Override
    public boolean checkMaKhachHang(int maKhachHang) {
        return phieuXuatDAO.checkMaKhachHang(maKhachHang);
    }

    @Override
    public boolean checkMaSanPham(int maSanPham) {
        return phieuXuatDAO.checkMaSanPham(maSanPham);
    }
    
}
