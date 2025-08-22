package dao;

import model.TaiKhoan;

/**
 *
 * @author Nguyen Gia Quang
 */
public interface TaiKhoanDAO {
    
    public TaiKhoan Login(String username, String password);
    
    public TaiKhoan Register(TaiKhoan taiKhoan);
}
