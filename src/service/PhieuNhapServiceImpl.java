package service;

import dao.PhieuNhapDAO;
import dao.PhieuNhapDAOImpl;
import java.util.List;
import model.PhieuNhap;

/**
 *
 * @author Admin
 */
public class PhieuNhapServiceImpl implements PhieuNhapService{
    
    private PhieuNhapDAO phieuNhapDAO = null;

    public PhieuNhapServiceImpl() {
        this.phieuNhapDAO = new PhieuNhapDAOImpl();
    }
    
    @Override
    public List<PhieuNhap> getList() {
        return phieuNhapDAO.getlist();
    }

    @Override
    public int createOrUpdate(PhieuNhap phieuNhap) {
        return phieuNhapDAO.createOrUpdate(phieuNhap);
    }

    @Override
    public int delete(int maPhieuNhap) {
        return phieuNhapDAO.delete(maPhieuNhap);
    }

    @Override
    public boolean checkMaNhanVien(int maNhanVien) {
        return phieuNhapDAO.checkMaNhanVien(maNhanVien);
    }

    @Override
    public boolean checkMaCungCap(int maCungCap) {
        return phieuNhapDAO.checkMaCungCap(maCungCap);
    }

    @Override
    public boolean checkMaSanPham(int maSanPham) {
        return phieuNhapDAO.checkMaSanPham(maSanPham);
    }
    
}