package controller;

import java.awt.Color;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JSpinner;
import javax.swing.JTextField;
import model.SanPham;
import service.SanPhamService;
import service.SanPhamServiceImpl;

/**
 *
 * @author Nguyen Gia Quang
 */
public class ChiTietSanPhamController {

    private JButton btnSubmit;
    private JTextField jtfMaSanPham;
    private JTextField jtfTenSanPham;
    private JTextField jtfMaThuongHieu;
    private JTextField jtfMaLoai;
    private JTextField jtfGia;
    private JSpinner jsnSoLuong;
    private JTextField jtfKichCo;
    private JTextField jtfMauSac;
    private JTextField jtfChatLieu;
    private JLabel jlbMsg;

    private SanPham sanPham = null;

    private SanPhamService sanPhamService = null;

    public ChiTietSanPhamController(JButton btnSubmit, JTextField jtfMaSanPham, JTextField jtfTenSanPham, JTextField jtfMaThuongHieu, JTextField jtfMaLoai, JTextField jtfGia, JSpinner jsnSoLuong, JTextField jtfKichCo, JTextField jtfMauSac, JTextField jtfChatLieu, JLabel jlbMsg) {
        this.btnSubmit = btnSubmit;
        this.jtfMaSanPham = jtfMaSanPham;
        this.jtfTenSanPham = jtfTenSanPham;
        this.jtfMaThuongHieu = jtfMaThuongHieu;
        this.jtfMaLoai = jtfMaLoai;
        this.jtfGia = jtfGia;
        this.jsnSoLuong = jsnSoLuong;
        this.jtfKichCo = jtfKichCo;
        this.jtfMauSac = jtfMauSac;
        this.jtfChatLieu = jtfChatLieu;
        this.jlbMsg = jlbMsg;

        this.sanPhamService = new SanPhamServiceImpl();
    }

    public void setView(SanPham sanPham) {
        this.sanPham = sanPham;
        jtfMaSanPham.setText("" + sanPham.getMaSanPham());
        jtfTenSanPham.setText(sanPham.getTenSanPham());
        jtfMaThuongHieu.setText("" + sanPham.getMaThuongHieu());
        jtfMaLoai.setText("" + sanPham.getMaLoai());
        jtfGia.setText("" + sanPham.getGia());
        jsnSoLuong.setValue(sanPham.getSoLuong());
        jtfKichCo.setText("" + sanPham.getKichCo());
        jtfMauSac.setText("" + sanPham.getMauSac());
        jtfChatLieu.setText("" + sanPham.getChatLieu());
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
                if (jtfMaSanPham.getText().length() == 0 || jtfTenSanPham.getText().length() == 0
                        || jtfMaThuongHieu.getText().length() == 0 || jtfMaLoai.getText().length() == 0) {
                    jlbMsg.setText("Vui lòng nhập thông tin bắt buộc!");
                } else {
                    try {
                        int maThuongHieu = Integer.parseInt(jtfMaThuongHieu.getText());
                        int maLoai = Integer.parseInt(jtfMaLoai.getText());

                        if (!sanPhamService.checkMaThuongHieu(maThuongHieu)) {
                            jlbMsg.setText("Mã thương hiệu không hợp lệ!");
                            return;
                        }

                        if (!sanPhamService.checkMaLoai(maLoai)) {
                            jlbMsg.setText("Mã loại không hợp lệ!");
                            return;
                        }

                        double gia = Double.parseDouble(jtfGia.getText());
                        int soLuong = (int) jsnSoLuong.getValue();

                        if (gia < 0 || soLuong < 0) {
                            jlbMsg.setText("Giá sản phẩm và số lượng sản phẩm phải >= 0!");
                        } else {
                            sanPham.setMaSanPham(Integer.parseInt(jtfMaSanPham.getText()));
                            sanPham.setTenSanPham(jtfTenSanPham.getText());
                            sanPham.setMaThuongHieu(Integer.parseInt(jtfMaThuongHieu.getText()));
                            sanPham.setMaLoai(Integer.parseInt(jtfMaLoai.getText()));
                            sanPham.setGia(Double.parseDouble(jtfGia.getText()));
                            sanPham.setSoLuong((int) jsnSoLuong.getValue());
                            sanPham.setKichCo(jtfKichCo.getText());
                            sanPham.setMauSac(jtfMauSac.getText());
                            sanPham.setChatLieu(jtfChatLieu.getText());
                            sanPhamService.createOrUpdate(sanPham);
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
