package nguyenthanhnhanGiT2;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;

// ==========================================
// LỚP CHÍNH KHỞI TẠO ỨNG DỤNG (CỬA SỔ CHÍNH - LỚP PUBLIC DUY NHẤT)
// ==========================================
public class BachHoaXanh extends JFrame {

    public BachHoaXanh() {
        this.setTitle("Hệ Thống Bách Hóa Xanh Thu Nhỏ");
        this.setSize(850, 550);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLocationRelativeTo(null);
        
        // Thêm Panel giao diện bán hàng vào cửa sổ
        this.add(new MainStorePanel());
        this.setVisible(true);
    }

    // Hàm main bắt buộc để kích hoạt nút RUN trong Eclipse công cụ
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new BachHoaXanh());
    }
}

// ==========================================
// ĐỐI TƯỢNG HÀNG HÓA (PRODUCT MODEL - ĐÃ BỎ TỪ KHÓA PUBLIC)
// ==========================================
class Item {
    int id;
    String name;
    int price;
    Color colorTag; // Dùng màu sắc tượng trưng thay cho ảnh mạng tránh bị lỗi tải chậm

    public Item(int id, String name, int price, Color colorTag) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.colorTag = colorTag;
    }
}

// ==========================================
// PANEL GIAO DIỆN CHÍNH CỦA CỬA HÀNG (ĐÃ BỎ TỪ KHÓA PUBLIC)
// ==========================================
class MainStorePanel extends JPanel {
    private List<Item> storeItems = new ArrayList<>();
    private List<Item> cartItems = new ArrayList<>();
    
    private DefaultListModel<String> cartListModel;
    private JList<String> cartJList;
    private JLabel lblTotal;
    private int totalPrice = 0;

    public MainStorePanel() {
        this.setLayout(new BorderLayout(15, 15));
        this.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        this.setBackground(new Color(240, 245, 240));

        // Khởi tạo danh mục hàng hóa đặc trưng của Bách Hóa Xanh
        storeItems.add(new Item(1, "Thịt Ba Rọi Heo C.P (500g)", 75000, new Color(255, 182, 193)));
        storeItems.add(new Item(2, "Cá Điêu Hồng Sạch (Con 800g)", 55000, new Color(173, 216, 230)));
        storeItems.add(new Item(3, "Rau Muống Nước (Bó 500g)", 12000, new Color(144, 238, 144)));
        storeItems.add(new Item(4, "Cà Chua Tươi Sạch (Túi 1kg)", 28000, new Color(255, 99, 71)));

        // 1. THANH TIÊU ĐỀ KHU VỰC TRÊN (HEADER)
        JPanel pnlHeader = new JPanel(new BorderLayout());
        pnlHeader.setBackground(new Color(0, 136, 72)); // Màu xanh thương hiệu Bách Hóa Xanh
        pnlHeader.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));
        
        JLabel lblLogo = new JLabel("bachhoaXANH - Thực Phẩm Tươi Ngon");
        lblLogo.setFont(new Font("Arial", Font.BOLD, 22));
        lblLogo.setForeground(new Color(255, 235, 59)); // Chữ vàng đặc trưng
        pnlHeader.add(lblLogo, BorderLayout.WEST);
        this.add(pnlHeader, BorderLayout.NORTH);

        // 2. DANH SÁCH SẢN PHẨM KHU VỰC TRUNG TÂM
        JPanel pnlProducts = new JPanel(new GridLayout(2, 2, 15, 15));
        pnlProducts.setBackground(new Color(240, 245, 240));
        
        for (Item item : storeItems) {
            JPanel pnlCard = new JPanel(new BorderLayout(10, 10));
            pnlCard.setBorder(BorderFactory.createLineBorder(new Color(200, 220, 200), 1));
            pnlCard.setBackground(Color.WHITE);

            // Khối màu tượng trưng cho món ăn
            JPanel pnlImgTag = new JPanel();
            pnlImgTag.setBackground(item.colorTag);
            pnlImgTag.setPreferredSize(new Dimension(80, 80));
            pnlCard.add(pnlImgTag, BorderLayout.WEST);

            // Chi tiết văn bản sản phẩm
            JPanel pnlDetails = new JPanel(new GridLayout(2, 1));
            pnlDetails.setBackground(Color.WHITE);
            JLabel lblName = new JLabel(item.name);
            lblName.setFont(new Font("Arial", Font.BOLD, 14));
            JLabel lblPrice = new JLabel(String.format("%,d đ", item.price));
            lblPrice.setForeground(Color.RED);
            lblPrice.setFont(new Font("Arial", Font.PLAIN, 14));
            pnlDetails.add(lblName);
            pnlDetails.add(lblPrice);
            pnlCard.add(pnlDetails, BorderLayout.CENTER);

            // Nút Thêm vào giỏ
            JButton btnBuy = new JButton("Chọn Mua");
            btnBuy.setBackground(new Color(0, 136, 72));
            btnBuy.setForeground(Color.WHITE);
            btnBuy.setFont(new Font("Arial", Font.BOLD, 13));
            btnBuy.addActionListener(e -> addToCart(item));
            pnlCard.add(btnBuy, BorderLayout.SOUTH);

            pnlProducts.add(pnlCard);
        }
        this.add(pnlProducts, BorderLayout.CENTER);

        // 3. KHU VỰC PHẢI GIỎ HÀNG VÀ TÍNH TIỀN (SIDEBAR)
        JPanel pnlSidebar = new JPanel(new BorderLayout(10, 10));
        pnlSidebar.setPreferredSize(new Dimension(300, 400));
        pnlSidebar.setBorder(BorderFactory.createTitledBorder(" Giỏ hàng của bạn "));
        pnlSidebar.setBackground(Color.WHITE);

        cartListModel = new DefaultListModel<>();
        cartJList = new JList<>(cartListModel);
        cartJList.setFont(new Font("Arial", Font.PLAIN, 13));
        pnlSidebar.add(new JScrollPane(cartJList), BorderLayout.CENTER);

        // Khu vực thanh toán dưới cùng giỏ hàng
        JPanel pnlCheckout = new JPanel(new GridLayout(2, 1, 5, 5));
        pnlCheckout.setBackground(Color.WHITE);
        
        lblTotal = new JLabel("Tổng tiền: 0 đ", SwingConstants.RIGHT);
        lblTotal.setFont(new Font("Arial", Font.BOLD, 16));
        lblTotal.setForeground(Color.RED);
        
        JButton btnPay = new JButton("THANH TOÁN NGAY");
        btnPay.setBackground(new Color(255, 152, 0)); // Màu cam nổi bật
        btnPay.setForeground(Color.WHITE);
        btnPay.setFont(new Font("Arial", Font.BOLD, 14));
        btnPay.addActionListener(e -> processCheckout());

        pnlCheckout.add(lblTotal);
        pnlCheckout.add(btnPay);
        pnlSidebar.add(pnlCheckout, BorderLayout.SOUTH);

        this.add(pnlSidebar, BorderLayout.EAST);
    }

    // Xử lý cộng dồn món ăn vào giỏ và tính tổng giá tiền
    private void addToCart(Item item) {
        cartItems.add(item);
        cartListModel.addElement(item.name + " - " + String.format("%,d đ", item.price));
        totalPrice += item.price;
        lblTotal.setText("Tổng tiền: " + String.format("%,d đ", totalPrice));
    }

    // Xử lý khi nhấn nút thanh toán đơn hàng
    private void processCheckout() {
        if (cartItems.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Giỏ hàng hiện tại đang trống!", "Thông báo", JOptionPane.WARNING_MESSAGE);
            return;
        }
        JOptionPane.showMessageDialog(this, "Đặt hàng thành công! Bách Hóa Xanh sẽ giao hàng đến bạn trong vòng 2 giờ.", "Thành công", JOptionPane.INFORMATION_MESSAGE);
        
        // Reset sạch giỏ hàng về trạng thái ban đầu
        cartItems.clear();
        cartListModel.clear();
        totalPrice = 0;
        lblTotal.setText("Tổng tiền: 0 đ");
    }
}


	