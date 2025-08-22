package dao;

import java.util.List;
import model.KhachHang;

/**
 *
 * @author Admin
 */
public interface KhachHangDAO {
    
    public List<KhachHang> getList();
    
    public int createOrUpdate(KhachHang khachHang);
    
    public int delete(int maKhachHang);
}
