package service;

import java.util.List;
import model.SanPham;

/**
 *
 * @author Nguyen Gia Quang
 */
public interface SanPhamService {
    
    public List<SanPham> getList();
    
    public int createOrUpdate(SanPham sanPham);
    
    public int delete(int maSanPham);
    
    public boolean checkMaThuongHieu(int maThuongHieu);
    
    public boolean checkMaLoai(int maLoai);
}
