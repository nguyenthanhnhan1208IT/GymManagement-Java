package nguyenthanhnhanGiT2;


	import javax.swing.*;
	import javax.swing.table.DefaultTableModel;
	import java.awt.*;
	import java.sql.*;
	import java.time.LocalDate;

	public class MemberManagementFrame extends JFrame {

	    /**
		 * 
		 */
		private static final long serialVersionUID = 1L;
		// Cấu hình kết nối đúng Database gym_db của bạn
	    private static final String DB_URL = "jdbc:mysql://localhost:3306/gym_db?useSSL=false&serverTimezone=UTC";
	    private static final String DB_USER = "root";
	    private static final String DB_PASS = "Nhan211280@px123"; // Điền mật khẩu MySQL của bạn nếu có

	    private JTextField txtId, txtName, txtPhone, txtEmail, txtSearch;
	    private JComboBox<PackageItem> cbPackage;
	    private JTable table;
	    private DefaultTableModel tableModel;
	    private JLabel lblTotalRevenue;

	    // Đối tượng đại diện cho 1 dòng trong bảng packages
	    static class PackageItem {
	        int id;
	        String name;
	        int days;
	        double price;

	        public PackageItem(int id, String name, int days, double price) {
	            this.id = id;
	            this.name = name;
	            this.days = days;
	            this.price = price;
	        }

	        @Override
	        public String toString() {
	            return String.format("%s (%d ngày - %,.0f VNĐ)", name, days, price);
	        }
	    }

	    public MemberManagementFrame() {
	        setTitle("Quản Lý Hội Viên & Đăng Ký Gói Tập (gym_db)");
	        setSize(1020, 580);
	        setLocationRelativeTo(null);
	        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
	        setLayout(new BorderLayout(10, 10));

	        // --- PANEL TRÁI: NHẬP THÔNG TIN HỘI VIÊN ---
	        JPanel leftPanel = new JPanel(new BorderLayout(5, 10));
	        leftPanel.setBorder(BorderFactory.createTitledBorder("Thông tin hội viên"));
	        leftPanel.setPreferredSize(new Dimension(330, 0));

	        JPanel formPanel = new JPanel(new GridLayout(5, 2, 8, 12));
	        txtId = new JTextField();
	        txtId.setEditable(false); // Tự tăng AUTO_INCREMENT trong DB
	        txtName = new JTextField();
	        txtPhone = new JTextField();
	        txtEmail = new JTextField();
	        cbPackage = new JComboBox<>();

	        formPanel.add(new JLabel("Mã HV (Tự động):")); formPanel.add(txtId);
	        formPanel.add(new JLabel("Họ và tên (*):")); formPanel.add(txtName);
	        formPanel.add(new JLabel("Số điện thoại:")); formPanel.add(txtPhone);
	        formPanel.add(new JLabel("Email:")); formPanel.add(txtEmail);
	        formPanel.add(new JLabel("Chọn gói tập:")); formPanel.add(cbPackage);

	        JPanel btnPanel = new JPanel(new GridLayout(2, 2, 8, 8));
	        JButton btnAdd = new JButton("Thêm & Đăng ký");
	        JButton btnUpdate = new JButton("Sửa thông tin");
	        JButton btnRenew = new JButton("Đăng ký / Gia hạn");
	        JButton btnDelete = new JButton("Xóa hội viên");

	        btnPanel.add(btnAdd);
	        btnPanel.add(btnUpdate);
	        btnPanel.add(btnRenew);
	        btnPanel.add(btnDelete);

	        leftPanel.add(formPanel, BorderLayout.NORTH);
	        leftPanel.add(btnPanel, BorderLayout.SOUTH);

	        // --- PANEL GIỮA: TÌM KIẾM & BẢNG DANH SÁCH ---
	        JPanel centerPanel = new JPanel(new BorderLayout(5, 8));
	        JPanel topBar = new JPanel(new FlowLayout(FlowLayout.LEFT));
	        txtSearch = new JTextField(20);
	        JButton btnSearch = new JButton("Tìm kiếm");
	        JButton btnReload = new JButton("Làm mới");
	        topBar.add(new JLabel("Tìm Tên / SĐT:"));
	        topBar.add(txtSearch);
	        topBar.add(btnSearch);
	        topBar.add(btnReload);

	        String[] cols = {"Mã HV", "Họ tên", "SĐT", "Email", "Gói tập hiện tại", "Ngày bắt đầu", "Ngày hết hạn", "Trạng thái"};
	        tableModel = new DefaultTableModel(cols, 0) {
	            @Override
	            public boolean isCellEditable(int row, int column) {
	                return false;
	            }
	        };
	        table = new JTable(tableModel);
	        table.setRowHeight(25);

	        JPanel bottomBar = new JPanel(new FlowLayout(FlowLayout.RIGHT));
	        lblTotalRevenue = new JLabel("Tổng doanh thu: 0 VNĐ");
	        lblTotalRevenue.setFont(new Font("Arial", Font.BOLD, 14));
	        lblTotalRevenue.setForeground(new Color(0, 128, 0));
	        bottomBar.add(lblTotalRevenue);

	        centerPanel.add(topBar, BorderLayout.NORTH);
	        centerPanel.add(new JScrollPane(table), BorderLayout.CENTER);
	        centerPanel.add(bottomBar, BorderLayout.SOUTH);

	        add(leftPanel, BorderLayout.WEST);
	        add(centerPanel, BorderLayout.CENTER);

	        // --- XỬ LÝ SỰ KIỆN ---
	        btnAdd.addActionListener(e -> addMemberWithPackage());
	        btnUpdate.addActionListener(e -> updateMember());
	        btnRenew.addActionListener(e -> registerOrRenewPackage());
	        btnDelete.addActionListener(e -> deleteMember());
	        btnSearch.addActionListener(e -> loadMembers(txtSearch.getText().trim()));
	        btnReload.addActionListener(e -> {
	            txtSearch.setText("");
	            clearForm();
	            loadPackages();
	            loadMembers("");
	        });

	        // Click vào dòng trên bảng sẽ đổ dữ liệu lên form
	        table.getSelectionModel().addListSelectionListener(e -> {
	            int row = table.getSelectedRow();
	            if (row >= 0) {
	                txtId.setText(tableModel.getValueAt(row, 0).toString());
	                txtName.setText(tableModel.getValueAt(row, 1).toString());
	                txtPhone.setText(tableModel.getValueAt(row, 2) != null ? tableModel.getValueAt(row, 2).toString() : "");
	                txtEmail.setText(tableModel.getValueAt(row, 3) != null ? tableModel.getValueAt(row, 3).toString() : "");
	            }
	        });

	        loadPackages();
	        loadMembers("");
	    }

	    private Connection getConnection() throws SQLException {
	        return DriverManager.getConnection(DB_URL, DB_USER, DB_PASS);
	    }

	    // 1. Tải danh sách từ bảng packages vào JComboBox
	    public void loadPackages() {
	        cbPackage.removeAllItems();
	        String sql = "SELECT package_id, package_name, duration_days, price FROM packages";
	        try (Connection conn = getConnection();
	             PreparedStatement ps = conn.prepareStatement(sql);
	             ResultSet rs = ps.executeQuery()) {
	            while (rs.next()) {
	                cbPackage.addItem(new PackageItem(
	                        rs.getInt("package_id"),
	                        rs.getString("package_name"),
	                        rs.getInt("duration_days"),
	                        rs.getDouble("price")
	                ));
	            }
	        } catch (SQLException e) {
	            JOptionPane.showMessageDialog(this, "Lỗi tải bảng packages: " + e.getMessage());
	        }
	    }

	    // 2. Tải danh sách hội viên + gói đăng ký mới nhất từ 3 bảng
	    public void loadMembers(String keyword) {
	        tableModel.setRowCount(0);
	        String sql = "SELECT m.member_id, m.full_name, m.phone, m.email, "
	                + "p.package_name, r.start_date, r.end_date, r.status "
	                + "FROM members m "
	                + "LEFT JOIN registrations r ON r.registration_id = ("
	                + "    SELECT MAX(r2.registration_id) FROM registrations r2 WHERE r2.member_id = m.member_id"
	                + ") "
	                + "LEFT JOIN packages p ON r.package_id = p.package_id "
	                + "WHERE m.full_name LIKE ? OR m.phone LIKE ? "
	                + "ORDER BY m.member_id ASC";

	        try (Connection conn = getConnection();
	             PreparedStatement ps = conn.prepareStatement(sql)) {
	            String kw = "%" + keyword + "%";
	            ps.setString(1, kw);
	            ps.setString(2, kw);
	            ResultSet rs = ps.executeQuery();
	            LocalDate today = LocalDate.now();

	            while (rs.next()) {
	                Date endSql = rs.getDate("end_date");
	                String statusText = "Chưa đăng ký";
	                if (endSql != null) {
	                    statusText = !today.isAfter(endSql.toLocalDate()) ? "Active (Còn hạn)" : "Expired (Hết hạn)";
	                }

	                tableModel.addRow(new Object[]{
	                        rs.getInt("member_id"),
	                        rs.getString("full_name"),
	                        rs.getString("phone"),
	                        rs.getString("email"),
	                        rs.getString("package_name") != null ? rs.getString("package_name") : "-",
	                        rs.getDate("start_date") != null ? rs.getDate("start_date") : "-",
	                        endSql != null ? endSql : "-",
	                        statusText
	                });
	            }
	            updateRevenueLabel();
	        } catch (SQLException e) {
	            JOptionPane.showMessageDialog(this, "Lỗi tải hội viên: " + e.getMessage());
	        }
	    }

	    // 3. Thêm hội viên mới vào members và tạo luôn hóa đơn vào registrations
	    private void addMemberWithPackage() {
	        String name = txtName.getText().trim();
	        String phone = txtPhone.getText().trim();
	        String email = txtEmail.getText().trim();
	        PackageItem pkg = (PackageItem) cbPackage.getSelectedItem();

	        if (name.isEmpty() || pkg == null) {
	            JOptionPane.showMessageDialog(this, "Vui lòng nhập Họ tên và chọn Gói tập!");
	            return;
	        }

	        String insertMemberSql = "INSERT INTO members (full_name, phone, email) VALUES (?, ?, ?)";
	        String insertRegSql = "INSERT INTO registrations (member_id, package_id, start_date, end_date, total_price, status) VALUES (?, ?, ?, ?, ?, ?)";

	        try (Connection conn = getConnection()) {
	            conn.setAutoCommit(false);
	            try (PreparedStatement psMem = conn.prepareStatement(insertMemberSql, Statement.RETURN_GENERATED_KEYS)) {
	                psMem.setString(1, name);
	                psMem.setString(2, phone);
	                psMem.setString(3, email);
	                psMem.executeUpdate();

	                ResultSet keys = psMem.getGeneratedKeys();
	                if (keys.next()) {
	                    int newMemberId = keys.getInt(1);
	                    LocalDate start = LocalDate.now();
	                    LocalDate end = start.plusDays(pkg.days);
	                    try (PreparedStatement psReg = conn.prepareStatement(insertRegSql)) {
	                    psReg.setInt(1, newMemberId);
	                    psReg.setInt(2, pkg.id);
	                    psReg.setDate(3, Date.valueOf(start));
	                    psReg.setDate(4, Date.valueOf(end));
	                    psReg.setDouble(5, pkg.price);
	                    psReg.setString(6, "Active");
	                    psReg.executeUpdate();
	                    }
	                    }
	                    conn.commit();
	                    JOptionPane.showMessageDialog(this, "Thêm hội viên và đăng ký gói thành công!");
	                    clearForm();
	                    loadMembers("");
	                    } catch (SQLException ex) {
	                    conn.rollback();
	                    throw ex;
	                    }
	                    } catch (SQLException e) {
	                    JOptionPane.showMessageDialog(this, "Lỗi thêm hội viên: " + e.getMessage());
	                    }
	                    }
	                    // 4. Sửa thông tin cơ bản của hội viên
	                    private void updateMember() {
	                    if (txtId.getText().isEmpty()) {
	                    JOptionPane.showMessageDialog(this, "Vui lòng chọn 1 hội viên trên bảng để sửa!");
	                    return;
	                    }
	                    int memberId = Integer.parseInt(txtId.getText());
	                    String sql = "UPDATE members SET full_name = ?, phone = ?, email = ? WHERE member_id = ?";
	                    try (Connection conn = getConnection();
	                    PreparedStatement ps = conn.prepareStatement(sql)) {
	                    ps.setString(1, txtName.getText().trim());
	                    ps.setString(2, txtPhone.getText().trim());
	                    ps.setString(3, txtEmail.getText().trim());
	                    ps.setInt(4, memberId);
	                    ps.executeUpdate();
	                    JOptionPane.showMessageDialog(this, "Cập nhật thông tin thành công!");
	                    clearForm();
	                    loadMembers("");
	                    } catch (SQLException e) {
	                    JOptionPane.showMessageDialog(this, "Lỗi cập nhật: " + e.getMessage());
	                    }
	                    }
	                    // 5. Đăng ký gói mới / Gia hạn (tạo dòng mới trong bảng registrations)
	                    private void registerOrRenewPackage() {
	                    if (txtId.getText().isEmpty()) {
	                    JOptionPane.showMessageDialog(this, "Chọn hội viên trên bảng cần đăng ký/gia hạn gói!");
	                    return;
	                    }
	                    int memberId = Integer.parseInt(txtId.getText());
	                    PackageItem pkg = (PackageItem) cbPackage.getSelectedItem();
	                    if (pkg == null) return;
	                    String checkSql = "SELECT MAX(end_date) AS max_end FROM registrations WHERE member_id = ?";
	                    String insertSql = "INSERT INTO registrations (member_id, package_id, start_date, end_date, total_price, status) VALUES (?, ?, ?, ?, ?, ?)";
	                    try (Connection conn = getConnection();
	                    PreparedStatement psCheck = conn.prepareStatement(checkSql)) {
	                    psCheck.setInt(1, memberId);
	                    ResultSet rs = psCheck.executeQuery();
	                    LocalDate today = LocalDate.now();
	                    LocalDate start = today;
	                    if (rs.next() && rs.getDate("max_end") != null) {
	                    LocalDate lastEnd = rs.getDate("max_end").toLocalDate();
	                    if (lastEnd.isAfter(today)) {
	                    start = lastEnd.plusDays(1);
	                    }
	                    }
	                    LocalDate end = start.plusDays(pkg.days);
	                    try (PreparedStatement psInsert = conn.prepareStatement(insertSql)) {
	                    psInsert.setInt(1, memberId);
	                    psInsert.setInt(2, pkg.id);
	                    psInsert.setDate(3, Date.valueOf(start));
	                    psInsert.setDate(4, Date.valueOf(end));
	                    psInsert.setDouble(5, pkg.price);
	                    psInsert.setString(6, "Active");
	                    psInsert.executeUpdate();
	                    }
	                    JOptionPane.showMessageDialog(this, "Gia hạn thành công! Hạn mới đến: " + end);
	                    clearForm();
	                    loadMembers("");
	                    } catch (SQLException e) {
	                    JOptionPane.showMessageDialog(this, "Lỗi gia hạn: " + e.getMessage());
	                    }
	                    }
	                    // 6. Xóa hội viên (xóa registrations trước để không vướng khóa ngoại)
	                    private void deleteMember() {
	                    if (txtId.getText().isEmpty()) {
	                    JOptionPane.showMessageDialog(this, "Chọn hội viên trên bảng cần xóa!");
	                    return;
	                    }
	                    int memberId = Integer.parseInt(txtId.getText());
	                    int confirm = JOptionPane.showConfirmDialog(this, "Xóa hội viên mã " + memberId + " và toàn bộ lịch sử đăng ký?", "Xác nhận", JOptionPane.YES_NO_OPTION);
	                    if (confirm != JOptionPane.YES_OPTION) return;
	                    try (Connection conn = getConnection()) {
	                    conn.setAutoCommit(false);
	                    try (PreparedStatement psReg = conn.prepareStatement("DELETE FROM registrations WHERE member_id = ?");
	                    PreparedStatement psMem = conn.prepareStatement("DELETE FROM members WHERE member_id = ?")) {
	                    psReg.setInt(1, memberId);
	                    psReg.executeUpdate();
	                    psMem.setInt(1, memberId);
	                    psMem.executeUpdate();
	                    conn.commit();
	                    clearForm();
	                    loadMembers("");
	                    } catch (SQLException ex) {
	                    conn.rollback();
	                    throw ex;
	                    }
	                    } catch (SQLException e) {
	                    JOptionPane.showMessageDialog(this, "Lỗi xóa hội viên: " + e.getMessage());
	                    }
	                    }
	                    private void updateRevenueLabel() {
	                    String sql = "SELECT COALESCE(SUM(total_price), 0) FROM registrations";
	                    try (Connection conn = getConnection();
	                    Statement st = conn.createStatement();
	                    ResultSet rs = st.executeQuery(sql)) {
	                    if (rs.next()) {
	                    lblTotalRevenue.setText(String.format("Tổng doanh thu: %,.0f VNĐ", rs.getDouble(1)));
	                    }
	                    } catch (SQLException ignored) {
	                    }
	                    }
	                    private void clearForm() {
	                    txtId.setText("");
	                    txtName.setText("");
	                    txtPhone.setText("");
	                    txtEmail.setText("");
	                    table.clearSelection();
	                    }
	                    public static void main(String[] args) {
	                    SwingUtilities.invokeLater(() -> new MemberManagementFrame().setVisible(true));
	                    }
	                    }

