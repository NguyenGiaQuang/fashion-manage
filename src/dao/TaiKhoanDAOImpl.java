package dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import model.TaiKhoan;

/**
 *
 * @author Nguyen Gia Quang
 */
public class TaiKhoanDAOImpl implements TaiKhoanDAO {

    private DatabaseConnection db;

    @Override
    public TaiKhoan Login(String username, String password) {
        TaiKhoan taiKhoan = null;
        String sql = "SELECT * FROM TaiKhoan WHERE username LIKE ? AND password LIKE ?";

        try {
            db = new DatabaseConnection();
            ResultSet rs = db.selectQuery(sql, new Object[]{username, password});
            if (rs.next()) {
                taiKhoan = new TaiKhoan();
                taiKhoan.setId(rs.getInt("id"));
                taiKhoan.setUsername(rs.getString("username"));
                taiKhoan.setPassword(rs.getString("password"));
                taiKhoan.setRole(rs.getString("role"));
            }
            db.close();
            return taiKhoan;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public TaiKhoan Register(TaiKhoan taiKhoan) {
        String checkSql = "SELECT * FROM TaiKhoan WHERE username = ?";
        String insertSql = "INSERT INTO TaiKhoan (username, password, role) VALUES (?, ?, ?)";
        String getInsertedSql = "SELECT * FROM TaiKhoan WHERE username = ?";

        try {
            db = new DatabaseConnection();

            ResultSet rs = db.selectQuery(checkSql, new Object[]{taiKhoan.getUsername()});
            if (rs.next()) {
                return null;
            }

            int rowsAffected = db.executeQuery(insertSql, new Object[]{
                taiKhoan.getUsername(),
                taiKhoan.getPassword(),
                taiKhoan.getRole() != null ? taiKhoan.getRole() : "customer"
            });

            if (rowsAffected > 0) {
                ResultSet rsInserted = db.selectQuery(getInsertedSql, new Object[]{taiKhoan.getUsername()});
                if (rsInserted.next()) {
                    TaiKhoan registeredTaiKhoan = new TaiKhoan();
                    registeredTaiKhoan.setId(rsInserted.getInt("id"));
                    registeredTaiKhoan.setUsername(rsInserted.getString("username"));
                    registeredTaiKhoan.setPassword(rsInserted.getString("password"));
                    registeredTaiKhoan.setRole(rsInserted.getString("role"));

                    db.close();
                    return registeredTaiKhoan;
                }
            }

            db.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

}
