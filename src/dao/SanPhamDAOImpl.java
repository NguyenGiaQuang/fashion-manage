package dao;

import model.SanPham;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class SanPhamDAOImpl implements SanPhamDAO {

    private DatabaseConnection db;

    @Override
    public List<SanPham> getList() {
        List<SanPham> list = new ArrayList<>();
        String sql = "SELECT sp.*, cts.KichCo, cts.MauSac, cts. ChatLieu FROM SanPham sp\n"
                + "LEFT JOIN ChiTietSanPham cts ON sp.MaSanPham = cts.MaSanPham";

        try {
            db = new DatabaseConnection();
            ResultSet rs = db.selectQuery(sql, new Object[]{});

            while (rs.next()) {
                SanPham sanPham = new SanPham();
                sanPham.setMaSanPham(rs.getInt("MaSanPham"));
                sanPham.setTenSanPham(rs.getString("TenSanPham"));
                sanPham.setMaThuongHieu(rs.getInt("MaThuongHieu"));
                sanPham.setMaLoai(rs.getInt("MaLoai"));
                sanPham.setGia(rs.getDouble("Gia"));
                sanPham.setSoLuong(rs.getInt("SoLuong"));
                sanPham.setKichCo(rs.getString("KichCo"));
                sanPham.setMauSac(rs.getString("MauSac"));
                sanPham.setChatLieu(rs.getString("ChatLieu"));
                list.add(sanPham);
            }

            db.close();
            return list;
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    @Override
    public int createOrUpdate(SanPham sanPham) {
        try {
            db = new DatabaseConnection();
            String sql1 = "MERGE INTO SanPham AS Target "
                    + "USING (VALUES (?, ?, ?, ?, ?, ?)) AS Source (MaSanPham, TenSanPham, MaThuongHieu, MaLoai, Gia, SoLuong) "
                    + "ON Target.MaSanPham = Source.MaSanPham "
                    + "WHEN MATCHED THEN "
                    + "    UPDATE SET TenSanPham = Source.TenSanPham, "
                    + "                MaThuongHieu = Source.MaThuongHieu, "
                    + "                MaLoai = Source.MaLoai, "
                    + "                Gia = Source.Gia, "
                    + "                SoLuong = Source.SoLuong "
                    + "WHEN NOT MATCHED THEN "
                    + "    INSERT (MaSanPham, TenSanPham, MaThuongHieu, MaLoai, Gia, SoLuong) "
                    + "    VALUES (Source.MaSanPham, Source.TenSanPham, Source.MaThuongHieu, Source.MaLoai, Source.Gia, Source.SoLuong);";

            Object[] params1 = new Object[]{
                sanPham.getMaSanPham(),
                sanPham.getTenSanPham(),
                sanPham.getMaThuongHieu(),
                sanPham.getMaLoai(),
                sanPham.getGia(),
                sanPham.getSoLuong()
            };

            //int rowsAffected1 = db.executeQuery(sql1, params1);
            String sql2 = "MERGE INTO ChiTietSanPham AS Target\n"
                    + "USING (VALUES (?, ?, ?, ?)) AS Source (MaSanPham, KichCo, MauSac, ChatLieu)\n"
                    + "ON Target.MaSanPham = Source.MaSanPham\n"
                    + "WHEN MATCHED THEN\n"
                    + "    UPDATE SET \n"
                    + "        KichCo = Source.KichCo, \n"
                    + "        MauSac = Source.MauSac, \n"
                    + "        ChatLieu = Source.ChatLieu\n"
                    + "WHEN NOT MATCHED THEN\n"
                    + "    INSERT (MaSanPham, KichCo, MauSac, ChatLieu)\n"
                    + "    VALUES (Source.MaSanPham, Source.KichCo, Source.MauSac, Source.ChatLieu);";

            Object[] params2 = new Object[]{
                sanPham.getMaSanPham(),
                sanPham.getKichCo(),
                sanPham.getMauSac(),
                sanPham.getChatLieu(),};

            int rowsAffected2 = db.executeQuery(sql1, params1) + db.executeQuery(sql2, params2);
            db.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }

    @Override
    public int delete(int maSanPham) {
        try {
            db = new DatabaseConnection();

            String sql1 = "DELETE FROM ChiTietSanPham WHERE MaSanPham = ?";
            Object[] params1 = new Object[]{maSanPham};
            int rowsAffected1 = db.executeQuery(sql1, params1);

            String sql2 = "DELETE FROM SanPham WHERE MaSanPham = ?";
            Object[] params2 = new Object[]{maSanPham};
            int rowsAffected2 = db.executeQuery(sql2, params2);

            db.close();
            return rowsAffected1 + rowsAffected2;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }

    @Override
    public boolean checkMaThuongHieu(int maThuongHieu) {
        try {
            db = new DatabaseConnection();
            String sql = "SELECT COUNT(*) AS Count FROM ThuongHieu WHERE MaThuongHieu = ?";
            Object[] params = new Object[]{maThuongHieu};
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
    public boolean checkMaLoai(int maLoai) {
        try {
            db = new DatabaseConnection();
            String sql = "SELECT COUNT(*) AS Count FROM LoaiSanPham WHERE MaLoai = ?";
            Object[] params = new Object[]{maLoai};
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
