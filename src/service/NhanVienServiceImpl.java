package service;

import dao.NhanVienDAO;
import dao.NhanVienDAOImpl;
import java.util.List;
import model.NhanVien;

/**
 *
 * @author Admin
 */
public class NhanVienServiceImpl implements NhanVienService {
    
    private NhanVienDAO nhanVienDAO = null;

    public NhanVienServiceImpl() {
        this.nhanVienDAO = new NhanVienDAOImpl();
    }

    @Override
    public List<NhanVien> getList() {
        return nhanVienDAO.getList();
    }

    @Override
    public int createOrUpdate(NhanVien nhanVien) {
        return nhanVienDAO.createOrUpdate(nhanVien);
    }

    @Override
    public int detele(int maNhanVien) {
        return nhanVienDAO.delete(maNhanVien);
    }
 
}
