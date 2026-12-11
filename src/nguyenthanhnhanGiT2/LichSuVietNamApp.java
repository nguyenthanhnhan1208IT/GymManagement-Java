package nguyenthanhnhanGiT2;


import javax.swing.*;
import java.awt.*;

public class LichSuVietNamApp extends JFrame {

    public LichSuVietNamApp() {
        setTitle("Hào Hùng Lịch Sử Việt Nam - Phiên Bản Java");
        setSize(1050, 680);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // 1. THANH TIÊU ĐỀ TRÊN CÙNG
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(new Color(139, 0, 0));
        headerPanel.setPreferredSize(new Dimension(WIDTH, 70));
        headerPanel.setLayout(new CenterLayout());
        
        JLabel titleLabel = new JLabel("LỊCH SỬ VIỆT NAM - NIỀM TỰ HÀO DÂN TỘC");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 22));
        titleLabel.setForeground(new Color(255, 215, 0)); 
        headerPanel.add(titleLabel);
        add(headerPanel, BorderLayout.NORTH);

        // 2. THANH MENU BÊN TRÁI
        JPanel menuPanel = new JPanel();
        menuPanel.setBackground(new Color(240, 235, 220));
        menuPanel.setPreferredSize(new Dimension(250, HEIGHT));
        menuPanel.setLayout(new GridLayout(6, 1, 5, 5));
        menuPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        String[] categories = {
            "★ Trang Chủ Lịch Sử",
            "★ Bác Hồ Tại Nhà Sàn",
            "★ Thời Kỳ Hùng Vương",
            "★ Chiến Thắng Điện Biên",
            "★ Đại Thắng Mùa Xuân"
        };

        for (String cat : categories) {
            JButton btn = new JButton(cat);
            btn.setFont(new Font("Arial", Font.BOLD, 14));
            btn.setHorizontalAlignment(SwingConstants.LEFT);
            btn.setBackground(Color.WHITE);
            btn.setFocusPainted(false);
            menuPanel.add(btn);
        }
        add(menuPanel, BorderLayout.WEST);

        // 3. KHU VỰC NỘI DUNG CHÍNH BÊN PHẢI
        JPanel contentPanel = new JPanel();
        contentPanel.setBackground(Color.WHITE);
        contentPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        contentPanel.setLayout(new BorderLayout(25, 20));

        // Tiêu đề bài viết
        JLabel contentTitle = new JLabel("Bác Hồ Làm Việc Tại Nhà Sàn Giản Dị");
        contentTitle.setFont(new Font("Arial", Font.BOLD, 24));
        contentTitle.setForeground(new Color(139, 0, 0));
        contentPanel.add(contentTitle, BorderLayout.NORTH);

        // Chèn Khung hình vẽ minh họa Bác Hồ ngồi làm việc ở nhà sàn
        NhaSanDrawingPanel graphicPanel = new NhaSanDrawingPanel();
        contentPanel.add(graphicPanel, BorderLayout.WEST);

        // Khu vực văn bản chi tiết
        JTextPane textPane = new JTextPane();
        textPane.setContentType("text/html");
        textPane.setEditable(false);
        
        String htmlContent = "<html><body style='font-family:Arial; font-size:13px; color:#333333; line-height:1.7;'>"
            + "<p style='font-size:15px;'>Tại khu di tích Phủ Chủ tịch, ngôi <b>nhà sàn gỗ đơn sơ</b> là nơi Chủ tịch Hồ Chí Minh đã sống và làm việc lâu nhất trong cuộc đời hoạt động cách mạng của Người (từ năm 1958 đến năm 1969).</p>"
            + "<p style='font-size:15px;'>Hình ảnh Bác Hồ ngồi làm việc bên chiếc bàn gỗ mộc mạc, bên ô cửa sổ lộng gió của ngôi nhà gác gỗ, hướng tầm mắt ra khu vườn xanh mát và ao cá đã trở thành biểu tượng trường tồn về <b>lối sống giản dị, thanh cao</b> hết lòng vì nước vì dân.</p>"
            + "<div style='border-left: 4px solid #FFD700; padding-left: 15px; font-style: italic; background-color: #FDFBF7; margin-top:25px; padding-top:10px; padding-bottom:10px;'>"
            + "<i style='font-size:14px; color:#555;'>"
            + "\"Nhà gác đơn sơ, một góc vườn<br>"
            + "Gỗ thường mộc mạc, chẳng mùi sơn...<br>"
            + "Giường mây chiếu cói, đơn chăn gối<br>"
            + "Tủ nhỏ, vừa treo mấy áo sờn...\"</i><br>"
            + "<span style='font-size:11px; font-weight:bold; color:#8B0000;'>- Trích thơ Tố Hữu</span>"
            + "</div>"
            + "</body></html>";
            
        textPane.setText(htmlContent);
        
        JScrollPane scrollPane = new JScrollPane(textPane);
        scrollPane.setBorder(null);
        contentPanel.add(scrollPane, BorderLayout.CENTER);

        add(contentPanel, BorderLayout.CENTER);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new LichSuVietNamApp().setVisible(true);
        });
    }
}

// KHỐI ĐỒ HỌA: Tự động vẽ bức tranh Bác Hồ làm việc ở nhà sàn
class NhaSanDrawingPanel extends JPanel {
    public NhaSanDrawingPanel() {
        setPreferredSize(new Dimension(420, 400));
        setBackground(new Color(235, 245, 235)); // Màu nền thiên nhiên xanh mát
        setBorder(BorderFactory.createLineBorder(new Color(139, 0, 0), 2));
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // 1. Vẽ bầu trời và cây cối phía sau nhà sàn
        g2.setColor(new Color(175, 215, 245)); // Bầu trời trong xanh
        g2.fillRect(10, 10, 400, 200);
        
        g2.setColor(new Color(34, 139, 34)); // Các bụi cây cỏ xa
        g2.fillOval(-20, 130, 200, 100);
        g2.fillOval(120, 100, 250, 120);
        g2.fillOval(300, 120, 150, 100);

        // 2. Vẽ Ngôi Nhà Sàn Gỗ của Bác
        // Các cột móng nhà sàn
        g2.setColor(new Color(92, 51, 23)); // Màu gỗ nâu đậm
        g2.fillRect(60, 180, 12, 180);
        g2.fillRect(140, 180, 12, 180);
        g2.fillRect(260, 180, 12, 180);
        g2.fillRect(340, 180, 12, 180);

        // Sàn nhà gác tầng 2
        g2.fillRect(40, 170, 340, 15);

        // Thân nhà sàn tầng thượng
        g2.setColor(new Color(139, 90, 43)); // Màu gỗ sáng hơn làm tường nhà
        g2.fillRect(50, 80, 320, 90);

        // Mái ngói nhà sàn
        g2.setColor(new Color(165, 42, 42)); // Mái ngói nâu đỏ
        int[] xPoints = {30, 210, 390};
        int[] yPoints = {80, 35, 80};
        g2.fillPolygon(xPoints, yPoints, 3);

        // 3. Vẽ ô cửa sổ lớn nơi Bác ngồi làm việc
        g2.setColor(new Color(255, 250, 240)); // Ánh sáng cửa sổ
        g2.fillRect(80, 95, 90, 60);
        g2.setColor(new Color(92, 51, 23)); // Khung cửa sổ
        g2.drawRect(80, 95, 90, 60);
        g2.drawLine(125, 95, 125, 155);

        // 4. MÔ PHỎNG BÁC HỒ ĐANG LÀM VIỆC BÊN BÀN
        // Chiếc bàn làm việc đặt cạnh cửa sổ
        g2.setColor(new Color(74, 38, 15));
        g2.fillRect(85, 135, 55, 20);
        // Chồng tài liệu, sách báo trên bàn
        g2.setColor(Color.WHITE);
        g2.fillRect(95, 128, 20, 8);
        g2.setColor(Color.LIGHT_GRAY);
        g2.drawRect(95, 128, 20, 8);

        // Dáng Bác Hồ đang ngồi làm việc (Phối đồ họa tối giản trang trọng)
        g2.setColor(new Color(210, 180, 140)); // Khuôn mặt/Đầu Bác
        g2.fillOval(135, 105, 16, 18);
        g2.setColor(new Color(245, 245, 245)); // Bộ quần áo kaki trắng/bạc của Bác
        g2.fillRect(130, 123, 28, 32); 
        g2.setColor(Color.WHITE); // Mái tóc cụ Hồ
        g2.fillOval(134, 103, 16, 6);

        // 5. Cảnh quan sân vườn mặt đất & Ao cá trước nhà sàn
        g2.setColor(new Color(85, 107, 47)); // Thảm cỏ xanh mướt trước nhà
        g2.fillRect(10, 320, 400, 70);

        // Ao cá Bác Hồ
        g2.setColor(new Color(64, 224, 208)); // Làn nước ao màu xanh ngọc
        g2.fillOval(30, 340, 360, 60);
        
        // Vẽ vài chú cá vàng đang bơi dưới ao
        g2.setColor(Color.ORANGE);
        g2.fillOval(120, 360, 12, 6);
        g2.fillOval(240, 355, 14, 7);
        g2.fillOval(180, 370, 10, 5);

        // Nhãn ghi chú bức ảnh bên dưới góc tranh
        g2.setColor(new Color(50, 50, 50));
        g2.setFont(new Font("Arial", Font.ITALIC, 12));
        g2.drawString("Tranh mô phỏng: Bác Hồ làm việc tại Nhà Sàn", 80, 310);
    }
}

class CenterLayout implements LayoutManager {
    @Override public void addLayoutComponent(String name, Component comp) {}
    @Override public void removeLayoutComponent(Component comp) {}
    @Override public Dimension preferredLayoutSize(Container parent) { return parent.getPreferredSize(); }
    @Override public Dimension minimumLayoutSize(Container parent) { return parent.getMinimumSize(); }
    @Override public void layoutContainer(Container parent) {
        int ncomponents = parent.getComponentCount();
        if (ncomponents == 0) return;
        Component c = parent.getComponent(0);
        Dimension d = c.getPreferredSize();
        int x = (parent.getWidth() - d.width) / 2;
        int y = (parent.getHeight() - d.height) / 2;
        c.setBounds(x, y, d.width, d.height);
    }
}
