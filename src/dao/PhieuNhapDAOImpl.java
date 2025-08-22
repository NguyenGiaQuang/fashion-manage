package dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import model.PhieuNhap;

/**
 *
 * @author Admin
 */
public class PhieuNhapDAOImpl implements PhieuNhapDAO {
    
    private DatabaseConnection db;

    @Override
    public List<PhieuNhap> getlist() {
        List<PhieuNhap> list = new ArrayList<>();
        String sql = "SELECT pn.MaPhieuNhap, pn.MaNhanVien, pn.MaCungCap, pn.NgayNhap, \n" +
                     "	     ctpn.MaSanPham, ctpn.SoLuongNhap, ctpn.DonGia\n" +
                     "FROM \n" +
                     "    PhieuNhap pn\n" +
                     "JOIN \n" +
                     "    ChiTietPhieuNhap ctpn ON pn.MaPhieuNhap = ctpn.MaPhieuNhap;";
        
        try {
            db = new DatabaseConnection();
            ResultSet rs = db.selectQuery(sql, new Object[]{});
            
            while(rs.next()) {
                PhieuNhap phieuNhap = new PhieuNhap();
                phieuNhap.setMaPhieuNhap(rs.getInt("MaPhieuNhap"));
                phieuNhap.setMaNhanvien(rs.getInt("MaNhanVien"));
                phieuNhap.setMaCungCap(rs.getInt("MaCungCap"));
                phieuNhap.setNgayNhap(rs.getDate("NgayNhap"));
                phieuNhap.setMaSanPham(rs.getInt("MaSanPham"));
                phieuNhap.setSoLuongNhap(rs.getInt("SoLuongNhap"));
                phieuNhap.setDonGia(rs.getDouble("DonGia"));
                list.add(phieuNhap);                
            }
            
            db.close();
            return list;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public int createOrUpdate(PhieuNhap phieuNhap) {
        try {
            db = new DatabaseConnection();
            String sql1 = "MERGE INTO PhieuNhap AS Target "
                    + "USING (VALUES (?, ?, ?, ?)) AS Source (MaPhieuNhap, MaNhanVien, MaCungCap, NgayNhap) "
                    + "ON Target.MaPhieuNhap = Source.MaPhieuNhap "
                    + "WHEN MATCHED THEN "
                    + "    UPDATE SET MaNhanVien = Source.MaNhanVien, "
                    + "                MaCungCap = Source.MaCungCap, "
                    + "                NgayNhap = Source.NgayNhap "
                    + "WHEN NOT MATCHED THEN "
                    + "    INSERT (MaPhieuNhap, MaNhanVien, MaCungCap, NgayNhap) "
                    + "    VALUES (Source.MaPhieuNhap, Source.MaNhanVien, Source.MaCungCap, Source.NgayNhap);";

            Object[] params1 = new Object[]{
                phieuNhap.getMaPhieuNhap(),
                phieuNhap.getMaNhanvien(),
                phieuNhap.getMaCungCap(),
                phieuNhap.getNgayNhap(),
            };

            //int rowsAffected1 = db.executeQuery(sql1, params1);
            
            String sql2 = "MERGE INTO ChiTietPhieuNhap AS Target "
                    + "USING (VALUES (?, ?, ?, ?)) AS Source (MaPhieuNhap, MaSanPham, SoLuongNhap, DonGia) "
                    + "ON Target.MaPhieuNhap = Source.MaPhieuNhap AND Target.MaSanPham = Source.MaSanPham "
                    + "WHEN MATCHED THEN "
                    + "    UPDATE SET SoLuongNhap = Source.SoLuongNhap, "
                    + "                DonGia = Source.DonGia "
                    + "WHEN NOT MATCHED THEN "
                    + "    INSERT (MaPhieuNhap, MaSanPham, SoLuongNhap, DonGia) "
                    + "    VALUES (Source.MaPhieuNhap, Source.MaSanPham, Source.SoLuongNhap, Source.DonGia);";
            
            Object[] params2 = new Object[]{
                phieuNhap.getMaPhieuNhap(),
                phieuNhap.getMaSanPham(),
                phieuNhap.getSoLuongNhap(),
                phieuNhap.getDonGia(),
            };

            int rowsAffected2 = db.executeQuery(sql1, params1) + db.executeQuery(sql2, params2);
            db.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }

    @Override
    public int delete(int maPhieuNhap) {
        try {
        db = new DatabaseConnection();

        String sql1 = "DELETE FROM ChiTietPhieuNhap WHERE MaPhieuNhap = ?";
        Object[] params1 = new Object[]{maPhieuNhap};
        int rowsAffected1 = db.executeQuery(sql1, params1);

        String sql2 = "DELETE FROM PhieuNhap WHERE MaPhieuNhap = ?";
        Object[] params2 = new Object[]{maPhieuNhap};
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
    public boolean checkMaCungCap(int maCungCap) {
        try {
            db = new DatabaseConnection();
            String sql = "SELECT COUNT(*) AS Count FROM NhaCungCap WHERE MaCungCap = ?";
            Object[] params = new Object[]{maCungCap};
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
