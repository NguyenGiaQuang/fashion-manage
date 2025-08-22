package controller;

import com.toedter.calendar.JDateChooser;
import java.awt.Color;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JSpinner;
import javax.swing.JTextField;
import model.PhieuXuat;
import service.PhieuXuatService;
import service.PhieuXuatServiceImpl;

/**
 *
 * @author Admin
 */
public class ChiTietPhieuXuatController {

    private JButton btnSubmit;
    private JTextField jtfMaPhieuXuat;
    private JTextField jtfMaNhanVien;
    private JTextField jtfMaKhachHang;
    private JTextField jtfMaSanPham;
    private JSpinner jsnSoLuongXuat;
    private JTextField jtfThanhTien;
    private JDateChooser jdateNgayXuat;
    private JLabel jlbMsg;

    private PhieuXuat phieuXuat = null;
    private PhieuXuatService phieuXuatService = null;

    public ChiTietPhieuXuatController(JButton btnSubmit, JTextField jtfMaPhieuXuat, JTextField jtfMaNhanVien, JTextField jtfMaKhachHang, JTextField jtfMaSanPham, JSpinner jsnSoLuongXuat, JTextField jtfThanhTien, JDateChooser jdateNgayXuat, JLabel jlbMsg) {
        this.btnSubmit = btnSubmit;
        this.jtfMaPhieuXuat = jtfMaPhieuXuat;
        this.jtfMaNhanVien = jtfMaNhanVien;
        this.jtfMaKhachHang = jtfMaKhachHang;
        this.jtfMaSanPham = jtfMaSanPham;
        this.jsnSoLuongXuat = jsnSoLuongXuat;
        this.jtfThanhTien = jtfThanhTien;
        this.jdateNgayXuat = jdateNgayXuat;
        this.jlbMsg = jlbMsg;

        this.phieuXuatService = new PhieuXuatServiceImpl();
    }

    public void setView(PhieuXuat phieuXuat) {
        this.phieuXuat = phieuXuat;
        jtfMaPhieuXuat.setText("" + phieuXuat.getMaPhieuXuat());
        jtfMaNhanVien.setText("" + phieuXuat.getMaNhanVien());
        jtfMaKhachHang.setText("" + phieuXuat.getMaKhachHang());
        jtfMaSanPham.setText("" + phieuXuat.getMaSanPham());
        jsnSoLuongXuat.setValue(phieuXuat.getSoLuongXuat());
        jtfThanhTien.setText("" + phieuXuat.getThanhTien());
        jdateNgayXuat.setDate(phieuXuat.getNgayXuat());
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
                        || jtfMaKhachHang.getText().length() == 0 || jdateNgayXuat.getDate() == null) {
                    jlbMsg.setText("Vui lòng nhập thông tin bắt buộc!");
                } else {
                    try {
                        int maNhanVien = Integer.parseInt(jtfMaNhanVien.getText());
                        int maKhachHang = Integer.parseInt(jtfMaKhachHang.getText());
                        int maSanPham = Integer.parseInt(jtfMaSanPham.getText());

                        if (!phieuXuatService.checkMaNhanVien(maNhanVien)) {
                            jlbMsg.setText("Mã nhân viên không hợp lệ!");
                            return;
                        }

                        if (!phieuXuatService.checkMaKhachHang(maKhachHang)) {
                            jlbMsg.setText("Mã khách hàng không hợp lệ!");
                            return;
                        }
                        
                        if (!phieuXuatService.checkMaSanPham(maSanPham)) {
                            jlbMsg.setText("Mã sản phẩm không hợp lệ!");
                            return;
                        }

                        double thanhTien = Double.parseDouble(jtfThanhTien.getText());
                        int soLuongXuat = (int) jsnSoLuongXuat.getValue();

                        if (thanhTien < 0 || soLuongXuat < 0) {
                            jlbMsg.setText("Số lượng xuất và thành tiền phải lớn hơn hoặc bằng 0!");
                        } else {
                            phieuXuat.setMaPhieuXuat(Integer.parseInt(jtfMaPhieuXuat.getText()));
                            phieuXuat.setMaNhanVien(Integer.parseInt(jtfMaNhanVien.getText()));
                            phieuXuat.setMaKhachHang(Integer.parseInt(jtfMaKhachHang.getText()));
                            phieuXuat.setNgayXuat(jdateNgayXuat.getDate());
                            phieuXuat.setMaSanPham(Integer.parseInt(jtfMaSanPham.getText()));
                            phieuXuat.setSoLuongXuat((int) jsnSoLuongXuat.getValue());
                            phieuXuat.setThanhTien(Double.parseDouble(jtfThanhTien.getText()));
                            phieuXuatService.createOrUpdate(phieuXuat);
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
