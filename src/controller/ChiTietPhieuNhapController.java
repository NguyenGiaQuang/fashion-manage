package controller;

import com.toedter.calendar.JDateChooser;
import java.awt.Color;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JSpinner;
import javax.swing.JTextField;
import model.PhieuNhap;
import service.PhieuNhapService;
import service.PhieuNhapServiceImpl;

/**
 *
 * @author Admin
 */
public class ChiTietPhieuNhapController {

    private JButton btnSubmit;
    private JTextField jtfMaPhieuNhap;
    private JTextField jtfMaNhanVien;
    private JTextField jtfMaCungCap;
    private JDateChooser jdateNgayNhap;
    private JTextField jtfMaSanPham;
    private JTextField jtfDonGia;
    private JSpinner jsnSoLuongNhap;
    private JLabel jlbMsg;

    private PhieuNhap phieuNhap = null;

    private PhieuNhapService phieuNhapService = null;

    public ChiTietPhieuNhapController(JButton btnSubmit, JTextField jtfMaPhieuNhap, JTextField jtfMaNhanVien, JTextField jtfMaCungCap, JDateChooser jdateNgayNhap, JTextField jtfMaSanPham, JTextField jtfDonGia, JSpinner jsnSoLuongNhap, JLabel jlbMsg) {
        this.btnSubmit = btnSubmit;
        this.jtfMaPhieuNhap = jtfMaPhieuNhap;
        this.jtfMaNhanVien = jtfMaNhanVien;
        this.jtfMaCungCap = jtfMaCungCap;
        this.jdateNgayNhap = jdateNgayNhap;
        this.jtfMaSanPham = jtfMaSanPham;
        this.jtfDonGia = jtfDonGia;
        this.jsnSoLuongNhap = jsnSoLuongNhap;
        this.jlbMsg = jlbMsg;

        this.phieuNhapService = new PhieuNhapServiceImpl();
    }

    public void setView(PhieuNhap phieuNhap) {
        this.phieuNhap = phieuNhap;
        jtfMaPhieuNhap.setText("" + phieuNhap.getMaPhieuNhap());
        jtfMaNhanVien.setText("" + phieuNhap.getMaNhanvien());
        jtfMaCungCap.setText("" + phieuNhap.getMaCungCap());
        jdateNgayNhap.setDate(phieuNhap.getNgayNhap());
        jtfMaSanPham.setText("" + phieuNhap.getMaSanPham());
        jtfDonGia.setText("" + phieuNhap.getDonGia());
        jsnSoLuongNhap.setValue(phieuNhap.getSoLuongNhap());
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
                if (jtfMaSanPham.getText().length() == 0 || jtfMaNhanVien.getText().length() == 0
                        || jtfMaCungCap.getText().length() == 0 || jdateNgayNhap.getDate() == null) {
                    jlbMsg.setText("Vui lòng nhập thông tin bắt buộc!");
                } else {
                    try {
                        int maNhanVien = Integer.parseInt(jtfMaNhanVien.getText());
                        int maCungCap = Integer.parseInt(jtfMaCungCap.getText());
                        int maSanPham = Integer.parseInt(jtfMaSanPham.getText());

                        if (!phieuNhapService.checkMaNhanVien(maNhanVien)) {
                            jlbMsg.setText("Mã nhân viên không hợp lệ!");
                            return;
                        }

                        if (!phieuNhapService.checkMaCungCap(maCungCap)) {
                            jlbMsg.setText("Mã nhà cung cấp không hợp lệ!");
                            return;
                        }

                        if (!phieuNhapService.checkMaSanPham(maSanPham)) {
                            jlbMsg.setText("Mã sản phẩm không hợp lệ!");
                            return;
                        }

                        double donGia = Double.parseDouble(jtfDonGia.getText());
                        int soLuongNhap = (int) jsnSoLuongNhap.getValue();

                        if (donGia < 0 || soLuongNhap < 0) {
                            jlbMsg.setText("Số lượng xuất và thành tiền phải lớn hơn hoặc bằng 0!");
                        } else {
                            phieuNhap.setMaPhieuNhap(Integer.parseInt(jtfMaPhieuNhap.getText()));
                            phieuNhap.setMaNhanvien(Integer.parseInt(jtfMaNhanVien.getText()));
                            phieuNhap.setMaCungCap(Integer.parseInt(jtfMaCungCap.getText()));
                            phieuNhap.setNgayNhap(jdateNgayNhap.getDate());
                            phieuNhap.setMaSanPham(Integer.parseInt(jtfMaSanPham.getText()));
                            phieuNhap.setSoLuongNhap((int) jsnSoLuongNhap.getValue());
                            phieuNhap.setDonGia(Double.parseDouble(jtfDonGia.getText()));
                            phieuNhapService.createOrUpdate(phieuNhap);
                            jlbMsg.setText("Cập nhật dữ liệu thành công");
                        }
                    } catch (NumberFormatException ex) {
                        jlbMsg.setText("Dữ liệu nhập vào không hợp lệ!");
                    }
                }
            }

        }
        );
    }
}
