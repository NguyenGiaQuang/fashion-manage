package controller;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.File;
import java.io.FileOutputStream;
import java.util.Date;
import java.util.List;
import javax.swing.JButton;
import javax.swing.JOptionPane;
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
import model.PhieuXuat;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.CreationHelper;
import org.apache.poi.ss.usermodel.FillPatternType;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import service.PhieuXuatService;
import service.PhieuXuatServiceImpl;
import ultility.ClassTableModel;
import view.ChiTietPhieuXuat;

/**
 *
 * @author Admin
 */
public class QuanLyPhieuXuatController {

    private JPanel jpnView;
    private JButton btnAdd;
    private JTextField jtfSearch;
    private JButton btnReset;
    private JButton btnDelete;
    private JButton btnPrint;

    private PhieuXuatService phieuXuatService = null;

    private String[] listColumn = {"Mã phiếu xuất", "Mã nhân viên", "Mã khách hàng",
        "Ngày xuất", "Mã sản phẩm", "Số lượng xuất", "Thành tiền"};

    private TableRowSorter<TableModel> rowSorter = null;

    public QuanLyPhieuXuatController(JPanel jpnView, JButton btnAdd, JTextField jtfSearch, JButton btnReset, JButton btnDelete, JButton btnPrint) {
        this.jpnView = jpnView;
        this.btnAdd = btnAdd;
        this.jtfSearch = jtfSearch;
        this.btnReset = btnReset;
        this.btnDelete = btnDelete;
        this.btnPrint = btnPrint;

        this.phieuXuatService = new PhieuXuatServiceImpl();
    }

    public void setDataToTable() {
        List<PhieuXuat> listItem = phieuXuatService.getList();

        DefaultTableModel model = new ClassTableModel().setTablePhieuXuat(listItem, listColumn);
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

                    PhieuXuat phieuXuat = new PhieuXuat();
                    phieuXuat.setMaPhieuXuat((int) model.getValueAt(selectedRowIndex, 0));
                    phieuXuat.setMaNhanVien((int) model.getValueAt(selectedRowIndex, 1));
                    phieuXuat.setMaKhachHang((int) model.getValueAt(selectedRowIndex, 2));
                    phieuXuat.setNgayXuat((Date) model.getValueAt(selectedRowIndex, 3));
                    phieuXuat.setMaSanPham((int) model.getValueAt(selectedRowIndex, 4));
                    phieuXuat.setSoLuongXuat((int) model.getValueAt(selectedRowIndex, 5));
                    phieuXuat.setThanhTien((double) model.getValueAt(selectedRowIndex, 6));

                    ChiTietPhieuXuat frame = new ChiTietPhieuXuat(phieuXuat);
                    frame.setTitle("Thông tin phiếu xuất");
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
                btnAdd.setBackground(new Color(255, 102, 102));
            }

            @Override
            public void mouseClicked(MouseEvent e) {
                ChiTietPhieuXuat frame = new ChiTietPhieuXuat(new PhieuXuat());
                frame.setTitle("Thông tin phiếu xuất");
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
                    int maPhieuXuat = (int) model.getValueAt(selectedRow, 0);

                    // Gọi hàm xóa từ Service
                    int result = phieuXuatService.delete(maPhieuXuat);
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
                    Sheet sheet = workbook.createSheet("Phiếu xuất");

                    CellStyle headerStyle = workbook.createCellStyle();
                    org.apache.poi.ss.usermodel.Font font = workbook.createFont();
                    font.setBold(true);
                    font.setFontHeightInPoints((short) 14);
                    headerStyle.setFont(font);
                    headerStyle.setAlignment(org.apache.poi.ss.usermodel.HorizontalAlignment.CENTER);
                    headerStyle.setVerticalAlignment(org.apache.poi.ss.usermodel.VerticalAlignment.CENTER);
                    headerStyle.setFillForegroundColor(IndexedColors.LIGHT_YELLOW.getIndex());
                    headerStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);

                    CellStyle borderStyle = workbook.createCellStyle();
                    borderStyle.setBorderTop(org.apache.poi.ss.usermodel.BorderStyle.THIN);
                    borderStyle.setBorderBottom(org.apache.poi.ss.usermodel.BorderStyle.THIN);
                    borderStyle.setBorderLeft(org.apache.poi.ss.usermodel.BorderStyle.THIN);
                    borderStyle.setBorderRight(org.apache.poi.ss.usermodel.BorderStyle.THIN);

                    CellStyle dateStyle = workbook.createCellStyle();
                    CreationHelper createHelper = workbook.getCreationHelper();
                    dateStyle.setDataFormat(createHelper.createDataFormat().getFormat("dd/MM/yyyy"));
                    dateStyle.setBorderTop(org.apache.poi.ss.usermodel.BorderStyle.THIN);
                    dateStyle.setBorderBottom(org.apache.poi.ss.usermodel.BorderStyle.THIN);
                    dateStyle.setBorderLeft(org.apache.poi.ss.usermodel.BorderStyle.THIN);
                    dateStyle.setBorderRight(org.apache.poi.ss.usermodel.BorderStyle.THIN);

                    Row headerRow = sheet.createRow(0);
                    String[] headers = {"Mã phiếu xuất", "Mã nhân viên", "Mã khách hàng", "Ngày xuất", "Mã sản phẩm", "Số lượng xuất", "Thành tiền"};
                    for (int i = 0; i < headers.length; i++) {
                        Cell cell = headerRow.createCell(i);
                        cell.setCellValue(headers[i]);
                        cell.setCellStyle(headerStyle);
                    }

                    List<PhieuXuat> listItem = phieuXuatService.getList();
                    for (int i = 0; i < listItem.size(); i++) {
                        PhieuXuat phieuXuat = listItem.get(i);
                        Row row = sheet.createRow(i + 1);

                        Cell cell0 = row.createCell(0);
                        cell0.setCellValue(phieuXuat.getMaPhieuXuat());
                        cell0.setCellStyle(borderStyle);

                        Cell cell1 = row.createCell(1);
                        cell1.setCellValue(phieuXuat.getMaNhanVien());
                        cell1.setCellStyle(borderStyle);

                        Cell cell2 = row.createCell(2);
                        cell2.setCellValue(phieuXuat.getMaKhachHang());
                        cell2.setCellStyle(borderStyle);

                        Cell cell3 = row.createCell(3);
                        if (phieuXuat.getNgayXuat() != null) {
                            cell3.setCellValue(phieuXuat.getNgayXuat());
                            cell3.setCellStyle(dateStyle);
                        } else {
                            cell3.setCellValue("");
                        }

                        Cell cell4 = row.createCell(4);
                        cell4.setCellValue(phieuXuat.getMaSanPham());
                        cell4.setCellStyle(borderStyle);

                        Cell cell5 = row.createCell(5);
                        cell5.setCellValue(phieuXuat.getSoLuongXuat());
                        cell5.setCellStyle(borderStyle);

                        Cell cell6 = row.createCell(6);
                        cell6.setCellValue(phieuXuat.getThanhTien());
                        cell6.setCellStyle(borderStyle);
                    }

                    for (int i = 0; i < headers.length; i++) {
                        sheet.autoSizeColumn(i);
                    }

                    FileOutputStream out = new FileOutputStream(new File("C:\\Users\\Admin\\Documents\\XuatExcel\\phieu_xuat.xlsx"));
                    workbook.write(out);
                    out.close();

                    JOptionPane.showMessageDialog(null, "Xuất tệp Excel thành công!", "Thông báo", JOptionPane.INFORMATION_MESSAGE);
                } catch (Exception ex) {
                    ex.printStackTrace();
                    JOptionPane.showMessageDialog(null, "Đã xảy ra lỗi: " + ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
                }
            }
        }
        );
    }
}
