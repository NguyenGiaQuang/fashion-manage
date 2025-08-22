package service;

import dao.TaiKhoanDAO;
import dao.TaiKhoanDAOImpl;
import model.TaiKhoan;

/**
 *
 * @author Nguyen Gia Quang
 */
public class TaiKhoanServiceImpl implements TaiKhoanService{
    
    private TaiKhoanDAO taiKhoanDAO = null;

    public TaiKhoanServiceImpl() {
        this.taiKhoanDAO = new TaiKhoanDAOImpl();
    }
    
    @Override
    public TaiKhoan Login(String username, String password) {
        return taiKhoanDAO.Login(username, password);
    }

    @Override
    public TaiKhoan Register(TaiKhoan taiKhoan) {
        return taiKhoanDAO.Register(taiKhoan);
    }
    
}
