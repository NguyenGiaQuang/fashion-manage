package ultility;

import java.util.List;
import javax.swing.table.DefaultTableModel;
import model.KhachHang;
import model.NhanVien;
import model.PhieuNhap;
import model.PhieuXuat;
import model.SanPham;

/**
 *
 * @author Nguyen Gia Quang
 */
public class ClassTableModel {
    
    public DefaultTableModel setTableSanPham(List<SanPham> listItem, String[] listColumn) {
        DefaultTableModel dtm = new DefaultTableModel() {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
             
        };
        dtm.setColumnIdentifiers(listColumn);
        Object[] obj = null;
        int columns = listColumn.length;
        int rows = listItem.size();
        if(rows > 0) {
             for(int i=0;i<rows;i++) {
                 SanPham sanPham = listItem.get(i);
                 obj = new Object[columns];
                 obj[0] = sanPham.getMaSanPham();
                 obj[1] = sanPham.getTenSanPham();
                 obj[2] = sanPham.getMaThuongHieu();
                 obj[3] = sanPham.getMaLoai();
                 obj[4] = sanPham.getGia();
                 obj[5] = sanPham.getSoLuong();
                 dtm.addRow(obj);
                 
             }
        }
        return dtm;
    }
    
    public DefaultTableModel setTablePhieuNhap(List<PhieuNhap> listItem, String[] listColumn) {
        DefaultTableModel dtm = new DefaultTableModel() {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
             
        };
        dtm.setColumnIdentifiers(listColumn);
        Object[] obj = null;
        int columns = listColumn.length;
        int rows = listItem.size();
        if(rows > 0) {
             for(int i=0;i<rows;i++) {
                 PhieuNhap phieuNhap = listItem.get(i);
                 obj = new Object[columns];
                 obj[0] = phieuNhap.getMaPhieuNhap();
                 obj[1] = phieuNhap.getMaNhanvien();
                 obj[2] = phieuNhap.getMaCungCap();
                 obj[3] = phieuNhap.getNgayNhap();
                 obj[4] = phieuNhap.getMaSanPham();
                 obj[5] = phieuNhap.getSoLuongNhap();
                 obj[6] = phieuNhap.getDonGia();
                 dtm.addRow(obj);
                 
             }
        }
        return dtm;
    }
    
    public DefaultTableModel setTablePhieuXuat(List<PhieuXuat> listItem, String[] listColumn) {
        DefaultTableModel dtm = new DefaultTableModel() {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
             
        };
        dtm.setColumnIdentifiers(listColumn);
        Object[] obj = null;
        int columns = listColumn.length;
        int rows = listItem.size();
        if(rows > 0) {
             for(int i=0;i<rows;i++) {
                 PhieuXuat phieuXuat = listItem.get(i);
                 obj = new Object[columns];
                 obj[0] = phieuXuat.getMaPhieuXuat();
                 obj[1] = phieuXuat.getMaNhanVien();
                 obj[2] = phieuXuat.getMaKhachHang();
                 obj[3] = phieuXuat.getNgayXuat();
                 obj[4] = phieuXuat.getMaSanPham();
                 obj[5] = phieuXuat.getSoLuongXuat();
                 obj[6] = phieuXuat.getThanhTien();
                 dtm.addRow(obj);
                 
             }
        }
        return dtm;
    }
    
    public DefaultTableModel setTableNhanVien(List<NhanVien> listItem, String[] listColumn) {
        DefaultTableModel dtm = new DefaultTableModel() {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
             
        };
        dtm.setColumnIdentifiers(listColumn);
        Object[] obj = null;
        int columns = listColumn.length;
        int rows = listItem.size();
        if(rows > 0) {
             for(int i=0;i<rows;i++) {
                 NhanVien nhanVien = listItem.get(i);
                 obj = new Object[columns];
                 obj[0] = nhanVien.getMaNhanVien();
                 obj[1] = nhanVien.getTenNhanVien();
                 obj[2] = nhanVien.getNgaySinh();
                 obj[3] = nhanVien.getGioiTinh();
                 obj[4] = nhanVien.getDienThoai();
                 obj[5] = nhanVien.getEmail();
                 obj[6] = nhanVien.getDiaChi();
                 obj[7] = nhanVien.getNgayLam();
                 dtm.addRow(obj);
                 
             }
        }
        return dtm;
    }
    
    public DefaultTableModel setTableKhachHang(List<KhachHang> listItem, String[] listColumn) {
        DefaultTableModel dtm = new DefaultTableModel() {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
             
        };
        dtm.setColumnIdentifiers(listColumn);
        Object[] obj = null;
        int columns = listColumn.length;
        int rows = listItem.size();
        if(rows > 0) {
             for(int i=0;i<rows;i++) {
                 KhachHang khachHang = listItem.get(i);
                 obj = new Object[columns];
                 obj[0] = khachHang.getMaKhachHang();
                 obj[1] = khachHang.getTenKhachHang();
                 obj[2] = khachHang.getNgaySinh();
                 obj[3] = khachHang.getGioiTinh();
                 obj[4] = khachHang.getDienThoai();
                 obj[5] = khachHang.getEmail();
                 obj[6] = khachHang.getDiaChi();
                 dtm.addRow(obj);
                 
             }
        }
        return dtm;
    }
}
