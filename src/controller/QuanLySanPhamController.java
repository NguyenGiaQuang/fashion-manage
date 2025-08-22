package controller;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.File;
import java.io.FileOutputStream;
import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.RowFilter;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableModel;
import javax.swing.table.TableRowSorter;
import model.SanPham;
import service.SanPhamService;
import service.SanPhamServiceImpl;
import ultility.ClassTableModel;
import view.ChiTietSanPhamJFrame;
import java.util.List;
import javax.swing.JOptionPane;
import org.apache.poi.ss.usermodel.FillPatternType;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

/**
 *
 * @author Nguyen Gia Quang
 */
public class QuanLySanPhamController {

    private JPanel jpnView;
    private JButton btnAdd;
    private JTextField jtfSearch;
    private JButton btnReset;
    private JButton btnDelete;
    private JButton btnPrint;

    private SanPhamService sanPhamService = null;

    private String[] listColumn = {"Mã sản phẩm", "Tên sản phẩm", "Mã thương hiệu", "Mã loại", "Giá", "Số lượng"};

    private TableRowSorter<TableModel> rowSorter = null;

    public QuanLySanPhamController(JPanel jpnView, JButton btnAdd, JTextField jtfSearch, JButton btnReset, JButton btnDelete, JButton btnPrint) {
        this.jpnView = jpnView;
        this.btnAdd = btnAdd;
        this.jtfSearch = jtfSearch;
        this.btnReset = btnReset;
        this.btnDelete = btnDelete;
        this.btnPrint = btnPrint;

        this.sanPhamService = new SanPhamServiceImpl();
    }

    public void setDataToTable() {
        List<SanPham> listItem = sanPhamService.getList();

        DefaultTableModel model = new ClassTableModel().setTableSanPham(listItem, listColumn);
        JTable table = new JTable(model);

        rowSorter = new TableRowSorter<>(table.getModel());
        table.setRowSorter(rowSorter);

        jtfSearch.getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) {
                String text = jtfSearch.getText();
                if (text.trim().length() == 0) {
                    rowSorter.setRowFilter(null);
                } else {
                    rowSorter.setRowFilter(RowFilter.regexFilter("(?i)" + text));
                }
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                String text = jtfSearch.getText();
                if (text.trim().length() == 0) {
                    rowSorter.setRowFilter(null);
                } else {
                    rowSorter.setRowFilter(RowFilter.regexFilter("(?i)" + text));
                }
            }

            @Override
            public void changedUpdate(DocumentEvent e) {

            }

        });

        table.getTableHeader().setFont(new Font("Tahoma", Font.BOLD, 14));
        table.getTableHeader().setPreferredSize(new Dimension(100, 50));
        table.setRowHeight(50);
        table.validate();
        table.repaint();

        table.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2 && table.getSelectedRow() != -1) {
                    DefaultTableModel model = (DefaultTableModel) table.getModel();
                    int selectedRowIndex = table.getSelectedRow();
                    selectedRowIndex = table.convertRowIndexToModel(selectedRowIndex);

                    SanPham sanPham = new SanPham();
                    sanPham.setMaSanPham((int) model.getValueAt(selectedRowIndex, 0));
                    sanPham.setTenSanPham((String) model.getValueAt(selectedRowIndex, 1));
                    sanPham.setMaThuongHieu((int) model.getValueAt(selectedRowIndex, 2));
                    sanPham.setMaLoai((int) model.getValueAt(selectedRowIndex, 3));
                    sanPham.setGia((double) model.getValueAt(selectedRowIndex, 4));
                    sanPham.setSoLuong((int) model.getValueAt(selectedRowIndex, 5));

                    for (SanPham item : listItem) {
                        if (item.getMaSanPham() == sanPham.getMaSanPham()) {
                            sanPham.setKichCo(item.getKichCo());
                            sanPham.setMauSac(item.getMauSac());
                            sanPham.setChatLieu(item.getChatLieu());
                            break;
                        }
                    }

                    ChiTietSanPhamJFrame frame = new ChiTietSanPhamJFrame(sanPham);
                    frame.setTitle("Thông tin sản phẩm");
                    frame.setResizable(false);
                    frame.setLocationRelativeTo(null);
                    frame.setVisible(true);
                }
            }

        }
        );

        JScrollPane scrollPane = new JScrollPane();
        scrollPane.getViewport().add(table);
        scrollPane.setPreferredSize(new Dimension(1300, 400));

        jpnView.removeAll();
        jpnView.setLayout(new BorderLayout());
        jpnView.add(scrollPane);
        jpnView.validate();
        jpnView.repaint();

        setDeleteEvent(table);
    }

    public void setEvent() {
        btnAdd.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseExited(MouseEvent e) {
                btnAdd.setBackground(new Color(255, 102, 0));
            }

            @Override
            public void mouseEntered(MouseEvent e) {
                btnAdd.setBackground(new Color(255, 102, 82));
            }

            @Override
            public void mouseClicked(MouseEvent e) {
                ChiTietSanPhamJFrame frame = new ChiTietSanPhamJFrame(new SanPham());
                frame.setTitle("Thông tin sản phẩm");
                frame.setLocationRelativeTo(null);
                frame.setResizable(false);
                frame.setVisible(true);

            }
        }
        );
    }

    public void setReset() {
        btnReset.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseExited(MouseEvent e) {
                btnReset.setBackground(new Color(255, 204, 0));
            }

            @Override
            public void mouseEntered(MouseEvent e) {
                btnReset.setBackground(new Color(255, 204, 102));
            }

            @Override
            public void mouseClicked(MouseEvent e) {
                jtfSearch.setText("");

                setDataToTable();
            }
        }
        );
    }

    public void setDeleteEvent(JTable table) {
        btnDelete.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseExited(MouseEvent e) {
                btnDelete.setBackground(new Color(255, 102, 102));
            }

            @Override
            public void mouseEntered(MouseEvent e) {
                btnDelete.setBackground(new Color(255, 133, 133));
            }

            @Override
            public void mouseClicked(MouseEvent e) {
                int selectedRow = table.getSelectedRow();
                if (selectedRow == -1) {
                    JOptionPane.showMessageDialog(null, "Vui lòng chọn sản phẩm để xóa.");
                    return;
                }

                int confirm = javax.swing.JOptionPane.showConfirmDialog(
                        null,
                        "Bạn có chắc chắn muốn xóa sản phẩm này không?",
                        "Xác nhận xóa",
                        javax.swing.JOptionPane.YES_NO_OPTION
                );

                if (confirm == javax.swing.JOptionPane.YES_OPTION) {
                    // Chuyển vị trí từ view về model
                    selectedRow = table.convertRowIndexToModel(selectedRow);

                    // Lấy mã sản phẩm từ bảng
                    DefaultTableModel model = (DefaultTableModel) table.getModel();
                    int maSanPham = (int) model.getValueAt(selectedRow, 0);

                    // Gọi hàm xóa từ Service
                    int result = sanPhamService.delete(maSanPham);
                    if (result > 0) {
                        javax.swing.JOptionPane.showMessageDialog(null, "Xóa thành công!", "Thông báo", javax.swing.JOptionPane.INFORMATION_MESSAGE);
                        setDataToTable(); // Cập nhật lại bảng
                    } else {
                        javax.swing.JOptionPane.showMessageDialog(null, "Xóa thất bại!", "Lỗi", javax.swing.JOptionPane.ERROR_MESSAGE);
                    }
                }
            }
        });
    }

    public void setPrint() {
        btnPrint.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseExited(MouseEvent e) {
                btnPrint.setBackground(new Color(51, 153, 0));
            }

            @Override
            public void mouseEntered(MouseEvent e) {
                btnPrint.setBackground(new Color(51, 180, 0));
            }

            @Override
            public void mouseClicked(MouseEvent e) {
                try {
                    XSSFWorkbook workbook = new XSSFWorkbook();
                    Sheet sheet = workbook.createSheet("Sản phẩm");

                    // Tạo kiểu cho tiêu đề
                    org.apache.poi.ss.usermodel.CellStyle headerStyle = workbook.createCellStyle();
                    org.apache.poi.ss.usermodel.Font font = workbook.createFont();
                    font.setBold(true);
                    font.setFontHeightInPoints((short) 14);
                    headerStyle.setFont(font);
                    headerStyle.setAlignment(org.apache.poi.ss.usermodel.HorizontalAlignment.CENTER);
                    headerStyle.setVerticalAlignment(org.apache.poi.ss.usermodel.VerticalAlignment.CENTER);
                    headerStyle.setFillForegroundColor(IndexedColors.LIGHT_YELLOW.getIndex()); // Màu nền
                    headerStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);

                    // Tạo kiểu viền
                    org.apache.poi.ss.usermodel.CellStyle borderStyle = workbook.createCellStyle();
                    borderStyle.setBorderTop(org.apache.poi.ss.usermodel.BorderStyle.THIN);
                    borderStyle.setBorderBottom(org.apache.poi.ss.usermodel.BorderStyle.THIN);
                    borderStyle.setBorderLeft(org.apache.poi.ss.usermodel.BorderStyle.THIN);
                    borderStyle.setBorderRight(org.apache.poi.ss.usermodel.BorderStyle.THIN);

                    // Tạo tiêu đề bảng
                    Row headerRow = sheet.createRow(0);
                    String[] headers = {"Mã sản phẩm", "Tên sản phẩm", "Mã thương hiệu", "Mã loại", "Giá", "Số lượng"};
                    for (int i = 0; i < headers.length; i++) {
                        org.apache.poi.ss.usermodel.Cell cell = headerRow.createCell(i);
                        cell.setCellValue(headers[i]);
                        cell.setCellStyle(headerStyle);
                    }

                    // Lấy danh sách sản phẩm và thêm dữ liệu vào bảng
                    List<SanPham> listItem = sanPhamService.getList();
                    for (int i = 0; i < listItem.size(); i++) {
                        SanPham sanPham = listItem.get(i);
                        Row row = sheet.createRow(i + 1);

                        org.apache.poi.ss.usermodel.Cell cell0 = row.createCell(0);
                        cell0.setCellValue(sanPham.getMaSanPham());
                        cell0.setCellStyle(borderStyle);

                        org.apache.poi.ss.usermodel.Cell cell1 = row.createCell(1);
                        cell1.setCellValue(sanPham.getTenSanPham());
                        cell1.setCellStyle(borderStyle);

                        org.apache.poi.ss.usermodel.Cell cell2 = row.createCell(2);
                        cell2.setCellValue(sanPham.getMaThuongHieu());
                        cell2.setCellStyle(borderStyle);

                        org.apache.poi.ss.usermodel.Cell cell3 = row.createCell(3);
                        cell3.setCellValue(sanPham.getMaLoai());
                        cell3.setCellStyle(borderStyle);

                        org.apache.poi.ss.usermodel.Cell cell4 = row.createCell(4);
                        cell4.setCellValue(sanPham.getGia());
                        cell4.setCellStyle(borderStyle);

                        org.apache.poi.ss.usermodel.Cell cell5 = row.createCell(5);
                        cell5.setCellValue(sanPham.getSoLuong());
                        cell5.setCellStyle(borderStyle);
                    }

                    // Điều chỉnh kích thước cột tự động
                    for (int i = 0; i < headers.length; i++) {
                        sheet.autoSizeColumn(i);
                    }

                    // Lưu file
                    FileOutputStream out = new FileOutputStream(new File("C:\\Users\\Admin\\Documents\\XuatExcel\\san_pham.xlsx"));
                    workbook.write(out);
                    out.close();

                    JOptionPane.showMessageDialog(null, "Xuất tệp Excel thành công!", "Thông báo", JOptionPane.INFORMATION_MESSAGE);
                } catch (Exception ex) {
                    ex.printStackTrace();
                    JOptionPane.showMessageDialog(null, "Đã xảy ra lỗi: " + ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
    }
}
