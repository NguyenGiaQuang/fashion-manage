package dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import model.KhachHang;

/**
 *
 * @author Admin
 */
public class KhachHangDAOImpl implements KhachHangDAO {
    
    private DatabaseConnection db;
    
    @Override
    public List<KhachHang> getList() {
        List<KhachHang> list = new ArrayList<>();
        String sql = "SELECT * FROM KhachHang";
        
        try {
            db = new DatabaseConnection();
            ResultSet rs = db.selectQuery(sql, new Object[]{});
            
            while(rs.next()) {
                KhachHang khachHang = new KhachHang();
                khachHang.setMaKhachHang(rs.getInt("MaKhachHang"));
                khachHang.setTenKhachHang(rs.getString("TenKhachHang"));
                khachHang.setNgaySinh(rs.getDate("NgaySinh"));
                khachHang.setGioiTinh(rs.getString("GioiTinh"));
                khachHang.setDienThoai(rs.getString("DienThoai"));
                khachHang.setEmail(rs.getString("Email"));
                khachHang.setDiaChi(rs.getString("DiaChi"));
                list.add(khachHang);
            }
            db.close();
            return list;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public int createOrUpdate(KhachHang khachHang) {
        try {
            db = new DatabaseConnection();
            String sql = "MERGE INTO KhachHang AS Target "
                   + "USING (VALUES (?, ?, ?, ?, ?, ?, ?)) AS Source (MaKhachHang, TenKhachHang, NgaySinh, GioiTinh, DienThoai, Email, DiaChi) "
                   + "ON Target.MaKhachHang = Source.MaKhachHang "
                   + "WHEN MATCHED THEN "
                   + "    UPDATE SET TenKhachHang = Source.TenKhachHang, "
                   + "                NgaySinh = Source.NgaySinh, "
                   + "                GioiTinh = Source.GioiTinh, "
                   + "                DienThoai = Source.DienThoai, "
                   + "                Email = Source.Email, "
                   + "                DiaChi = Source.DiaChi "
                   + "WHEN NOT MATCHED THEN "
                   + "    INSERT (MaKhachHang, TenKhachHang, NgaySinh, GioiTinh, DienThoai, Email, DiaChi) "
                   + "    VALUES (Source.MaKhachHang, Source.TenKhachHang, Source.NgaySinh, Source.GioiTinh, Source.DienThoai, Source.Email, Source.DiaChi);";

            Object[] params = new Object[]{
                khachHang.getMaKhachHang(),
                khachHang.getTenKhachHang(),
                khachHang.getNgaySinh(),
                khachHang.getGioiTinh(),
                khachHang.getDienThoai(),
                khachHang.getEmail(),
                khachHang.getDiaChi(),
            };

            int rowsAffected1 = db.executeQuery(sql, params);
            
            db.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }

    @Override
    public int delete(int maKhachHang) {
        try {
        db = new DatabaseConnection();

        String sql1 = "DELETE FROM KhachHang WHERE MaKhachHang = ?";
        Object[] params1 = new Object[]{maKhachHang};
        int rowsAffected1 = db.executeQuery(sql1, params1);

        db.close();
        return rowsAffected1;
    } catch (SQLException e) {
        e.printStackTrace();
    }
    return 0;
    }
    
}
