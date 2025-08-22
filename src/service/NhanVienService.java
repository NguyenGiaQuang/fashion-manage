package service;

import java.util.List;
import model.NhanVien;

/**
 *
 * @author Admin
 */
public interface NhanVienService {
    
    public List<NhanVien> getList();
    
    public int createOrUpdate(NhanVien nhanVien);
    
    public int detele(int maNhanVien);
}
