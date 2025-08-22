package controller;

import com.toedter.calendar.JDateChooser;
import java.awt.Color;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JTextField;
import model.NhanVien;
import service.NhanVienService;
import service.NhanVienServiceImpl;

/**
 *
 * @author Admin
 */
public class ChiTietNhanVienController {
    
    private JButton btnSubmit;
    private JTextField jtfMaNhanVien;
    private JTextField jtfTenNhanVien;
    private JDateChooser jdateNgaySinh;
    private JTextField jtfGioiTinh;
    private JDateChooser jdateNgayLam;
    private JTextField jtfDienThoai;
    private JTextField jtfEmail;
    private JTextField jtfDiaChi;
    private JLabel jlbMsg;
    
    private NhanVien nhanVien = null;
    private NhanVienService nhanVienService = null;

    public ChiTietNhanVienController(JButton btnSubmit,JTextField jtfMaNhanVien, JTextField jtfTenNhanVien, JDateChooser jdateNgaySinh, JTextField jtfGioiTinh, JDateChooser jdateNgayLam, JTextField jtfDienThoai, JTextField jtfEmail, JTextField jtfDiaChi, JLabel jlbMsg) {
        this.btnSubmit = btnSubmit;
        this.jtfMaNhanVien = jtfMaNhanVien;
        this.jtfTenNhanVien = jtfTenNhanVien;
        this.jdateNgaySinh = jdateNgaySinh;
        this.jtfGioiTinh = jtfGioiTinh;
        this.jdateNgayLam = jdateNgayLam;
        this.jtfDienThoai = jtfDienThoai;
        this.jtfEmail = jtfEmail;
        this.jtfDiaChi = jtfDiaChi;
        this.jlbMsg = jlbMsg;
        
        this.nhanVienService = new NhanVienServiceImpl();
    }
    
    public void setView(NhanVien nhanVien) {
        this.nhanVien = nhanVien;
        jtfMaNhanVien.setText(""+nhanVien.getMaNhanVien());
        jtfTenNhanVien.setText(""+nhanVien.getTenNhanVien());
        jdateNgaySinh.setDate(nhanVien.getNgaySinh());
        jtfGioiTinh.setText(""+nhanVien.getGioiTinh());
        jdateNgayLam.setDate(nhanVien.getNgayLam());
        jtfDienThoai.setText(""+nhanVien.getDienThoai());
        jtfEmail.setText(""+nhanVien.getEmail());
        jtfDiaChi.setText(""+nhanVien.getDiaChi());
    }
    
    public void setEvent() {
        btnSubmit.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseExited(MouseEvent e) {
                btnSubmit.setBackground(new Color(255, 102, 0));
            }

            @Override
            public void mouseEntered(MouseEvent e) {
                btnSubmit.setBackground(new Color(255, 102, 102));
            }

            @Override
            public void mouseClicked(MouseEvent e) {
                if (jtfMaNhanVien.getText().length() == 0 || jtfTenNhanVien.getText().length() == 0 
                    || jtfDienThoai.getText().length() == 0 || jdateNgayLam.getDate() == null) {
                    jlbMsg.setText("Vui lòng nhập thông tin bắt buộc!");
                } else {
                    nhanVien.setMaNhanVien(Integer.parseInt(jtfMaNhanVien.getText()));
                    nhanVien.setTenNhanVien(jtfTenNhanVien.getText());
                    nhanVien.setNgaySinh(jdateNgaySinh.getDate());
                    nhanVien.setGioiTinh(jtfGioiTinh.getText());
                    nhanVien.setDienThoai(jtfDienThoai.getText());
                    nhanVien.setEmail(jtfEmail.getText());
                    nhanVien.setDiaChi(jtfDiaChi.getText());
                    nhanVien.setNgayLam(jdateNgayLam.getDate());
                    nhanVienService.createOrUpdate(nhanVien);
                    jlbMsg.setText("Cập nhật dữ liệu thành công");
                } 
            }
            
        }
        );
    }
}
