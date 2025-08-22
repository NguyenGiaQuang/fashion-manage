package service;

import model.TaiKhoan;

/**
 *
 * @author Nguyen Gia Quang
 */
public interface TaiKhoanService {
    
    public TaiKhoan Login(String username, String password);
    
    public TaiKhoan Register(TaiKhoan taiKhoan);
}
