package controller;

import java.awt.Color;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import model.TaiKhoan;
import service.TaiKhoanService;
import service.TaiKhoanServiceImpl;
import view.frmLogin;

/**
 *
 * @author Nguyen Gia Quang
 */
public class DangKyController {

    private JFrame thisframe;

    private JTextField jtfUsername;
    private JPasswordField jpfPassword;
    private JPasswordField jpfPasswordRe;
    private JButton btnRegister;
    private JButton btnLogin;

    private TaiKhoan taiKhoan = null;

    private TaiKhoanService taiKhoanService = null;

    public DangKyController(JFrame thisframe, JTextField jtfUsername, JPasswordField jpfPassword, JPasswordField jpfPasswordRe, JButton btnRegister, JButton btnLogin) {
        this.thisframe = thisframe;
        this.jtfUsername = jtfUsername;
        this.jpfPassword = jpfPassword;
        this.jpfPasswordRe = jpfPasswordRe;
        this.btnRegister = btnRegister;
        this.btnLogin = btnLogin;

        this.taiKhoanService = new TaiKhoanServiceImpl();
    }

    public void setRegister() {
        btnRegister.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                try {
                    String username = jtfUsername.getText().trim();
                    String password = String.valueOf(jpfPassword.getPassword());
                    String passwordRe = String.valueOf(jpfPasswordRe.getPassword());

                    if (username.isEmpty() || password.isEmpty() || passwordRe.isEmpty()) {
                        JOptionPane.showMessageDialog(null, "Vui lòng nhập đầy đủ thông tin!");
                        return;
                    }

                    if (!password.equals(passwordRe)) {
                        JOptionPane.showMessageDialog(null, "Mật khẩu xác nhận không khớp!");
                        return;
                    }

                    TaiKhoan taiKhoan = new TaiKhoan();
                    taiKhoan.setUsername(username);
                    taiKhoan.setPassword(password);

                    TaiKhoan registeredTaiKhoan = taiKhoanService.Register(taiKhoan);

                    if (registeredTaiKhoan != null) {
                        JOptionPane.showMessageDialog(null, "Đăng ký thành công!");
                        thisframe.dispose();
                        frmLogin loginFrame = new frmLogin();
                        loginFrame.setVisible(true);
                    } else {
                        JOptionPane.showMessageDialog(null, "Tên đăng nhập đã tồn tại. Vui lòng thử tên khác!");
                    }
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(null, "Đã xảy ra lỗi: " + ex.getMessage());
                }
            }

            @Override
            public void mouseEntered(MouseEvent e) {
                btnRegister.setBackground(new Color(0, 204, 204));
            }

            @Override
            public void mouseExited(MouseEvent e) {
                btnRegister.setBackground(new Color(0, 153, 153));
            }
        });
    }

    public void setLogin() {
        btnLogin.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                thisframe.dispose();
                frmLogin frame = new frmLogin();
                frame.setVisible(true);
            }

            @Override
            public void mouseEntered(MouseEvent e) {
                btnLogin.setBackground(new Color(0, 204, 204));
            }

            @Override
            public void mouseExited(MouseEvent e) {
                btnLogin.setBackground(new Color(0, 153, 153));
            }
        }
        );
    }
}
