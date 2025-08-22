package dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import model.NhanVien;

/**
 *
 * @author Admin
 */
public class NhanVienDAOImpl implements NhanVienDAO {

    private DatabaseConnection db;
    
    @Override
    public List<NhanVien> getList() {
        List<NhanVien> list = new ArrayList<>();
        String sql = "SELECT * FROM NhanVien";
        
        try {
            db = new DatabaseConnection();
            ResultSet rs = db.selectQuery(sql, new Object[]{});
            
            while(rs.next()) {
                NhanVien nhanVien = new NhanVien();
                nhanVien.setMaNhanVien(rs.getInt("MaNhanVien"));
                nhanVien.setTenNhanVien(rs.getString("TenNhanVien"));
                nhanVien.setNgaySinh(rs.getDate("NgaySinh"));
                nhanVien.setGioiTinh(rs.getString("GioiTinh"));
                nhanVien.setDienThoai(rs.getString("DienThoai"));
                nhanVien.setEmail(rs.getString("Email"));
                nhanVien.setDiaChi(rs.getString("DiaChi"));
                nhanVien.setNgayLam(rs.getDate("NgayLam"));
                list.add(nhanVien);
            }
            db.close();
            return list;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public int createOrUpdate(NhanVien nhanVien) {
        try {
            db = new DatabaseConnection();
            String sql = "MERGE INTO NhanVien AS Target "
                   + "USING (VALUES (?, ?, ?, ?, ?, ?, ?, ?)) AS Source (MaNhanVien, TenNhanVien, NgaySinh, GioiTinh, DienThoai, Email, DiaChi, NgayLam) "
                   + "ON Target.MaNhanVien = Source.MaNhanVien "
                   + "WHEN MATCHED THEN "
                   + "    UPDATE SET TenNhanVien = Source.TenNhanVien, "
                   + "                NgaySinh = Source.NgaySinh, "
                   + "                GioiTinh = Source.GioiTinh, "
                   + "                DienThoai = Source.DienThoai, "
                   + "                Email = Source.Email, "
                   + "                DiaChi = Source.DiaChi, "
                   + "                NgayLam = Source.NgayLam "
                   + "WHEN NOT MATCHED THEN "
                   + "    INSERT (MaNhanVien, TenNhanVien, NgaySinh, GioiTinh, DienThoai, Email, DiaChi, NgayLam) "
                   + "    VALUES (Source.MaNhanVien, Source.TenNhanVien, Source.NgaySinh, Source.GioiTinh, Source.DienThoai, Source.Email, Source.DiaChi, Source.NgayLam);";

            Object[] params = new Object[]{
                nhanVien.getMaNhanVien(),
                nhanVien.getTenNhanVien(),
                nhanVien.getNgaySinh(),
                nhanVien.getGioiTinh(),
                nhanVien.getDienThoai(),
                nhanVien.getEmail(),
                nhanVien.getDiaChi(),
                nhanVien.getNgayLam()
            };

            int rowsAffected1 = db.executeQuery(sql, params);
            
            db.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }

    @Override
    public int delete(int maNhanVien) {
        try {
        db = new DatabaseConnection();

        String sql1 = "DELETE FROM NhanVien WHERE MaNhanVien = ?";
        Object[] params1 = new Object[]{maNhanVien};
        int rowsAffected1 = db.executeQuery(sql1, params1);

        db.close();
        return rowsAffected1;
    } catch (SQLException e) {
        e.printStackTrace();
    }
    return 0;
    }
       
}
