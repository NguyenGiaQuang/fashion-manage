package controller;

import com.toedter.calendar.JDateChooser;
import java.awt.Color;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JTextField;
import model.KhachHang;
import service.KhachHangService;
import service.KhachHangServiceImpl;

/**
 *
 * @author Admin
 */
public class ChiTietKhachHangController {
    
    
    private JButton btnSubmit;
    private JTextField jtfMaKhachHang;
    private JTextField jtfTenKhachHang;
    private JDateChooser jdateNgaySinh;
    private JTextField jtfGioiTinh;
    private JTextField jtfDienThoai;
    private JTextField jtfEmail;
    private JTextField jtfDiaChi;
    private JLabel jlbMsg;
    
    private KhachHang khachHang = null;
    private KhachHangService khachHangService = null;

    public ChiTietKhachHangController(JButton btnSubmit, JTextField jtfMaKhachHang, JTextField jtfTenKhachHang, JDateChooser jdateNgaySinh, JTextField jtfGioiTinh, JTextField jtfDienThoai, JTextField jtfEmail, JTextField jtfDiaChi, JLabel jlbMsg) {
        this.btnSubmit = btnSubmit;
        this.jtfMaKhachHang = jtfMaKhachHang;
        this.jtfTenKhachHang = jtfTenKhachHang;
        this.jdateNgaySinh = jdateNgaySinh;
        this.jtfGioiTinh = jtfGioiTinh;
        this.jtfDienThoai = jtfDienThoai;
        this.jtfEmail = jtfEmail;
        this.jtfDiaChi = jtfDiaChi;
        this.jlbMsg = jlbMsg;
        
        this.khachHangService = new KhachHangServiceImpl();
    }
    
    public void setView(KhachHang khachHang) {
        this.khachHang = khachHang;
        jtfMaKhachHang.setText(""+khachHang.getMaKhachHang());
        jtfTenKhachHang.setText(""+khachHang.getTenKhachHang());
        jdateNgaySinh.setDate(khachHang.getNgaySinh());
        jtfGioiTinh.setText(""+khachHang.getGioiTinh());
        jtfDienThoai.setText(""+khachHang.getDienThoai());
        jtfEmail.setText(""+khachHang.getEmail());
        jtfDiaChi.setText(""+khachHang.getDiaChi());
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
                if (jtfMaKhachHang.getText().length() == 0 || jtfTenKhachHang.getText().length() == 0 
                    || jtfDienThoai.getText().length() == 0 || jdateNgaySinh.getDate() == null) {
                    jlbMsg.setText("Vui lòng nhập thông tin bắt buộc!");
                } else {
                    khachHang.setMaKhachHang(Integer.parseInt(jtfMaKhachHang.getText()));
                    khachHang.setTenKhachHang(jtfTenKhachHang.getText());
                    khachHang.setNgaySinh(jdateNgaySinh.getDate());
                    khachHang.setGioiTinh(jtfGioiTinh.getText());
                    khachHang.setDienThoai(jtfDienThoai.getText());
                    khachHang.setEmail(jtfEmail.getText());
                    khachHang.setDiaChi(jtfDiaChi.getText());
                    khachHangService.createOrUpdate(khachHang);
                    jlbMsg.setText("Cập nhật dữ liệu thành công");
                } 
            }
            
        }
        );
    }
}
