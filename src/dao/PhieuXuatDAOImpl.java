package dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import model.PhieuXuat;

/**
 *
 * @author Admin
 */
public class PhieuXuatDAOImpl implements PhieuXuatDAO {
    
    private DatabaseConnection db;
    
    @Override
    public List<PhieuXuat> getList() {
        List<PhieuXuat> list = new ArrayList<>();
        String sql = "SELECT px.MaPhieuXuat, px.MaNhanVien, px.MaKhachHang, px.NgayXuat,\n" +
                        "		ctpx.MaSanPham, ctpx.SoLuongXuat, ctpx.ThanhTien\n" +
                        "FROM\n" +
                        "	PhieuXuat px\n" +
                        "JOIN\n" +
                        "	ChiTietPhieuXuat ctpx ON px.MaPhieuXuat = ctpx.MaPhieuXuat;";
        
        try {
            db = new DatabaseConnection();
            ResultSet rs = db.selectQuery(sql, new Object[]{});
            
            while(rs.next()) {
                PhieuXuat phieuXuat = new PhieuXuat();
                phieuXuat.setMaPhieuXuat(rs.getInt("MaPhieuXuat"));
                phieuXuat.setMaNhanVien(rs.getInt("MaNhanVien"));
                phieuXuat.setMaKhachHang(rs.getInt("MaKhachHang"));
                phieuXuat.setNgayXuat(rs.getDate("NgayXuat"));
                phieuXuat.setMaSanPham(rs.getInt("MaSanPham"));
                phieuXuat.setSoLuongXuat(rs.getInt("SoLuongXuat"));
                phieuXuat.setThanhTien(rs.getDouble("ThanhTien"));
                list.add(phieuXuat);
            }
            db.close();
            return list;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public int createOrUpdate(PhieuXuat phieuXuat) {
        try {
            db = new DatabaseConnection();
            String sql1 = "MERGE INTO PhieuXuat AS Target "
                    + "USING (VALUES (?, ?, ?, ?)) AS Source (MaPhieuXuat, MaNhanVien, MaKhachHang, NgayXuat) "
                    + "ON Target.MaPhieuXuat = Source.MaPhieuXuat "
                    + "WHEN MATCHED THEN "
                    + "    UPDATE SET MaNhanVien = Source.MaNhanVien, "
                    + "                MaKhachHang = Source.MaKhachHang, "
                    + "                NgayXuat = Source.NgayXuat "
                    + "WHEN NOT MATCHED THEN "
                    + "    INSERT (MaPhieuXuat, MaNhanVien, MaKhachHang, NgayXuat) "
                    + "    VALUES (Source.MaPhieuXuat, Source.MaNhanVien, Source.MaKhachHang, Source.NgayXuat);";

            Object[] params1 = new Object[]{
                phieuXuat.getMaPhieuXuat(),
                phieuXuat.getMaNhanVien(),
                phieuXuat.getMaKhachHang(),
                phieuXuat.getNgayXuat(),
            };

            //int rowsAffected1 = db.executeQuery(sql1, params1);
            
            String sql2 = "MERGE INTO ChiTietPhieuXuat AS Target "
                    + "USING (VALUES (?, ?, ?, ?)) AS Source (MaPhieuXuat, MaSanPham, SoLuongXuat, ThanhTien) "
                    + "ON Target.MaPhieuXuat = Source.MaPhieuXuat AND Target.MaSanPham = Source.MaSanPham "
                    + "WHEN MATCHED THEN "
                    + "    UPDATE SET SoLuongXuat = Source.SoLuongXuat, "
                    + "                ThanhTien = Source.ThanhTien "
                    + "WHEN NOT MATCHED THEN "
                    + "    INSERT (MaPhieuXuat, MaSanPham, SoLuongXuat, ThanhTien) "
                    + "    VALUES (Source.MaPhieuXuat, Source.MaSanPham, Source.SoLuongXuat, Source.ThanhTien);";
            
            Object[] params2 = new Object[]{
                phieuXuat.getMaPhieuXuat(),
                phieuXuat.getMaSanPham(),
                phieuXuat.getSoLuongXuat(),
                phieuXuat.getThanhTien(),
            };

            int rowsAffected2 = db.executeQuery(sql1, params1) + db.executeQuery(sql2, params2);
            db.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }

    @Override
    public int delete(int maPhieuXuat) {
        try {
        db = new DatabaseConnection();

        String sql1 = "DELETE FROM ChiTietPhieuXuat WHERE MaPhieuXuat = ?";
        Object[] params1 = new Object[]{maPhieuXuat};
        int rowsAffected1 = db.executeQuery(sql1, params1);

        String sql2 = "DELETE FROM PhieuXuat WHERE MaPhieuXuat = ?";
        Object[] params2 = new Object[]{maPhieuXuat};
        int rowsAffected2 = db.executeQuery(sql2, params2);

        db.close();
        return rowsAffected1 + rowsAffected2;
    } catch (SQLException e) {
        e.printStackTrace();
    }
    return 0;
    }

    @Override
    public boolean checkMaNhanVien(int maNhanVien) {
        try {
            db = new DatabaseConnection();
            String sql = "SELECT COUNT(*) AS Count FROM NhanVien WHERE MaNhanVien = ?";
            Object[] params = new Object[]{maNhanVien};
            ResultSet rs = db.selectQuery(sql, params);

            if (rs.next()) {
                int count = rs.getInt("Count");
                db.close();
                return count > 0;
            }

            db.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public boolean checkMaKhachHang(int maKhachHang) {
        try {
            db = new DatabaseConnection();
            String sql = "SELECT COUNT(*) AS Count FROM KhachHang WHERE MaKhachHang = ?";
            Object[] params = new Object[]{maKhachHang};
            ResultSet rs = db.selectQuery(sql, params);

            if (rs.next()) {
                int count = rs.getInt("Count");
                db.close();
                return count > 0;
            }

            db.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public boolean checkMaSanPham(int maSanPham) {
        try {
            db = new DatabaseConnection();
            String sql = "SELECT COUNT(*) AS Count FROM SanPham WHERE MaSanPham = ?";
            Object[] params = new Object[]{maSanPham};
            ResultSet rs = db.selectQuery(sql, params);

            if (rs.next()) {
                int count = rs.getInt("Count");
                db.close();
                return count > 0;
            }

            db.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
    
}
