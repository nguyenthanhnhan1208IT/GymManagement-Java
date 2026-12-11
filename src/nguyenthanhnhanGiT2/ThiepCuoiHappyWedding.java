package nguyenthanhnhanGiT2;

import javax.swing.*;
import java.awt.*;
import java.awt.geom.Path2D;
import java.util.ArrayList;
import java.util.List;

// 1. Panel tùy chỉnh vẽ hình trái tim đập ở trên đầu thiệp
class HeartAnimationPanel extends JPanel {
    private double scale = 1.0;
    private boolean growing = true;

    public HeartAnimationPanel() {
        setPreferredSize(new Dimension(800, 140));
        setBackground(new Color(255, 240, 245)); // Nền hồng phấn nhẹ

        // Timer tạo hiệu ứng trái tim đập mỗi 40ms
        Timer timer = new Timer(40, e -> {
            if (growing) {
                scale += 0.015;
                if (scale >= 1.18) growing = false;
            } else {
                scale -= 0.015;
                if (scale <= 0.95) growing = true;
            }
            repaint();
        });
        timer.start();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        int centerX = getWidth() / 2;
        int centerY = getHeight() / 2 + 10;

        // Vẽ trái tim bằng đường cong Bezier
        g2d.translate(centerX, centerY);
        g2d.scale(scale, scale);

        Path2D heart = new Path2D.Double();
        heart.moveTo(0, -15);
        heart.curveTo(-25, -45, -60, -10, 0, 35);
        heart.curveTo(60, -10, 25, -45, 0, -15);

        g2d.setColor(new Color(220, 20, 60)); // Đỏ thẫm sang trọng
        g2d.fill(heart);
    }
}

// 2. Cửa sổ giao diện chính của Thiệp Cưới
public class ThiepCuoiHappyWedding extends JFrame {
    private DefaultListModel<String> listModelLoiChuc;
    private List<String> danhSachKhachThamDu;
    private JLabel lblSoKhach;

    public ThiepCuoiHappyWedding() {
        listModelLoiChuc = new DefaultListModel<>();
        danhSachKhachThamDu = new ArrayList<>();

        // Thêm sẵn vài lời chúc mẫu
        listModelLoiChuc.addElement("💖 Duy Phú : Chúc hai bạn trăm năm hạnh phúc, sớm có tin vui nhé!");
        listModelLoiChuc.addElement("🥂 Hoàng Nam: Chúc mừng ngày trọng đại của đôi bạn trẻ!");

        // Cấu hình cửa sổ
        setTitle("Happy Wedding - Thiệp Mời Trực Tuyến");
        setSize(820, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // --- PHẦN 1: TRÁI TIM ĐẬP & TIÊU ĐỀ ---
        JPanel pnlTop = new JPanel(new BorderLayout());
        pnlTop.setBackground(new Color(255, 240, 245));
        pnlTop.add(new HeartAnimationPanel(), BorderLayout.NORTH);

        JLabel lblHappyWedding = new JLabel("HAPPY WEDDING", SwingConstants.CENTER);
        lblHappyWedding.setFont(new Font("Serif", Font.BOLD | Font.ITALIC, 36));
        lblHappyWedding.setForeground(new Color(184, 134, 11)); // Màu vàng đồng (Gold)
        lblHappyWedding.setBorder(BorderFactory.createEmptyBorder(0, 0, 15, 0));
        pnlTop.add(lblHappyWedding, BorderLayout.CENTER);

        add(pnlTop, BorderLayout.NORTH);

        // --- PHẦN 2: THÔNG TIN CÔ DÂU CHÚ RỂ & SỰ KIỆN ---
        JPanel pnlCenter = new JPanel(new GridLayout(1, 2, 15, 0));
        pnlCenter.setBackground(new Color(255, 250, 250));
        pnlCenter.setBorder(BorderFactory.createEmptyBorder(15, 25, 15, 25));

        // Khung bên trái: Thông tin lễ cưới
        JPanel pnlThongTin = new JPanel();
        pnlThongTin.setLayout(new BoxLayout(pnlThongTin, BoxLayout.Y_AXIS));
        pnlThongTin.setBackground(Color.WHITE);
        pnlThongTin.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(218, 165, 32), 2),
                BorderFactory.createEmptyBorder(20, 20, 20, 20)
        ));

        JLabel lblTenDoiUyenUong = new JLabel("<html><center><font size='5' color='#8B0000'>CHÚ RỂ & CÔ DÂU</font><br><br>" +
                "<font size='6' color='#B8860B'><b>Văn Nam  &  Duy Phú </b></font></center></html>");
        lblTenDoiUyenUong.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel lblChiTiet = new JLabel("<html><center><br>Trân trọng kính mời bạn đến dự buổi tiệc chung vui<br>" +
                "cùng gia đình chúng tôi vào lúc:<br><br>" +
                "<b>⏰ 18:00 - Chủ Nhật, Ngày 20/12/2026</b><br><br>" +
                "<b>📍 Trung Tâm Tiệc Cưới Grand Palace</b><br>" +
                "Số 123 Đường Bạch Đằng, Quận Hải Châu, Đà Nẵng</center></html>");
        lblChiTiet.setFont(new Font("SansSerif", Font.PLAIN, 14));
        lblChiTiet.setAlignmentX(Component.CENTER_ALIGNMENT);

        lblSoKhach = new JLabel("🎉 Đã có 78 khách xác nhận tham dự");
        lblSoKhach.setFont(new Font("SansSerif", Font.BOLD, 13));
        lblSoKhach.setForeground(new Color(46, 139, 87));
        lblSoKhach.setAlignmentX(Component.CENTER_ALIGNMENT);
        lblSoKhach.setBorder(BorderFactory.createEmptyBorder(25, 0, 0, 0));

        pnlThongTin.add(lblTenDoiUyenUong);
        pnlThongTin.add(lblChiTiet);
        pnlThongTin.add(lblSoKhach);

        // Khung bên phải: Sổ lưu bút lời chúc
        JPanel pnlLoiChuc = new JPanel(new BorderLayout(5, 10));
        pnlLoiChuc.setBackground(Color.WHITE);
        pnlLoiChuc.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(218, 165, 32), 2),
                BorderFactory.createEmptyBorder(15, 15, 15, 15)
        ));

        JLabel lblTieuDeChuc = new JLabel("💌 SỔ LƯU BÚT CHÚC PHÚC", SwingConstants.CENTER);
        lblTieuDeChuc.setFont(new Font("SansSerif", Font.BOLD, 15));
        lblTieuDeChuc.setForeground(new Color(199, 21, 133));

        JList<String> jListLoiChuc = new JList<>(listModelLoiChuc);
        jListLoiChuc.setFont(new Font("SansSerif", Font.PLAIN, 13));
        jListLoiChuc.setBackground(new Color(255, 248, 250));
        JScrollPane scrollPane = new JScrollPane(jListLoiChuc);

        pnlLoiChuc.add(lblTieuDeChuc, BorderLayout.NORTH);
        pnlLoiChuc.add(scrollPane, BorderLayout.CENTER);

        pnlCenter.add(pnlThongTin);
        pnlCenter.add(pnlLoiChuc);
        add(pnlCenter, BorderLayout.CENTER);

        // --- PHẦN 3: CÁC NÚT TƯƠNG TÁC ---
        JPanel pnlBottom = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 15));
        pnlBottom.setBackground(new Color(255, 240, 245));

        JButton btnGuiLoiChuc = new JButton("✍️ Gửi Lời Chúc & Xác Nhận Tham Dự");
        btnGuiLoiChuc.setFont(new Font("SansSerif", Font.BOLD, 14));
        btnGuiLoiChuc.setBackground(new Color(219, 112, 147));
        btnGuiLoiChuc.setForeground(Color.WHITE);
        btnGuiLoiChuc.setFocusPainted(false);
        btnGuiLoiChuc.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnGuiLoiChuc.setPreferredSize(new Dimension(300, 40));

        btnGuiLoiChuc.addActionListener(e -> moFormGuiLoiChuc());

        pnlBottom.add(btnGuiLoiChuc);
        add(pnlBottom, BorderLayout.SOUTH);
    }

    // Hộp thoại nhập lời chúc và xác nhận tham dự
    private void moFormGuiLoiChuc() {
        JTextField txtTen = new JTextField();
        JTextArea txtLoiChuc = new JTextArea(3, 20);
        txtLoiChuc.setLineWrap(true);
        txtLoiChuc.setWrapStyleWord(true);
        JCheckBox chkThamDu = new JCheckBox("Tôi chắc chắn sẽ đến chung vui!", true);

        Object[] form = {
                "Tên của bạn:", txtTen,
                "Lời chúc gửi đến Cô Dâu & Chú Rể:", new JScrollPane(txtLoiChuc),
                chkThamDu
        };

        int result = JOptionPane.showConfirmDialog(this, form, "Gửi Lời Chúc Mừng", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        if (result == JOptionPane.OK_OPTION) {
            String ten = txtTen.getText().trim();
            String loiChuc = txtLoiChuc.getText().trim();

            if (ten.isEmpty() || loiChuc.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Bạn vui lòng nhập tên và lời chúc nhé!", "Nhắc nhở", JOptionPane.WARNING_MESSAGE);
                return;
            }

            listModelLoiChuc.addElement("💐 " + ten + ": " + loiChuc);
            if (chkThamDu.isSelected()) {
                danhSachKhachThamDu.add(ten);
                int tongKhach = 2 + danhSachKhachThamDu.size();
                lblSoKhach.setText("🎉 Đã có " + tongKhach + " khách xác nhận tham dự");
            }
            JOptionPane.showMessageDialog(this, "Cảm ơn " + ten + " đã gửi lời chúc tốt đẹp!");
        }
    }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
        } catch (Exception ignored) {}

        SwingUtilities.invokeLater(() -> {
            new ThiepCuoiHappyWedding().setVisible(true);
        });
    }
}
