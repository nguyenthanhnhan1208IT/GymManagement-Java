package nguyenthanhnhanGiT2.dao;


	import javax.swing.*;
	import javax.swing.border.EmptyBorder;
	import javax.swing.border.TitledBorder;
	import javax.swing.table.DefaultTableModel;
	import java.awt.*;
	import java.text.DecimalFormat;
	import java.time.LocalDateTime;
	import java.time.format.DateTimeFormatter;
	import java.util.ArrayList;
	import java.util.List;

	// 1. Lớp đối tượng Món ăn (Encapsulation - Tính đóng gói)
	class MenuItem {
	    private String id;
	    private String name;
	    private String category;
	    private double price;

	    public MenuItem(String id, String name, String category, double price) {
	        this.id = id;
	        this.name = name;
	        this.category = category;
	        this.price = price;
	    }

	    public String getId() { return id; }
	    public String getName() { return name; }
	    public String getCategory() { return category; }
	    public double getPrice() { return price; }

	    @Override
	    public String toString() {
	        return name + " (" + String.format("%,.0f", price) + " đ)";
	    }
	}

	// 2. Lớp đối tượng Chi tiết gọi món (OrderItem)
	class OrderItem {
	    private MenuItem menuItem;
	    private int quantity;

	    public OrderItem(MenuItem menuItem, int quantity) {
	        this.menuItem = menuItem;
	        this.quantity = quantity;
	    }

	    public MenuItem getMenuItem() { return menuItem; }
	    public int getQuantity() { return quantity; }
	    public void setQuantity(int quantity) { this.quantity = quantity; }
	    public double getSubtotal() { return menuItem.getPrice() * quantity; }
	}

	// 3. Giao diện chính & Logic xử lý
	public class RestaurantApp extends JFrame {
	    /**
		 * 
		 */
		private static final long serialVersionUID = 1L;
		private List<MenuItem> menuList = new ArrayList<>();
	    private List<OrderItem> currentOrder = new ArrayList<>();

	    private DefaultTableModel menuTableModel;
	    private DefaultTableModel orderTableModel;

	    private JTable menuTable;
	    private JTable orderTable;

	    private JTextField txtId, txtName, txtPrice;
	    private JComboBox<String> cbCategory, cbTable;
	    private JSpinner spnQuantity;
	    private JLabel lblTotalAmount;

	    private final DecimalFormat df = new DecimalFormat("#,### VNĐ");

	    public RestaurantApp() {
	        setTitle("Hệ Thống Quản Lý Nhà Hàng - Java Swing");
	        setSize(1050, 620);
	        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	        setLocationRelativeTo(null);
	        setLayout(new BorderLayout(10, 10));

	        // Khởi tạo dữ liệu mẫu
	        initSampleData();

	        // Tạo Header
	        JPanel headerPanel = new JPanel();
	        headerPanel.setBackground(new Color(44, 62, 80));
	        headerPanel.setBorder(new EmptyBorder(12, 10, 12, 10));
	        JLabel lblTitle = new JLabel("PHẦN MỀM QUẢN LÝ NHÀ HÀNG & GỌI MÓN");
	        lblTitle.setForeground(Color.WHITE);
	        lblTitle.setFont(new Font("Arial", Font.BOLD, 20));
	        headerPanel.add(lblTitle);
	        add(headerPanel, BorderLayout.NORTH);

	        // Panel chính chia làm 2 cột (Trái: Quản lý Thực đơn | Phải: Gọi món & Thanh toán)
	        JPanel mainPanel = new JPanel(new GridLayout(1, 2, 15, 0));
	        mainPanel.setBorder(new EmptyBorder(10, 15, 15, 15));

	        mainPanel.add(createMenuPanel());
	        mainPanel.add(createOrderPanel());

	        add(mainPanel, BorderLayout.CENTER);

	        // Load dữ liệu lên bảng
	        loadMenuTable();
	    }

	    private void initSampleData() {
	        menuList.add(new MenuItem("M01", "Bò Bít Tết Sốt Tiêu Đen", "Món chính", 145000));
	        menuList.add(new MenuItem("M02", "Mì Ý Hải Sản Sốt Kem", "Món chính", 95000));
	        menuList.add(new MenuItem("M03", "Salad Cá Ngừ Trộn Dầu Giấm", "Khai vị", 65000));
	        menuList.add(new MenuItem("M04", "Khoai Tây Chiên Phô Mai", "Khai vị", 45000));
	        menuList.add(new MenuItem("M05", "Trà Đào Cam Sả", "Đồ uống", 35000));
	        menuList.add(new MenuItem("M06", "Nước Ép Dưa Hấu", "Đồ uống", 30000));
	        menuList.add(new MenuItem("M07", "Panna Cotta Chanh Dây", "Tráng miệng", 40000));
	    }

	    // Khu vực bên trái: Quản lý thực đơn
	    private JPanel createMenuPanel() {
	        JPanel panel = new JPanel(new BorderLayout(5, 10));
	        panel.setBorder(BorderFactory.createTitledBorder(
	                BorderFactory.createLineBorder(new Color(52, 152, 219)),
	                "1. QUẢN LÝ THỰC ĐƠN (MENU)",
	                TitledBorder.LEFT, TitledBorder.TOP, new Font("Arial", Font.BOLD, 14), new Color(41, 128, 185)));

	        // Form nhập món mới
	        JPanel formPanel = new JPanel(new GridLayout(4, 2, 5, 8));
	        formPanel.setBorder(new EmptyBorder(5, 5, 5, 5));

	        txtId = new JTextField();
	        txtName = new JTextField();
	        cbCategory = new JComboBox<>(new String[]{"Khai vị", "Món chính", "Đồ uống", "Tráng miệng"});
	        txtPrice = new JTextField();

	        formPanel.add(new JLabel("Mã món:"));
	        formPanel.add(txtId);
	        formPanel.add(new JLabel("Tên món ăn:"));
	        formPanel.add(txtName);
	        formPanel.add(new JLabel("Danh mục:"));
	        formPanel.add(cbCategory);
	        formPanel.add(new JLabel("Đơn giá (VNĐ):"));
	        formPanel.add(txtPrice);

	        // Nút thao tác Menu
	        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
	        JButton btnAddMenu = new JButton("Thêm Món");
	        JButton btnDeleteMenu = new JButton("Xóa Món");
	        btnAddMenu.setBackground(new Color(46, 204, 113));
	        btnAddMenu.setForeground(Color.WHITE);
	        btnDeleteMenu.setBackground(new Color(231, 76, 60));
	        btnDeleteMenu.setForeground(Color.WHITE);

	        btnPanel.add(btnAddMenu);
	        btnPanel.add(btnDeleteMenu);

	        JPanel topContainer = new JPanel(new BorderLayout());
	        topContainer.add(formPanel, BorderLayout.CENTER);
	        topContainer.add(btnPanel, BorderLayout.SOUTH);
	        panel.add(topContainer, BorderLayout.NORTH);

	        // Bảng danh sách món ăn
	        String[] menuCols = {"Mã", "Tên món", "Danh mục", "Đơn giá"};
	        menuTableModel = new DefaultTableModel(menuCols, 0) {
	            @Override
	            public boolean isCellEditable(int row, int column) { return false; }
	        };
	        menuTable = new JTable(menuTableModel);
	        menuTable.setRowHeight(25);
	        panel.add(new JScrollPane(menuTable), BorderLayout.CENTER);

	        // Thanh chọn số lượng & Đưa vào hóa đơn
	        JPanel addOrderBar = new JPanel(new FlowLayout(FlowLayout.RIGHT));
	        addOrderBar.add(new JLabel("Số lượng:"));
	        spnQuantity = new JSpinner(new SpinnerNumberModel(1, 1, 50, 1));
	        JButton btnAddToOrder = new JButton("Thêm vào Bàn >>");
	        btnAddToOrder.setBackground(new Color(52, 152, 219));
	        btnAddToOrder.setForeground(Color.WHITE);
	        addOrderBar.add(spnQuantity);
	        addOrderBar.add(btnAddToOrder);
	        panel.add(addOrderBar, BorderLayout.SOUTH);

	        // Sự kiện nút Thêm món vào Menu
	        btnAddMenu.addActionListener(e -> addNewMenuItem());

	        // Sự kiện nút Xóa món khỏi Menu
	        btnDeleteMenu.addActionListener(e -> deleteMenuItem());

	        // Sự kiện nút Thêm món vào Order của khách
	        btnAddToOrder.addActionListener(e -> addItemToOrder());

	        return panel;
	    }

	    // Khu vực bên phải: Gọi món & Thanh toán
	    private JPanel createOrderPanel() {
	        JPanel panel = new JPanel(new BorderLayout(5, 10));
	        panel.setBorder(BorderFactory.createTitledBorder(
	                BorderFactory.createLineBorder(new Color(39, 174, 96)),
	                "2. CHI TIẾT GỌI MÓN & THANH TOÁN",
	                TitledBorder.LEFT, TitledBorder.TOP, new Font("Arial", Font.BOLD, 14), new Color(39, 174, 96)));

	        // Chọn bàn
	        JPanel tableSelectPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
	        tableSelectPanel.add(new JLabel("Chọn Bàn phục vụ: "));
	        cbTable = new JComboBox<>(new String[]{"Bàn 01", "Bàn 02", "Bàn 03", "Bàn 04", "Bàn 05", "Bàn VIP 1"});
	        cbTable.setFont(new Font("Arial", Font.BOLD, 13));
	        tableSelectPanel.add(cbTable);
	        panel.add(tableSelectPanel, BorderLayout.NORTH);

	        // Bảng Order hiện tại
	        String[] orderCols = {"Tên món", "Đơn giá", "SL", "Thành tiền"};
	        orderTableModel = new DefaultTableModel(orderCols, 0) {
	            @Override
	            public boolean isCellEditable(int row, int column) { return false; }
	        };
	        orderTable = new JTable(orderTableModel);
	        orderTable.setRowHeight(25);
	        panel.add(new JScrollPane(orderTable), BorderLayout.CENTER);

	        // Khu vực Tổng tiền & Nút thanh toán
	        JPanel checkoutPanel = new JPanel(new BorderLayout(5, 10));
	        checkoutPanel.setBorder(new EmptyBorder(10, 5, 5, 5));

	        lblTotalAmount = new JLabel("TỔNG CỘNG: 0 VNĐ", SwingConstants.RIGHT);
	        lblTotalAmount.setFont(new Font("Arial", Font.BOLD, 18));
	        lblTotalAmount.setForeground(new Color(192, 57, 43));
	        checkoutPanel.add(lblTotalAmount, BorderLayout.NORTH);

	        JPanel actionButtons = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
	        JButton btnRemoveOrder = new JButton("Hủy món chọn");
	        JButton btnCheckout = new JButton("THANH TOÁN & IN HÓA ĐƠN");
	        btnCheckout.setBackground(new Color(230, 126, 34));
	        btnCheckout.setForeground(Color.WHITE);
	        btnCheckout.setFont(new Font("Arial", Font.BOLD, 13));

	        actionButtons.add(btnRemoveOrder);
	        actionButtons.add(btnCheckout);
	        checkoutPanel.add(actionButtons, BorderLayout.SOUTH);

	        panel.add(checkoutPanel, BorderLayout.SOUTH);

	        // Sự kiện hủy món khỏi Order
	        btnRemoveOrder.addActionListener(e -> {
	            int row = orderTable.getSelectedRow();
	            if (row >= 0) {
	                currentOrder.remove(row);
	                updateOrderTable();
	            } else {
	                JOptionPane.showMessageDialog(this, "Vui lòng chọn món cần hủy trong bảng Order!");
	            }
	        });

	        // Sự kiện Thanh toán
	        btnCheckout.addActionListener(e -> processCheckout());
	        return panel;
	        }
	        private void loadMenuTable() {
	        menuTableModel.setRowCount(0);
	        for (MenuItem item : menuList) {
	        menuTableModel.addRow(new Object[]{
	        item.getId(),
	        item.getName(),
	        item.getCategory(),
	        df.format(item.getPrice())
	        });
	        }
	        }
	        private void addNewMenuItem() {
	        String id = txtId.getText().trim();
	        String name = txtName.getText().trim();
	        String category = (String) cbCategory.getSelectedItem();
	        String priceStr = txtPrice.getText().trim();
	        if (id.isEmpty() || name.isEmpty() || priceStr.isEmpty()) {
	        JOptionPane.showMessageDialog(this, "Vui lòng nhập đầy đủ thông tin món ăn!", "Lỗi", JOptionPane.WARNING_MESSAGE);
	        return;
	        }
	        try {
	        double price = Double.parseDouble(priceStr);
	        if (price <= 0) throw new NumberFormatException();
	        menuList.add(new MenuItem(id, name, category, price));
	        loadMenuTable();
	        txtId.setText("");
	        txtName.setText("");
	        txtPrice.setText("");
	        JOptionPane.showMessageDialog(this, "Đã thêm món mới thành công!");
	        } catch (NumberFormatException ex) {
	        JOptionPane.showMessageDialog(this, "Đơn giá phải là số dương hợp lệ!", "Lỗi nhập liệu", JOptionPane.ERROR_MESSAGE);
	        }
	        }
	        private void deleteMenuItem() {
	        int selectedRow = menuTable.getSelectedRow();
	        if (selectedRow >= 0) {
	        menuList.remove(selectedRow);
	        loadMenuTable();
	        } else {
	        JOptionPane.showMessageDialog(this, "Vui lòng chọn một món trong thực đơn để xóa!");
	        }
	        }
	        private void addItemToOrder() {
	        int selectedRow = menuTable.getSelectedRow();
	        if (selectedRow < 0) {
	        JOptionPane.showMessageDialog(this, "Vui lòng chọn món ăn ở bảng Thực đơn bên trái!");
	        return;
	        }
	        MenuItem selectedItem = menuList.get(selectedRow);
	        int qty = (int) spnQuantity.getValue();
	        // Kiểm tra món đã có trong Order chưa, nếu có thì cộng dồn số lượng
	        boolean exists = false;
	        for (OrderItem orderItem : currentOrder) {
	        if (orderItem.getMenuItem().getId().equals(selectedItem.getId())) {
	        orderItem.setQuantity(orderItem.getQuantity() + qty);
	        exists = true;
	        break;
	        }
	        }
	        if (!exists) {
	        currentOrder.add(new OrderItem(selectedItem, qty));
	        }
	        spnQuantity.setValue(1);
	        updateOrderTable();
	        }
	        private void updateOrderTable() {
	        orderTableModel.setRowCount(0);
	        double total = 0;
	        for (OrderItem item : currentOrder) {
	        double subtotal = item.getSubtotal();
	        total += subtotal;
	        orderTableModel.addRow(new Object[]{
	        item.getMenuItem().getName(),
	        df.format(item.getMenuItem().getPrice()),
	        item.getQuantity(),
	        df.format(subtotal)
	        });
	        }
	        lblTotalAmount.setText("TỔNG CỘNG: " + df.format(total));
	        }
	        private void processCheckout() {
	        if (currentOrder.isEmpty()) {
	        JOptionPane.showMessageDialog(this, "Bàn hiện tại chưa gọi món nào!");
	        return;
	        }
	        String table = (String) cbTable.getSelectedItem();
	        String time = LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss"));
	        StringBuilder receipt = new StringBuilder();
	        receipt.append("========== HÓA ĐƠN THANH TOÁN ==========\n");
	        receipt.append("Bàn: ").append(table).append("\n");
	        receipt.append("Thời gian: ").append(time).append("\n");
	        receipt.append("-----------------------------------------\n");
	        double total = 0;
	        for (OrderItem item : currentOrder) {
	        receipt.append(String.format("%-22s x%-3d %12s\n",
	        item.getMenuItem().getName(),
	        item.getQuantity(),
	        df.format(item.getSubtotal())));
	        total += item.getSubtotal();
	        }
	        receipt.append("-----------------------------------------\n");
	        receipt.append("TỔNG THANH TOÁN: ").append(df.format(total)).append("\n");
	        receipt.append("=========================================\n");
	        receipt.append("      Cảm ơn quý khách và hẹn gặp lại!   ");
	        JTextArea textArea = new JTextArea(receipt.toString());
	        textArea.setFont(new Font("Monospaced", Font.PLAIN, 13));
	        textArea.setEditable(false);
	        JOptionPane.showMessageDialog(this, new JScrollPane(textArea), "Hóa Đơn - " + table, JOptionPane.INFORMATION_MESSAGE);
	        // Reset bàn sau khi thanh toán
	        currentOrder.clear();
	        updateOrderTable();
	        }
	        public static void main(String[] args) {
	        // Làm mượt giao diện theo hệ điều hành
	        try {
	        UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
	        } catch (Exception ignored) {}
	        SwingUtilities.invokeLater(() -> {
	        new RestaurantApp().setVisible(true);
	        });
	        }
	        }

