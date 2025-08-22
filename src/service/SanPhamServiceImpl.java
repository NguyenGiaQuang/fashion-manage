package service;

import dao.SanPhamDAO;
import dao.SanPhamDAOImpl;
import java.util.List;
import model.SanPham;

/**
 *
 * @author Nguyen Gia Quang
 */
public class SanPhamServiceImpl implements SanPhamService {
    
    private SanPhamDAO sanPhamDAO = null;
    
    public SanPhamServiceImpl() {
        this.sanPhamDAO = new SanPhamDAOImpl();
    }

    @Override
    public List<SanPham> getList() {
        return sanPhamDAO.getList();
    }

    @Override
    public int createOrUpdate(SanPham sanPham) {
        return sanPhamDAO.createOrUpdate(sanPham);
    }

    @Override
    public int delete(int maSanPham) {
        return sanPhamDAO.delete(maSanPham);
    }

    @Override
    public boolean checkMaThuongHieu(int maThuongHieu) {
        return sanPhamDAO.checkMaThuongHieu(maThuongHieu);
    }

    @Override
    public boolean checkMaLoai(int maLoai) {
        return sanPhamDAO.checkMaLoai(maLoai);
    }
     
}