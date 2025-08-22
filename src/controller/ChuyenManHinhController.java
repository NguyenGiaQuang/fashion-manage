package controller;

import bean.DanhMucBean;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.util.List;
import javax.swing.JLabel;
import javax.swing.JPanel;
import view.KhachHangJPanel;
import view.NhanVienJPanel;
import view.PhieuNhapJPanel;
import view.PhieuXuatJPanel;
import view.SanPhamJPanel;

/**
 *
 * @author Nguyen Gia Quang
 */
public class ChuyenManHinhController {
    
    private JPanel root;
    private String kindSelected = "";
    
    private List<DanhMucBean> listItem = null;

    public ChuyenManHinhController(JPanel jpnRoot) {
        this.root = jpnRoot;
    }
    
    public void setView(JPanel jpnItem, JLabel jlbItem) {
        kindSelected = "SanPham";
        jpnItem.setBackground(new Color(255, 102, 102));
        jlbItem.setBackground(new Color(255, 102, 102));
        
        root.removeAll();
        root.setLayout(new BorderLayout());
        root.add(new SanPhamJPanel());
        root.validate();
        root.repaint();
    }
    
    public void setEvent(List<DanhMucBean> listItem) {
        this.listItem = listItem;
        for(DanhMucBean item : listItem) {
             item.getJlb().addMouseListener(new LabelEvent(item.getKind(), item.getJpn(), item.getJlb()));
        }
    }
    
    class LabelEvent implements MouseListener {
        
        private JPanel node;
        
        private String kind;
        private JPanel jpnItem;
        private JLabel jlbItem;

        public LabelEvent(String kind, JPanel jpnItem, JLabel jlbItem) {
            this.kind = kind;
            this.jpnItem = jpnItem;
            this.jlbItem = jlbItem;
        }

        @Override
        public void mouseClicked(MouseEvent e) {
            switch (kind) {
                case "SanPham":
                    node = new SanPhamJPanel();
                    break;
                case "PhieuNhap":
                    node = new PhieuNhapJPanel();
                    break;
                case "PhieuXuat":
                    node = new PhieuXuatJPanel();
                    break;
                case "NhanVien":
                    node = new NhanVienJPanel();
                    break;
                case "KhachHang":
                    node = new KhachHangJPanel();
                    break;
                default:
                    break;
            }
            root.removeAll();
            root.setLayout(new BorderLayout());
            root.add(node);
            root.validate();
            root.repaint();
            setChangeBackground(kind);
        }

        @Override
        public void mousePressed(MouseEvent e) {
            kindSelected = kind;
            jpnItem.setBackground(new Color(255, 153, 153));
            jlbItem.setBackground(new Color(255, 153, 153));
        }

        @Override
        public void mouseReleased(MouseEvent e) {
            
        }

        @Override
        public void mouseEntered(MouseEvent e) {
            jpnItem.setBackground(new Color(255, 102, 102));
            jlbItem.setBackground(new Color(255, 102, 102));
        }

        @Override
        public void mouseExited(MouseEvent e) {
            if(!kindSelected.equalsIgnoreCase(kind)) {
                jpnItem.setBackground(new Color(0, 77, 153));
                jlbItem.setBackground(new Color(0, 77, 153));
            }
        }
        
    }
    
    private void setChangeBackground(String kind) {
        for(DanhMucBean item : listItem) {
            if(item.getKind().equalsIgnoreCase(kind)) {
                item.getJpn().setBackground(new Color(255, 102, 102));
                item.getJlb().setBackground(new Color(255, 102, 102));
            }else {
                item.getJpn().setBackground(new Color(0, 77, 153));
                item.getJlb().setBackground(new Color(0, 77, 153));
            }
        }
    }
}
