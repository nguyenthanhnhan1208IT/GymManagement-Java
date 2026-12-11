package nguyenthanhnhanGiT2;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class SalesApp extends JFrame {

    private final Color SHOPEE_ORANGE = new Color(238, 77, 45);
    private final Color BACKGROUND_GRAY = new Color(245, 245, 245);
    private final Color TEXT_DARK = new Color(34, 34, 34);
    private final Color PRICE_RED = new Color(238, 77, 45); 

    private JLabel lblCartIcon;
    private int totalCartCount = 0; 

    public SalesApp() {
        setTitle("Shopee - Mua Sắm Online Giao Diện Swing");
        setSize(450, 750); 
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        getContentPane().setBackground(BACKGROUND_GRAY);

        JPanel headerPanel = new JPanel(new BorderLayout(10, 0));
        headerPanel.setBackground(SHOPEE_ORANGE);
        headerPanel.setBorder(new EmptyBorder(12, 15, 12, 15));

        JTextField txtSearch = new JTextField(" Tìm kiếm trên Shopee...");
        txtSearch.setFont(new Font("Arial", Font.PLAIN, 14));
        txtSearch.setForeground(Color.GRAY);
        txtSearch.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
        headerPanel.add(txtSearch, BorderLayout.CENTER);

        lblCartIcon = new JLabel("🛒 Giỏ hàng (0)", JLabel.CENTER);
        lblCartIcon.setFont(new Font("Arial", Font.BOLD, 13));
        lblCartIcon.setForeground(Color.WHITE);
        lblCartIcon.setCursor(new Cursor(Cursor.HAND_CURSOR));
        headerPanel.add(lblCartIcon, BorderLayout.EAST);

        add(headerPanel, BorderLayout.NORTH);
                		}
    JPanel mainContent = new JPanel();
    mainContent.setLayout(new BoxLayout(mainContent, BoxLayout.Y_AXIS));
    mainContent.setBackground(BACKGROUND_GRAY);

    JPanel bannerPanel = new JPanel(new BorderLayout());
    bannerPanel.setBackground(new Color(254, 215, 0)); 
    bannerPanel.setPreferredSize(new Dimension(450, 120));
    bannerPanel.setMaximumSize(new Dimension(450, 120));
    JLabel lblBannerText = new JLabel("⚡ SIÊU SALE NGÀY ĐÔI - GIẢM ĐẾN 50% ⚡", JLabel.CENTER);
    lblBannerText.setFont(new Font("Arial", Font.BOLD, 16));
    lblBannerText.setForeground(SHOPEE_ORANGE);
    bannerPanel.add(lblBannerText, BorderLayout.CENTER);
    mainContent.add(bannerPanel);
    mainContent.add(Box.createVerticalStrut(10)); 

    JPanel quickMenuPanel = new JPanel(new GridLayout(1, 4, 10, 10));
    quickMenuPanel.setBackground(Color.WHITE);
    quickMenuPanel.setBorder(new EmptyBorder(15, 10, 15, 10));
    quickMenuPanel.setMaximumSize(new Dimension(450, 80));

    quickMenuPanel.add(createMenuIcon("🚚", "Freeship Xtra"));
    quickMenuPanel.add(createMenuIcon("🪙", "Săn Xu"));
    quickMenuPanel.add(createMenuIcon("🎁", "Mã Giảm Giá"));
    quickMenuPanel.add(createMenuIcon("📺", "Shopee Live"));
    mainContent.add(quickMenuPanel);
    mainContent.add(Box.createVerticalStrut(10));

    JPanel titlePanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
    titlePanel.setBackground(Color.WHITE);
    titlePanel.setMaximumSize(new Dimension(450, 40));
    JLabel lblSectionTitle = new JLabel(" GỢI Ý HÔM NAY");
    lblSectionTitle.setFont(new Font("Arial", Font.BOLD, 14));
    lblSectionTitle.setForeground(SHOPEE_ORANGE);
    titlePanel.add(lblSectionTitle);
    mainContent.add(titlePanel);

    JPanel productGrid = new JPanel(new GridLayout(0, 2, 10, 10));
    productGrid.setBackground(BACKGROUND_GRAY);
    productGrid.setBorder(new EmptyBorder(5, 5, 5, 5));

    productGrid.add(createProductCard("Áo thun Unisex tay lỡ Form rộng chất Cotton cao cấp", "69.000đ", "Đã bán 12,5k"));
    productGrid.add(createProductCard("Giày Sneaker thể thao nam nữ Ulzzang đế cao", "199.000đ", "Đã bán 3,2k"));
    productGrid.add(createProductCard("Bình nước giữ nhiệt 900ml chất liệu inox 304", "85.000đ", "Đã bán 8,9k"));
    productGrid.add(createProductCard("Ốp lưng iPhone chống bẩn trơn màu thời trang", "15.000đ", "Đã bán 99k"));
    productGrid.add(createProductCard("Tai nghe Bluetooth không dây bass trầm cực ấm", "129.000đ", "Đã bán 5,1k"));
    productGrid.add(createProductCard("Sạc dự phòng 20000mAh hỗ trợ sạc siêu nhanh", "250.000đ", "Đã bán 2,7k"));

    mainContent.add(productGrid);

    JScrollPane scrollPane = new JScrollPane(mainContent);
    scrollPane.setBorder(null);
    scrollPane.getVerticalScrollBar().setUnitIncrement(16); 
    add(scrollPane, BorderLayout.CENTER);
    JPanel bottomNav = new JPanel(new GridLayout(1, 4));
    bottomNav.setBackground(Color.WHITE);
    bottomNav.setBorder(BorderFactory.createMatteBorder(1, 0, 0, 0, Color.LIGHT_GRAY));
    bottomNav.setPreferredSize(new Dimension(450, 55));

    bottomNav.add(createNavButton("🏠", "Gợi ý", SHOPEE_ORANGE));
    bottomNav.add(createNavButton("🎥", "Live", TEXT_DARK));
    bottomNav.add(createNavButton("🔔", "Thông báo", TEXT_DARK));
    bottomNav.add(createNavButton("👤", "Tôi", TEXT_DARK));

    add(bottomNav, BorderLayout.SOUTH);
    
    lblCartIcon.addMouseListener(new MouseAdapter() {
        @Override
        public void mouseClicked(MouseEvent e) {
            JOptionPane.showMessageDialog(SalesApp.this, 
                "Bạn đang có " + totalCartCount + " sản phẩm trong giỏ hàng shopee!", 
                "Giỏ hàng", JOptionPane.INFORMATION_MESSAGE);
        }
    });
}

private JPanel createMenuIcon(String emoji, String title) {
    JPanel panel = new JPanel(new BorderLayout(0, 5));
    panel.setBackground(Color.WHITE);
    JLabel lblIcon = new JLabel(emoji, JLabel.CENTER);
    lblIcon.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 20));
    JLabel lblTitle = new JLabel(title, JLabel.CENTER);
    lblTitle.setFont(new Font("Arial", Font.PLAIN, 11));
    lblTitle.setForeground(TEXT_DARK);
    panel.add(lblIcon, BorderLayout.CENTER);
    panel.add(lblTitle, BorderLayout.SOUTH);
    panel.setCursor(new Cursor(Cursor.HAND_CURSOR));
    return panel;
}

private JPanel createProductCard(String name, String price, String sold) {
    JPanel card = new JPanel();
    card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
    card.setBackground(Color.WHITE);
    card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(230, 230, 230), 1), new EmptyBorder(8, 8, 8, 8)
    ));
    card.setCursor(new Cursor(Cursor.HAND_CURSOR));

    JLabel lblImgPlaceholder = new JLabel("🛍️ Ảnh Sản Phẩm", JLabel.CENTER);
    lblImgPlaceholder.setAlignmentX(Component.CENTER_ALIGNMENT);
    lblImgPlaceholder.setFont(new Font("Arial", Font.ITALIC, 13));
    lblImgPlaceholder.setForeground(Color.LIGHT_GRAY);
    lblImgPlaceholder.setPreferredSize(new Dimension(180, 140));
    lblImgPlaceholder.setOpaque(true);
    lblImgPlaceholder.setBackground(new Color(248, 248, 248));

    JLabel lblName = new JLabel("<html><body style='width: 130px;'>" + name + "</body></html>");
    lblName.setFont(new Font("Arial", Font.PLAIN, 13));
    lblName.setForeground(TEXT_DARK);
    lblName.setAlignmentX(Component.LEFT_ALIGNMENT);

    JPanel infoPanel = new JPanel(new BorderLayout());
    infoPanel.setBackground(Color.WHITE);
    infoPanel.setAlignmentX(Component.LEFT_ALIGNMENT);

    JLabel lblPrice = new JLabel(price);
    lblPrice.setFont(new Font("Arial", Font.BOLD, 14));
    lblPrice.setForeground(PRICE_RED);

    JLabel lblSold = new JLabel(sold);
    lblSold.setFont(new Font("Arial", Font.PLAIN, 10));
    lblSold.setForeground(Color.GRAY);

    infoPanel.add(lblPrice, BorderLayout.WEST);
    infoPanel.add(lblSold, BorderLayout.EAST);

    card.add(lblImgPlaceholder);
    card.add(Box.createVerticalStrut(8));
    card.add(lblName);
    card.add(Box.createVerticalStrut(10));
    card.add(infoPanel);

    card.addMouseListener(new MouseAdapter() {
        @Override
        public void mouseEntered(MouseEvent e) {
            card.setBorder(BorderFactory.createLineBorder(SHOPEE_ORANGE, 1));
        }
        @Override
        public void mouseExited(MouseEvent e) {
            card.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(new Color(230, 230, 230), 1), new EmptyBorder(8, 8, 8, 8)
            ));
        }
        @Override
        public void mouseClicked(MouseEvent e) {
            int response = JOptionPane.showConfirmDialog(SalesApp.this, 
                    "Bạn có muốn thêm sản phẩm:\n\"" + name + "\" vào giỏ hàng không?", 
                    "Xác nhận mua hàng", JOptionPane.YES_NO_OPTION);
            if (response == JOptionPane.YES_OPTION) {
                totalCartCount++;
                lblCartIcon.setText("🛒 Giỏ hàng (" + totalCartCount + ")");
            }
        }
    });
    return card;
}

private JPanel createNavButton(String emoji, String title, Color color) {
    JPanel btn = new JPanel(new BorderLayout(0, 2));
    btn.setBackground(Color.WHITE);
    btn.setBorder(new EmptyBorder(6, 0, 4, 0));
    JLabel icon = new JLabel(emoji, JLabel.CENTER);
    icon.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 18));
    icon.setForeground(color);
    JLabel text = new JLabel(title, JLabel.CENTER);
    text.setFont(new Font("Arial", Font.PLAIN, 11));
    text.setForeground(color);
    btn.add(icon, BorderLayout.CENTER);
    btn.add(text, BorderLayout.SOUTH);
    btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
    return btn;
}

public static void main(String[] args) {
    SwingUtilities.invokeLater(() -> new SalesApp().setVisible(true));
}
}
