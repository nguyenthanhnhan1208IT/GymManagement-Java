package nguyenthanhnhanGiT2;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import java.awt.*;
import java.text.Normalizer;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;

// 1. Lớp mô tả Sản Phẩm
class SanPham {
    private String tenSP;
    private String danhMuc;
    private String nhanShop;
    private long giaGoc;
    private long giaBan;
    private double danhGia;
    private String daBan;
    private String bieuTuong;

    public SanPham(String tenSP, String danhMuc, String nhanShop, long giaGoc, long giaBan, double danhGia, String daBan, String bieuTuong) {
        this.tenSP = tenSP;
        this.danhMuc = danhMuc;
        this.nhanShop = nhanShop;
        this.giaGoc = giaGoc;
        this.giaBan = giaBan;
        this.danhGia = danhGia;
        this.daBan = daBan;
        this.bieuTuong = bieuTuong;
    }

    public String getTenSP() { return tenSP; }
    public String getDanhMuc() { return danhMuc; }
    public String getNhanShop() { return nhanShop; }
    public long getGiaGoc() { return giaGoc; }
    public long getGiaBan() { return giaBan; }
    public double getDanhGia() { return danhGia; }
    public String getDaBan() { return daBan; }
    public String getBieuTuong() { return bieuTuong; }

    public int getPhanTramGiam() {
        if (giaGoc <= 0) return 0;
        return (int) Math.round((1.0 - (double) giaBan / giaGoc) * 100);
    }
}

// 2. Lớp lưu một dòng trong Giỏ Hàng
class ItemGioHang {
    SanPham sanPham;
    int soLuong;

    public ItemGioHang(SanPham sanPham, int soLuong) {
        this.sanPham = sanPham;
        this.soLuong = soLuong;
    }

    public long getThanhTien() {
        return sanPham.getGiaBan() * soLuong;
    }
}

// 3. Giao diện chính ứng dụng Shopee Java Swing
public class ShopeeCloneApp extends JFrame {
    private final Color SHOPEE_ORANGE = new Color(238, 77, 45);
    private final Color SHOPEE_LIGHT_ORANGE = new Color(255, 240, 235);
    private final Color BG_GRAY = new Color(245, 245, 245);

    private List<SanPham> danhSachSanPham;
    private List<ItemGioHang> gioHang;
    private List<JButton> danhSachNutDanhMuc;

    private JPanel pnlLuoiSanPham;
    private JTextField txtTimKiem;
    private JButton btnXoaTimKiem;
    private JButton btnGioHang;
    private JLabel lblKetQuaTimKiem;
    private String danhMucDangChon = "Tất cả";

    private NumberFormat currencyVN;

    public ShopeeCloneApp() {
        // Khởi tạo định dạng tiền tệ an toàn trên mọi phiên bản JDK
        currencyVN = NumberFormat.getNumberInstance(new Locale("vi", "VN"));

        khoiTaoDuLieu();
        gioHang = new ArrayList<>();
        danhSachNutDanhMuc = new ArrayList<>();

        setTitle("Shopee Việt Nam | Mua và Bán Trên Ứng Dụng Java");
        setSize(1080, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // --- 1. THANH HEADER ĐẶC TRƯNG CỦA SHOPEE ---
        JPanel pnlHeader = new JPanel(new BorderLayout(15, 10));
        pnlHeader.setBackground(SHOPEE_ORANGE);
        pnlHeader.setBorder(new EmptyBorder(12, 25, 12, 25));

        JLabel lblLogo = new JLabel("Shopee");
        lblLogo.setFont(new Font("SansSerif", Font.BOLD, 28));
        lblLogo.setForeground(Color.WHITE);
        lblLogo.setCursor(new Cursor(Cursor.HAND_CURSOR));
        pnlHeader.add(lblLogo, BorderLayout.WEST);

        // Thanh tìm kiếm nâng cấp
        JPanel pnlSearch = new JPanel(new BorderLayout(5, 0));
        pnlSearch.setBackground(Color.WHITE);
        pnlSearch.setBorder(new EmptyBorder(4, 10, 4, 4));

        txtTimKiem = new JTextField();
        txtTimKiem.setFont(new Font("SansSerif", Font.PLAIN, 14));
        txtTimKiem.setBorder(null);
        txtTimKiem.setToolTipText("Nhập tên món hàng cần tìm (VD: vợt cầu lông, bàn phím, giày...)");

        btnXoaTimKiem = new JButton("X");
        btnXoaTimKiem.setFont(new Font("SansSerif", Font.BOLD, 12));
        btnXoaTimKiem.setForeground(Color.GRAY);
        btnXoaTimKiem.setBackground(Color.WHITE);
        btnXoaTimKiem.setBorderPainted(false);
        btnXoaTimKiem.setFocusPainted(false);
        btnXoaTimKiem.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnXoaTimKiem.setVisible(false);
        btnXoaTimKiem.addActionListener(e -> {
            txtTimKiem.setText("");
            txtTimKiem.requestFocus();
        });

        JButton btnTim = new JButton("Tìm kiếm");
        btnTim.setBackground(SHOPEE_ORANGE);
        btnTim.setForeground(Color.WHITE);
        btnTim.setFont(new Font("SansSerif", Font.BOLD, 13));
        btnTim.setFocusPainted(false);
        btnTim.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnTim.addActionListener(e -> thucHienTimKiem());

        // Lắng nghe sự kiện gõ văn bản an toàn với SwingUtilities.invokeLater
        txtTimKiem.getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) { xuLyKhiGoTimKiem(); }
            @Override
            public void removeUpdate(DocumentEvent e) { xuLyKhiGoTimKiem(); }
            @Override
            public void changedUpdate(DocumentEvent e) { xuLyKhiGoTimKiem(); }
        });

        JPanel pnlSearchRight = new JPanel(new FlowLayout(FlowLayout.RIGHT, 4, 0));
        pnlSearchRight.setBackground(Color.WHITE);
        pnlSearchRight.add(btnXoaTimKiem);
        pnlSearchRight.add(btnTim);

        pnlSearch.add(txtTimKiem, BorderLayout.CENTER);
        pnlSearch.add(pnlSearchRight, BorderLayout.EAST);
        pnlHeader.add(pnlSearch, BorderLayout.CENTER);

        // Nút Giỏ hàng bên phải
        btnGioHang = new JButton("Giỏ hàng (0)");
        btnGioHang.setFont(new Font("SansSerif", Font.BOLD, 14));
        btnGioHang.setBackground(Color.WHITE);
        btnGioHang.setForeground(SHOPEE_ORANGE);
        btnGioHang.setFocusPainted(false);
        btnGioHang.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnGioHang.addActionListener(e -> moCuaSoGioHang());
        pnlHeader.add(btnGioHang, BorderLayout.EAST);

        add(pnlHeader, BorderLayout.NORTH);

        // --- 2. THANH DANH MỤC & TRẠNG THÁI TÌM KIẾM ---
        JPanel pnlTopSub = new JPanel(new BorderLayout());

        JPanel pnlDanhMuc = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 8));
        pnlDanhMuc.setBackground(Color.WHITE);
        pnlDanhMuc.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, Color.LIGHT_GRAY));

        String[] danhMucs = {"Tất cả", "Thể thao", "Công nghệ", "Thời trang", "Phụ kiện"};
        for (String dm : danhMucs) {
            JButton btnDM = new JButton(dm);
            btnDM.setFont(new Font("SansSerif", Font.BOLD, 13));
            btnDM.setBackground(Color.WHITE);
            btnDM.setForeground(dm.equals("Tất cả") ? SHOPEE_ORANGE : Color.DARK_GRAY);
            btnDM.setBorderPainted(false);
            btnDM.setFocusPainted(false);
            btnDM.setCursor(new Cursor(Cursor.HAND_CURSOR));
            btnDM.addActionListener(e -> {
                chonDanhMuc(dm);
                hienThiSanPham();
            });
            danhSachNutDanhMuc.add(btnDM);
            pnlDanhMuc.add(btnDM);
        }

        // Thanh thông báo kết quả tìm kiếm / Flash Sale
        JPanel pnlBanner = new JPanel(new BorderLayout());
        pnlBanner.setBackground(SHOPEE_LIGHT_ORANGE);
        pnlBanner.setBorder(new EmptyBorder(8, 25, 8, 25));

        lblKetQuaTimKiem = new JLabel("FLASH SALE - MIỄN PHÍ VẬN CHUYỂN ĐƠN TỪ 0Đ");
        lblKetQuaTimKiem.setFont(new Font("SansSerif", Font.BOLD, 13));
        lblKetQuaTimKiem.setForeground(SHOPEE_ORANGE);
        pnlBanner.add(lblKetQuaTimKiem, BorderLayout.WEST);

        pnlTopSub.add(pnlDanhMuc, BorderLayout.NORTH);
        pnlTopSub.add(pnlBanner, BorderLayout.SOUTH);

        // --- 3. KHU VỰC HIỂN THỊ LƯỚI SẢN PHẨM ---
        JPanel pnlMainContent = new JPanel(new BorderLayout());
        pnlMainContent.add(pnlTopSub, BorderLayout.NORTH);

        pnlLuoiSanPham = new JPanel(new GridLayout(0, 4, 15, 15));
        pnlLuoiSanPham.setBackground(BG_GRAY);
        pnlLuoiSanPham.setBorder(new EmptyBorder(15, 25, 15, 25));

        JScrollPane scrollPane = new JScrollPane(pnlLuoiSanPham);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        scrollPane.setBorder(null);
        pnlMainContent.add(scrollPane, BorderLayout.CENTER);

        add(pnlMainContent, BorderLayout.CENTER);

        hienThiSanPham();
    }

    private String formatTien(long soTien) {
        return currencyVN.format(soTien) + "đ";
    }

    private void xuLyKhiGoTimKiem() {
        SwingUtilities.invokeLater(() -> {
            String text = txtTimKiem.getText().trim();
            btnXoaTimKiem.setVisible(!text.isEmpty());
            if (!text.isEmpty() && !danhMucDangChon.equals("Tất cả")) {
                chonDanhMuc("Tất cả");
            }
            hienThiSanPham();
        });
    }

    private void thucHienTimKiem() {
        chonDanhMuc("Tất cả");
        hienThiSanPham();
    }

    private void chonDanhMuc(String dmMoi) {
        danhMucDangChon = dmMoi;
        for (JButton btn : danhSachNutDanhMuc) {
            if (btn.getText().equals(dmMoi)) {
                btn.setForeground(SHOPEE_ORANGE);
            } else {
                btn.setForeground(Color.DARK_GRAY);
            }
        }
    }

    private String boDauTiengViet(String input) {
        if (input == null) return "";
        String temp = Normalizer.normalize(input, Normalizer.Form.NFD);
        Pattern pattern = Pattern.compile("\\p{InCombiningDiacriticalMarks}+");
        return pattern.matcher(temp).replaceAll("")
                .replace('đ', 'd')
                .replace('Đ', 'D')
                .
                trim();
    }
    private void khoiTaoDuLieu() {
    danhSachSanPham = new ArrayList<>();
    danhSachSanPham.add(new SanPham("Vợt Cầu Lông Kumpoo K520 Pro Chính Hãng", "Thể thao", "Mall", 650000, 489000, 4.9, "12,4k", "[VỢT CẦU LÔNG]"));
    danhSachSanPham.add(new SanPham("Giày Chạy Bộ Thể Thao Nam Siêu Nhẹ Êm Chân", "Thể thao", "Yêu thích", 450000, 279000, 4.8, "8,2k", "[GIÀY CHẠY BỘ]"));
    danhSachSanPham.add(new SanPham("Quả Cầu Lông Thành Công 77 Cao Cấp (Ống 12 Quả)", "Thể thao", "Mall", 260000, 215000, 4.9, "15,8k", "[QUẢ CẦU LÔNG]"));
    danhSachSanPham.add(new SanPham("Bóng Đá Động Lực Số 5 Tiêu Chuẩn Thi Đấu", "Thể thao", "Mall", 520000, 390000, 4.8, "6,4k", "[BÓNG ĐÁ]"));
    danhSachSanPham.add(new SanPham("Bàn Phím Cơ Gaming LED RGB Trục Blue Switch", "Công nghệ", "Mall", 890000, 599000, 4.9, "5,6k", "[BÀN PHÍM CƠ]"));
    danhSachSanPham.add(new SanPham("Chuột Không Dây Gaming Siêu Nhẹ Pin Sạc", "Công nghệ", "Yêu thích", 320000, 185000, 4.7, "19,1k", "[CHUỘT GAMING]"));
    danhSachSanPham.add(new SanPham("Tai Nghe Bluetooth Chụp Tai Chống Ồn Chủ Động", "Công nghệ", "Mall", 1250000, 850000, 5.0, "3,1k", "[TAI NGHE]"));
    danhSachSanPham.add(new SanPham("Áo Thun Thể Thao Nam Thoáng Khí Tập Gym", "Thời trang", "Yêu thích", 180000, 99000, 4.8, "34,5k", "[ÁO THUN GYM]"));
    danhSachSanPham.add(new SanPham("Quần Short Thể Thao Nam Co Giãn 4 Chiều", "Thời trang", "Yêu thích", 150000, 85000, 4.7, "22,3k", "[QUẦN SHORT]"));
    danhSachSanPham.add(new SanPham("Bình Nước Thể Thao 1 Lít Có Vạch Chia Giờ", "Phụ kiện", "Yêu thích", 120000, 55000, 4.9, "41,0k", "[BÌNH NƯỚC]"));
    danhSachSanPham.add(new SanPham("Balo Laptop Chống Sốc 15.6 Inch Chống Nước", "Phụ kiện", "Mall", 420000, 249000, 4.8, "9,7k", "[BALO LAPTOP]"));
    danhSachSanPham.add(new SanPham("Quấn Cán Vợt Cầu Lông Chống Trơn Thấm Mồ Hôi", "Phụ kiện", "Yêu thích", 25000, 12000, 4.9, "50,2k", "[QUẤN CÁN VỢT]"));
    }
    private void hienThiSanPham() {
    pnlLuoiSanPham.removeAll();
    String tuKhoaGoc = txtTimKiem.getText().trim();
    String tuKhoaChuanHoa = boDauTiengViet(tuKhoaGoc);
    List ketQua = new ArrayList<>();
    for (SanPham sp : danhSachSanPham) {
    boolean khopDanhMuc = danhMucDangChon.equals("Tất cả") || sp.getDanhMuc().equals(danhMucDangChon);
    String tenSPChuanHoa = boDauTiengViet(sp.getTenSP());
    String danhMucChuanHoa = boDauTiengViet(sp.getDanhMuc());
    boolean khopTuKhoa = tuKhoaChuanHoa.isEmpty()
    || tenSPChuanHoa.contains(tuKhoaChuanHoa)
    || danhMucChuanHoa.contains(tuKhoaChuanHoa);
    if (khopDanhMuc && khopTuKhoa) {
    ketQua.add(sp);
    }
    }
    if (tuKhoaGoc.isEmpty()) {
    lblKetQuaTimKiem.setText("FLASH SALE - Đang hiển thị " + ketQua.size() + " sản phẩm (" + danhMucDangChon + ")");
    } else {
    lblKetQuaTimKiem.setText("Kết quả tìm kiếm cho từ khóa '" + tuKhoaGoc + "': Tìm thấy " + ketQua.size() + " sản phẩm");
    }
    if (ketQua.isEmpty()) {
    pnlLuoiSanPham.setLayout(new BorderLayout());
    JPanel pnlEmpty = new JPanel();
    pnlEmpty.setLayout(new BoxLayout(pnlEmpty, BoxLayout.Y_AXIS));
    pnlEmpty.setBackground(BG_GRAY);
    pnlEmpty.setBorder(new EmptyBorder(80, 20, 80, 20));
    JLabel lblMsg = new JLabel("Không tìm thấy sản phẩm nào khớp với "" + tuKhoaGoc + """);
    lblMsg.setFont(new Font("SansSerif", Font.BOLD, 16));
    lblMsg.setForeground(Color.DARK_GRAY);
    lblMsg.setAlignmentX(Component.CENTER_ALIGNMENT);
    lblMsg.setBorder(new EmptyBorder(15, 0, 15, 0));
    JButton btnReset = new JButton("Xem Tất Cả Sản Phẩm");
    btnReset.setBackground(SHOPEE_ORANGE);
    btnReset.setForeground(Color.WHITE);
    btnReset.setFont(new Font("SansSerif", Font.BOLD, 13));
    btnReset.setAlignmentX(Component.CENTER_ALIGNMENT);
    btnReset.setFocusPainted(false);
    btnReset.addActionListener(e -> {
    txtTimKiem.setText("");
    chonDanhMuc("Tất cả");
    hienThiSanPham();
    });
    pnlEmpty.add(lblMsg);
    pnlEmpty.add(btnReset);
    pnlLuoiSanPham.add(pnlEmpty, BorderLayout.CENTER);
    } else {
    pnlLuoiSanPham.setLayout(new GridLayout(0, 4, 15, 15));
    for (SanPham sp : ketQua) {
    pnlLuoiSanPham.add(taoTheSanPham(sp));
    }
    }
    pnlLuoiSanPham.revalidate();
    pnlLuoiSanPham.repaint();
    }
    private JPanel taoTheSanPham(SanPham sp) {
    JPanel card = new JPanel(new BorderLayout(5, 5));
    card.setBackground(Color.WHITE);
    card.setBorder(BorderFactory.createCompoundBorder(
    new LineBorder(new Color(230, 230, 230), 1),
    new EmptyBorder(10, 10, 10, 10)
    ));
    JPanel pnlAnh = new JPanel(new BorderLayout());
    pnlAnh.setBackground(new Color(248, 249, 250));
    pnlAnh.setPreferredSize(new Dimension(200, 110));
    JLabel lblIcon = new JLabel(sp.getBieuTuong(), SwingConstants.CENTER);
    lblIcon.setFont(new Font("SansSerif", Font.BOLD, 15));
    lblIcon.setForeground(new Color(86, 101, 115));
    pnlAnh.add(lblIcon, BorderLayout.CENTER);
    JLabel lblGiamGia = new JLabel(" -" + sp.getPhanTramGiam() + "% ");
    lblGiamGia.setOpaque(true);
    lblGiamGia.setBackground(new Color(255, 212, 36));
    lblGiamGia.setForeground(SHOPEE_ORANGE);
    lblGiamGia.setFont(new Font("SansSerif", Font.BOLD, 11));
    JPanel pnlTagTop = new JPanel(new FlowLayout(FlowLayout.RIGHT, 0, 0));
    pnlTagTop.setOpaque(false);
    pnlTagTop.add(lblGiamGia);
    pnlAnh.add(pnlTagTop, BorderLayout.NORTH);
    card.add(pnlAnh, BorderLayout.NORTH);
    JPanel pnlInfo = new JPanel();
    pnlInfo.setLayout(new BoxLayout(pnlInfo, BoxLayout.Y_AXIS));
    pnlInfo.setBackground(Color.WHITE);
    String tagColor = sp.getNhanShop().equals("Mall") ? "#D0011B" : "#EE4D2D";
    JLabel lblTen = new JLabel(" "
    + sp.getNhanShop() + "  " + sp.getTenSP() + "");
    lblTen.setFont(new Font("SansSerif", Font.PLAIN, 12));
    JLabel lblGia = new JLabel("" + formatTien(sp.getGiaGoc()) + "  " +
    "" + formatTien(sp.getGiaBan()) + "");
    lblGia.setBorder(new EmptyBorder(6, 0, 4, 0));
    JLabel lblDanhGia = new JLabel("Đánh giá: " + sp.getDanhGia() + "/5  |  Đã bán " + sp.getDaBan());
    lblDanhGia.setFont(new Font("SansSerif", Font.PLAIN, 11));
    lblDanhGia.setForeground(Color.GRAY);
    pnlInfo.add(lblTen);
    pnlInfo.add(lblGia);
    pnlInfo.add(lblDanhGia);
    card.add(pnlInfo, BorderLayout.CENTER);
    JButton btnThemGio = new JButton("+ Thêm Vào Giỏ");
    btnThemGio.setBackground(SHOPEE_LIGHT_ORANGE);
    btnThemGio.setForeground(SHOPEE_ORANGE);
    btnThemGio.setFont(new Font("SansSerif", Font.BOLD, 12));
    btnThemGio.setBorder(new LineBorder(SHOPEE_ORANGE, 1));
    btnThemGio.setFocusPainted(false);
    btnThemGio.setCursor(new Cursor(Cursor.HAND_CURSOR));
    btnThemGio.setPreferredSize(new Dimension(0, 32));
    btnThemGio.addActionListener(e -> themVaoGioHang(sp));
    card.add(btnThemGio, BorderLayout.SOUTH);
    return card;
    }
    private void themVaoGioHang(SanPham sp) {
    for (ItemGioHang item : gioHang) {
    if (item.sanPham.getTenSP().equals(sp.getTenSP())) {
    item.soLuong++;
    capNhatNutGioHang();
    JOptionPane.showMessageDialog(this, "Đã tăng số lượng sản phẩm trong giỏ hàng!");
    return;
    }
    }
    gioHang.add(new ItemGioHang(sp, 1));
    capNhatNutGioHang();
    JOptionPane.showMessageDialog(this, "Đã thêm "" + sp.getTenSP() + "" vào giỏ hàng!");
    }
    private void capNhatNutGioHang() {
    int tongSL = 0;
    for (ItemGioHang item : gioHang) {
    tongSL += item.soLuong;
    }
    btnGioHang.setText("Giỏ hàng (" + tongSL + ")");
    }
    private void moCuaSoGioHang() {
    if (gioHang.isEmpty()) {
    JOptionPane.showMessageDialog(this, "Giỏ hàng của bạn đang trống! Hãy chọn thêm sản phẩm nhé.", "Giỏ Hàng Trống", JOptionPane.INFORMATION_MESSAGE);
    return;
    }
    JDialog dialog = new JDialog(this, "Giỏ Hàng Shopee Của Bạn", true);
    dialog.setSize(600, 420);
    dialog.setLocationRelativeTo(this);
    dialog.setLayout(new BorderLayout(10, 10));
    JPanel pnlDanhSach = new JPanel();
    pnlDanhSach.setLayout(new BoxLayout(pnlDanhSach, BoxLayout.Y_AXIS));
    pnlDanhSach.setBorder(new EmptyBorder(10, 15, 10, 15));
    long tongTienThanhToan = 0;
    for (ItemGioHang item : gioHang) {
    tongTienThanhToan += item.getThanhTien();
    JPanel row = new JPanel(new BorderLayout());
    row.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, Color.LIGHT_GRAY));
    row.setMaximumSize(new Dimension(560, 50));
    JLabel lblTen = new JLabel(item.sanPham.getTenSP() + "  (x" + item.soLuong + ")");
    lblTen.setFont(new Font("SansSerif", Font.PLAIN, 13));
    JLabel lblTien = new JLabel(formatTien(item.getThanhTien()));
    lblTien.setFont(new Font("SansSerif", Font.BOLD, 13));
    lblTien.setForeground(SHOPEE_ORANGE);
    row.add(lblTen, BorderLayout.CENTER);
    row.add(lblTien, BorderLayout.EAST);
    pnlDanhSach.add(row);
    }
    dialog.add(new JScrollPane(pnlDanhSach), BorderLayout.CENTER);
    JPanel pnlThanhToan = new JPanel(new BorderLayout(15, 10));
    pnlThanhToan.setBackground(Color.WHITE);
    pnlThanhToan.setBorder(new EmptyBorder(12, 15, 12, 15));
    JLabel lblTong = new JLabel("Tổng thanh toán: " + formatTien(tongTienThanhToan));
    lblTong.setFont(new Font("SansSerif", Font.BOLD, 16));
    lblTong.setForeground(SHOPEE_ORANGE);
    JButton btnMuaHang = new JButton("MUA HÀNG NGAY");
    btnMuaHang.setBackground(SHOPEE_ORANGE);
    btnMuaHang.setForeground(Color.WHITE);
    btnMuaHang.setFont(new Font("SansSerif", Font.BOLD, 14));
    btnMuaHang.setPreferredSize(new Dimension(170, 38));
    long finalTongTien = tongTienThanhToan;
    btnMuaHang.addActionListener(e -> {
    JOptionPane.showMessageDialog(dialog,
    "ĐẶT HÀNG THÀNH CÔNG!\nTổng đơn hàng: " + formatTien(finalTongTien) +
    "\nĐơn hàng đang được chuẩn bị và giao đến bạn sớm nhất!",
    "Shopee Thông Báo", JOptionPane.INFORMATION_MESSAGE);
    gioHang.clear();
    capNhatNutGioHang();
    dialog.dispose();
    });
    pnlThanhToan.add(lblTong, BorderLayout.CENTER);
    pnlThanhToan.add(btnMuaHang, BorderLayout.EAST);
    dialog.add(pnlThanhToan, BorderLayout.SOUTH);
    dialog.setVisible(true);
    }
    public static void main(String[] args) {
    try {
    UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
    } catch (Exception ignored) {}
    SwingUtilities.invokeLater(() -> {
    new ShopeeCloneApp().setVisible(true);
    });
    }
    }