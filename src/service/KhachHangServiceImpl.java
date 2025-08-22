package service;

import dao.KhachHangDAO;
import dao.KhachHangDAOImpl;
import java.util.List;
import model.KhachHang;

/**
 *
 * @author Admin
 */
public class KhachHangServiceImpl implements KhachHangService {
    
    private KhachHangDAO khachHangDAO = null;

    public KhachHangServiceImpl() {
        this.khachHangDAO = new KhachHangDAOImpl();
    }
    
    @Override
    public List<KhachHang> getList() {
        return khachHangDAO.getList();
    }

    @Override
    public int createOrUpdate(KhachHang khachHang) {
        return khachHangDAO.createOrUpdate(khachHang);
    }

    @Override
    public int delete(int maKhachHang) {
        return khachHangDAO.delete(maKhachHang);
    }
    
}
