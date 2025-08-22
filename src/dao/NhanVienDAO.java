package dao;

import java.util.List;
import model.NhanVien;

/**
 *
 * @author Admin
 */
public interface NhanVienDAO {
    
    public List<NhanVien> getList();
    
    public int createOrUpdate(NhanVien nhanVien);
    
    public int delete(int maNhanVien);
}
