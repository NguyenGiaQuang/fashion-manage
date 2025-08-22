package controller;

import java.awt.Color;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import model.TaiKhoan;
import service.TaiKhoanService;
import service.TaiKhoanServiceImpl;
import view.frmMain;
import view.frmRegister;

/**
 *
 * @author Nguyen Gia Quang
 */
public class DangNhapController {
    
    private JFrame thisframe;
    
    private JTextField jtfUsername;
    private JPasswordField jpfPassword;
    private JButton btnLogin;
    private JButton btnRegister;
    
    private TaiKhoanService taiKhoanService = null;

    public DangNhapController(JTextField jtfUsername, JPasswordField jpfPassword, JButton btnLogin, JButton btnRegister, JFrame thisframe) {
        this.jtfUsername = jtfUsername;
        this.jpfPassword = jpfPassword;
        this.btnLogin = btnLogin;
        this.btnRegister = btnRegister;
        this.thisframe = thisframe;
        
        this.taiKhoanService = new TaiKhoanServiceImpl();
    }
    
    public void setLogin() {
        btnLogin.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                try {
                    if (jtfUsername.getText().length() == 0
                            || jpfPassword.getText().length() == 0) {
                        JOptionPane.showMessageDialog(null, "Vui lòng nhập dữ liệu bắt buộc.");
                    } else {
                        TaiKhoan taiKhoan = taiKhoanService.Login(jtfUsername.getText(), jpfPassword.getText());
                        if (taiKhoan == null) {
                            JOptionPane.showMessageDialog(null, "Tên đăng nhập hoặc mật khẩu không đúng!");
                        } else {
                                thisframe.dispose();
                                frmMain frame = new frmMain();
                                frame.setVisible(true);
                        }
                    }
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(null,ex.toString());
                }
            }

            @Override
            public void mouseEntered(MouseEvent e) {
                btnLogin.setBackground(new Color(0, 204, 204));
            }

            @Override
            public void mouseExited(MouseEvent e) {
                btnLogin.setBackground(new Color(0, 153, 153));
            }
        });
    }
    
    public void setRegister() {
        btnRegister.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                thisframe.dispose();
                frmRegister frame = new frmRegister();
                frame.setVisible(true);
            }

            @Override
            public void mouseEntered(MouseEvent e) {
                btnRegister.setBackground(new Color(0, 204, 204));
            }

            @Override
            public void mouseExited(MouseEvent e) {
                btnRegister.setBackground(new Color(0, 153, 153));
            }
        }
        );
    }
    
}
