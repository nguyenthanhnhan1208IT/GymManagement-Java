package nguyenthanhnhanGiT2;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

// 1. Lớp dữ liệu khung giờ
class KhungGio {
    private int gioBatDau;
    private boolean daDat;
    private String tenKhachHang;
    private String soDienThoai;

    public KhungGio(int gioBatDau) {
        this.gioBatDau = gioBatDau;
        this.daDat = false;
        this.tenKhachHang = "";
        this.soDienThoai = "";
    }

    public int getGioBatDau() { return gioBatDau; }
    public boolean isDaDat() { return daDat; }
    public String getTenKhachHang() { return tenKhachHang; }
    public String getSoDienThoai() { return soDienThoai; }

    public void datSan(String tenKhachHang, String soDienThoai) {
        this.daDat = true;
        this.tenKhachHang = tenKhachHang;
        this.soDienThoai = soDienThoai;
    }

    public void huySan() {
        this.daDat = false;
        this.tenKhachHang = "";
        this.soDienThoai = "";
    }
}

// 2. Lớp giao diện chính kế thừa JFrame (Java Swing)
public class HeThongDatSan extends JFrame {
    private List<KhungGio> danhSachKhungGio;
    private List<JButton> danhSachNutBam;
    private JLabel lblThongKe;

    public HeThongDatSan() {
        // Khởi tạo dữ liệu từ 9h sáng đến 9h tối (21h)
        danhSachKhungGio = new ArrayList<>();
        danhSachNutBam = new ArrayList<>();
        for (int gio = 9; gio < 21; gio++) {
            danhSachKhungGio.add(new KhungGio(gio));
        }

        // Cấu hình cửa sổ chính
        setTitle("Hệ Thống Quản Lý Đặt Sân Thể Thao (09:00 - 21:00)");
        setSize(800, 520);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Hiển thị cửa sổ ở giữa màn hình
        setLayout(new BorderLayout(10, 10));

        // --- PHẦN TRÊN: TIÊU ĐỀ ---
        JPanel pnlHeader = new JPanel(new GridLayout(2, 1));
        pnlHeader.setBackground(new Color(33, 47, 61));
        pnlHeader.setBorder(BorderFactory.createEmptyBorder(15, 10, 15, 10));

        JLabel lblTitle = new JLabel("QUẢN LÝ ĐẶT SÂN BÓNG ĐÁ MINI SỐ 1", SwingConstants.CENTER);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 22));
        lblTitle.setForeground(Color.WHITE);

        lblThongKe = new JLabel("Trạng thái: Còn trống 12/12 khung giờ", SwingConstants.CENTER);
        lblThongKe.setFont(new Font("Arial", Font.PLAIN, 15));
        lblThongKe.setForeground(new Color(171, 235, 198));

        pnlHeader.add(lblTitle);
        pnlHeader.add(lblThongKe);
        add(pnlHeader, BorderLayout.NORTH);

        // --- PHẦN GIỮA: LƯỚI 12 KHUNG GIỜ (3 hàng x 4 cột) ---
        JPanel pnlGrid = new JPanel(new GridLayout(3, 4, 15, 15));
        pnlGrid.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
        pnlGrid.setBackground(new Color(244, 246, 247));

        for (KhungGio kg : danhSachKhungGio) {
            JButton btn = new JButton();
            btn.setFont(new Font("Arial", Font.BOLD, 13));
            btn.setFocusPainted(false);
            btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
            
            // Gắn sự kiện khi click vào từng ô khung giờ
            btn.addActionListener(e -> xuLyClickKhungGio(kg, btn));
            
            danhSachNutBam.add(btn);
            capNhatGiaoDienNut(kg, btn);
            pnlGrid.add(btn);
        }
        add(pnlGrid, BorderLayout.CENTER);

        // --- PHẦN DƯỚI: CHÚ THÍCH ---
        JPanel pnlFooter = new JPanel();
        pnlFooter.setBackground(new Color(234, 236, 238));
        JLabel lblHuongDan = new JLabel("Hướng dẫn: Bấm trực tiếp vào ô khung giờ để ĐẶT SÂN hoặc HỦY LỊCH");
        lblHuongDan.setFont(new Font("Arial", Font.ITALIC, 13));
        pnlFooter.add(lblHuongDan);
        add(pnlFooter, BorderLayout.SOUTH);
    }

    // Xử lý sự kiện khi người dùng bấm vào một khung giờ
    private void xuLyClickKhungGio(KhungGio kg, JButton btn) {
        String khungThoiGian = String.format("%02d:00 - %02d:00", kg.getGioBatDau(), kg.getGioBatDau() + 1);

        if (!kg.isDaDat()) {
            // Form nhập thông tin đặt sân
            JTextField txtTen = new JTextField();
            JTextField txtSdt = new JTextField();
            Object[] message = {
                "Khung giờ chọn: " + khungThoiGian,
                "Tên khách hàng:", txtTen,
                "Số điện thoại:", txtSdt
            };

            int option = JOptionPane.showConfirmDialog(this, message, "Đặt Sân Mới", JOptionPane.OK_CANCEL_OPTION);
            if (option == JOptionPane.OK_OPTION) {
                String ten = txtTen.getText().trim();
                String sdt = txtSdt.getText().trim();

                if (ten.isEmpty() || sdt.isEmpty()) {
                    JOptionPane.showMessageDialog(this, "Vui lòng nhập đầy đủ Tên và Số điện thoại!", "Cảnh báo", JOptionPane.WARNING_MESSAGE);
                } else {
                    kg.datSan(ten, sdt);
                    capNhatGiaoDienNut(kg, btn);
                    capNhatThongKe();
                    JOptionPane.showMessageDialog(this, "Đặt sân thành công khung " + khungThoiGian + "!");
                }
            }
        } else {
            // Hộp thoại xem thông tin & xác nhận hủy sân
            String thongTin = String.format(
                "Khung giờ: %s\nKhách hàng: %s\nSố điện thoại: %s\n\nBạn có muốn HỦY lịch đặt này không?",
                khungThoiGian, kg.getTenKhachHang(), kg.getSoDienThoai()
            );
            int confirm = JOptionPane.showConfirmDialog(this, thongTin, "Thông Tin Đặt Sân", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
            if (confirm == JOptionPane.YES_OPTION) {
                kg.huySan();
                capNhatGiaoDienNut(kg, btn);
                capNhatThongKe();
                JOptionPane.showMessageDialog(this, "Đã hủy lịch đặt khung " + khungThoiGian + "!");
            }
        }
    }

    // Đổi màu và chữ hiển thị trên nút bấm theo trạng thái
    private void capNhatGiaoDienNut(KhungGio kg, JButton btn) {
        String thoiGian = String.format("%02d:00 - %02d:00", kg.getGioBatDau(), kg.getGioBatDau() + 1);
        if (kg.isDaDat()) {
            btn.setBackground(new Color(231, 76, 60)); // Màu đỏ
            btn.setForeground(Color.WHITE);
            btn.setText("<html><center>" + thoiGian + "<br><br>ĐÃ ĐẶT<br>(" + kg.getTenKhachHang() + ")</center></html>");
        } else {
            btn.setBackground(new Color(46, 204, 113)); // Màu xanh lá
            btn.setForeground(Color.WHITE);
            btn.setText("<html><center>" + thoiGian + "<br><br>CÒN TRỐNG</center></html>");
        }
    }

    // Cập nhật số lượng sân trống trên thanh tiêu đề
    private void capNhatThongKe() {
        int trong = 0;
        for (KhungGio kg : danhSachKhungGio) {
            if (!kg.isDaDat()) trong++;
        }
        lblThongKe.setText("Trạng thái: Còn trống " + trong + "/12 khung giờ");
    }

    // Hàm main khởi chạy giao diện
    public static void main(String[] args) {
        // Cài đặt giao diện mượt mà theo hệ điều hành
        try {
            UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
        } catch (Exception ignored) {}

        SwingUtilities.invokeLater(() -> {
            new HeThongDatSan().setVisible(true);
        });
    }
}
