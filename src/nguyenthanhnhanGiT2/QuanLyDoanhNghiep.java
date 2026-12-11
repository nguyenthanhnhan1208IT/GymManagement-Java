package nguyenthanhnhanGiT2;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.List;

// 1. Lớp đối tượng Nhân Sự (Model)
class NhanSu {
    private String maNV;
    private String hoTen;
    private String soDienThoai;
    private String chucVu; // Giám đốc, Trưởng phòng, Nhân viên

    public NhanSu(String maNV, String hoTen, String soDienThoai, String chucVu) {
        this.maNV = maNV;
        this.hoTen = hoTen;
        this.soDienThoai = soDienThoai;
        this.chucVu = chucVu;
    }

    public String getMaNV() { return maNV; }
    public void setMaNV(String maNV) { this.maNV = maNV; }
    public String getHoTen() { return hoTen; }
    public void setHoTen(String hoTen) { this.hoTen = hoTen; }
    public String getSoDienThoai() { return soDienThoai; }
    public void setSoDienThoai(String soDienThoai) { this.soDienThoai = soDienThoai; }
    public String getChucVu() { return chucVu; }
    public void setChucVu(String chucVu) { this.chucVu = chucVu; }
}

// 2. Lớp giao diện quản lý chính (View & Controller)
public class QuanLyDoanhNghiep extends JFrame {
    private List<NhanSu> danhSachNhanSu;
    private DefaultTableModel tableModel;
    private JTable tblNhanSu;

    private JTextField txtMaNV, txtHoTen, txtSDT;
    private JComboBox<String> cboChucVu, cboLocChucVu;
    private JLabel lblThongKe;

    public QuanLyDoanhNghiep() {
        danhSachNhanSu = new ArrayList<>();
        // Dữ liệu mẫu ban đầu
        danhSachNhanSu.add(new NhanSu("GD01", "Nguyễn Thành Nhân", "0905111222", "Giám đốc"));
        danhSachNhanSu.add(new NhanSu("TP01", "Trần Minh Tuấn", "0912333444", "Trưởng phòng"));
        danhSachNhanSu.add(new NhanSu("TP02", "Lê Thị Thu Hà", "0988555666", "Trưởng phòng"));
        danhSachNhanSu.add(new NhanSu("NV01", "Phạm Hoàng Nam", "0935777888", "Nhân viên"));
        danhSachNhanSu.add(new NhanSu("NV02", "Đặng Ngọc Ánh", "0977999000", "Nhân viên"));

        // Cấu hình cửa sổ chính
        setTitle("Hệ Thống Quản Lý Nhân Sự Doanh Nghiệp");
        setSize(920, 560);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // --- PHẦN TRÊN: HEADER & THỐNG KÊ ---
        JPanel pnlHeader = new JPanel(new GridLayout(2, 1));
        pnlHeader.setBackground(new Color(27, 79, 114));
        pnlHeader.setBorder(BorderFactory.createEmptyBorder(12, 15, 12, 15));

        JLabel lblTitle = new JLabel("HỆ THỐNG QUẢN LÝ NHÂN SỰ DOANH NGHIỆP", SwingConstants.CENTER);
        lblTitle.setFont(new Font("SansSerif", Font.BOLD, 22));
        lblTitle.setForeground(Color.WHITE);

        lblThongKe = new JLabel("", SwingConstants.CENTER);
        lblThongKe.setFont(new Font("SansSerif", Font.PLAIN, 14));
        lblThongKe.setForeground(new Color(174, 214, 241));

        pnlHeader.add(lblTitle);
        pnlHeader.add(lblThongKe);
        add(pnlHeader, BorderLayout.NORTH);

        // --- PHẦN TRÁI: FORM NHẬP THÔNG TIN ---
        JPanel pnlLeft = new JPanel(new BorderLayout());
        pnlLeft.setPreferredSize(new Dimension(310, 0));
        pnlLeft.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createEmptyBorder(5, 15, 15, 5),
                BorderFactory.createTitledBorder("Thông Tin Nhân Sự")
        ));

        JPanel pnlForm = new JPanel(new GridLayout(8, 1, 5, 5));
        pnlForm.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        txtMaNV = new JTextField();
        txtHoTen = new JTextField();
        txtSDT = new JTextField();
        String[] dsChucVu = {"Giám đốc", "Trưởng phòng", "Nhân viên"};
        cboChucVu = new JComboBox<>(dsChucVu);

        pnlForm.add(new JLabel("Mã Nhân Sự (VD: GD01, TP01, NV01):"));
        pnlForm.add(txtMaNV);
        pnlForm.add(new JLabel("Họ và Tên:"));
        pnlForm.add(txtHoTen);
        pnlForm.add(new JLabel("Số Điện Thoại:"));
        pnlForm.add(txtSDT);
        pnlForm.add(new JLabel("Chức Vụ:"));
        pnlForm.add(cboChucVu);

        // Các nút chức năng
        JPanel pnlButtons = new JPanel(new GridLayout(2, 2, 8, 8));
        pnlButtons.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JButton btnThem = taoNutBam("Thêm Mới", new Color(39, 174, 96));
        JButton btnSua = taoNutBam("Cập Nhật", new Color(41, 128, 185));
        JButton btnXoa = taoNutBam("Xóa", new Color(192, 57, 43));
        JButton btnLamMoi = taoNutBam("Làm Mới Form", new Color(127, 140, 141));

        pnlButtons.add(btnThem);
        pnlButtons.add(btnSua);
        pnlButtons.add(btnXoa);
        pnlButtons.add(btnLamMoi);

        pnlLeft.add(pnlForm, BorderLayout.CENTER);
        pnlLeft.add(pnlButtons, BorderLayout.SOUTH);
        add(pnlLeft, BorderLayout.WEST);

        // --- PHẦN PHẢI: BẢNG DANH SÁCH & BỘ LỌC ---
        JPanel pnlRight = new JPanel(new BorderLayout(5, 10));
        pnlRight.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createEmptyBorder(5, 5, 15, 15),
                BorderFactory.createTitledBorder("Danh Sách Nhân Sự Công Ty")
        ));

        // Thanh lọc theo chức vụ
        JPanel pnlFilter = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        pnlFilter.add(new JLabel("Lọc theo chức vụ: "));
        cboLocChucVu = new JComboBox<>(new String[]{"Tất cả", "Giám đốc", "Trưởng phòng", "Nhân viên"});
        pnlFilter.add(cboLocChucVu);
        pnlRight.add(pnlFilter, BorderLayout.NORTH);

        // Bảng dữ liệu
        String[] columns = {"Mã NS", "Họ và Tên", "Số Điện Thoại", "Chức Vụ"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // Không cho sửa trực tiếp trên ô bảng
            }
        };
        tblNhanSu = new JTable(tableModel);
        tblNhanSu.setRowHeight(28);
        tblNhanSu.setFont(new Font("SansSerif", Font.PLAIN, 13));
        tblNhanSu.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 13));
        tblNhanSu.getTableHeader().setBackground(new Color(214, 234, 248));

        // Tô màu phân biệt chức vụ trong bảng
        tblNhanSu.getColumnModel().getColumn(3).setCellRenderer(new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
                Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                String role = value.toString();
                setFont(new Font("SansSerif", Font.BOLD, 13));
                if (role.equals("Giám đốc")) {
                    setForeground(new Color(192, 57, 43)); // Đỏ đậm
                } else if (role.equals("Trưởng phòng")) {
                    setForeground(new Color(211, 84, 0)); // Cam đậm
                } else {
                    setForeground(new Color(41, 128, 185)); // Xanh dương
                }
                return c;
            }
        });

        pnlRight.add(new JScrollPane(tblNhanSu), BorderLayout.CENTER);
        add(pnlRight, BorderLayout.CENTER);

        // --- XỬ LÝ SỰ KIỆN ---
        // 1. Click vào dòng trên bảng -> Đổ dữ liệu lên Form
        tblNhanSu.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int row = tblNhanSu.getSelectedRow();
                if (row >= 0) {
                    txtMaNV.setText(tableModel.getValueAt(row, 0).toString());
                    txtMaNV.setEditable(false); // Khóa mã khi đang chọn để sửa
                    txtHoTen.setText(tableModel.getValueAt(row, 1).toString());
                    txtSDT.setText(tableModel.getValueAt(row, 2).toString());
                    cboChucVu.setSelectedItem(tableModel.getValueAt(row, 3).toString());
                }
            }
        });

        // 2. Nút Thêm Mới
        btnThem.addActionListener(e -> {
            String ma = txtMaNV.getText().trim().toUpperCase();
            String ten = txtHoTen.getText().trim();
            String sdt = txtSDT.getText().trim();
            String chucVu = cboChucVu.getSelectedItem().toString();

            if (ma.isEmpty() || ten.isEmpty() || sdt.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Vui lòng nhập đầy đủ Mã, Tên và SĐT!", "Cảnh báo", JOptionPane.WARNING_MESSAGE);
                return;
            }
            if (timTheoMa(ma) != null) {
                JOptionPane.showMessageDialog(this, "Mã nhân sự đã tồn tại! Vui lòng nhập mã khác.", "Lỗi", JOptionPane.ERROR_MESSAGE);
                return;
            }

            danhSachNhanSu.add(new NhanSu(ma, ten, sdt, chucVu));
            capNhatBangVaThongKe();
            lamMoiForm();
            JOptionPane.showMessageDialog(this, "Thêm nhân sự thành công!");
        });

        // 3. Nút Cập Nhật (Sửa)
        btnSua.addActionListener(e -> {
            String ma = txtMaNV.getText().trim();
            NhanSu ns = timTheoMa(ma);
            if (ns == null) {
                JOptionPane.showMessageDialog(this, "Vui lòng chọn một người từ bảng để cập nhật!", "Thông báo", JOptionPane.WARNING_MESSAGE);
                return;
            }
            ns.setHoTen(txtHoTen.getText().trim());
            ns.setSoDienThoai(txtSDT.getText().trim());
            ns.setChucVu(cboChucVu.getSelectedItem().toString());

            capNhatBangVaThongKe();
            lamMoiForm();
            JOptionPane.showMessageDialog(this, "Cập nhật thông tin thành công!");
        });

        // 4. Nút Xóa
        btnXoa.addActionListener(e -> {
            String ma = txtMaNV.getText().trim();
            NhanSu ns = timTheoMa(ma);
            if (ns == null) {
            	JOptionPane.showMessageDialog(this, "Vui lòng chọn một người từ bảng để xóa!", "Thông báo", JOptionPane.WARNING_MESSAGE);
            	return;
            	}
            	int confirm = JOptionPane.showConfirmDialog(this, "Bạn chắc chắn muốn xóa " + ns.getHoTen() + "?", "Xác nhận xóa", JOptionPane.YES_NO_OPTION);
            	if (confirm == JOptionPane.YES_OPTION) {
            	danhSachNhanSu.remove(ns);
            	capNhatBangVaThongKe();
            	lamMoiForm();
            	}
            	});
            	// 5. Nút Làm Mới Form
            	btnLamMoi.addActionListener(e -> lamMoiForm());
            	// 6. Sự kiện Lọc theo chức vụ
            	cboLocChucVu.addActionListener(e -> capNhatBangVaThongKe());
            	// Hiển thị dữ liệu ban đầu
            	capNhatBangVaThongKe();
            	}
            	private JButton taoNutBam(String text, Color bgColor) {
            	JButton btn = new JButton(text);
            	btn.setBackground(bgColor);
            	btn.setForeground(Color.WHITE);
            	btn.setFont(new Font("SansSerif", Font.BOLD, 12));
            	btn.setFocusPainted(false);
            	btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
            	return btn;
            	}
            	private NhanSu timTheoMa(String ma) {
            	for (NhanSu ns : danhSachNhanSu) {
            	if (ns.getMaNV().equalsIgnoreCase(ma)) return ns;
            	}
            	return null;
            	}
            	private void lamMoiForm() {
            	txtMaNV.setText("");
            	txtMaNV.setEditable(true);
            	txtHoTen.setText("");
            	txtSDT.setText("");
            	cboChucVu.setSelectedIndex(0);
            	tblNhanSu.clearSelection();
            	}
            	private void capNhatBangVaThongKe() {
            	tableModel.setRowCount(0);
            	String dieuKienLoc = cboLocChucVu.getSelectedItem().toString();
            	int soGD = 0, soTP = 0, soNV = 0;
            	for (NhanSu ns : danhSachNhanSu) {
            	// Đếm số lượng từng cấp bậc
            	switch (ns.getChucVu()) {
            	case "Giám đốc": soGD++; break;
            	case "Trưởng phòng": soTP++; break;
            	case "Nhân viên": soNV++; break;
            	}
            	// Hiển thị lên bảng theo bộ lọc
            	if (dieuKienLoc.equals("Tất cả") || ns.getChucVu().equals(dieuKienLoc)) {
            	tableModel.addRow(new Object[]{ns.getMaNV(), ns.getHoTen(), ns.getSoDienThoai(), ns.getChucVu()});
            	}
            	}
            	lblThongKe.setText(String.format(
            	"Tổng nhân sự: %d   |   Giám đốc: %d   |   Trưởng phòng: %d   |   Nhân viên: %d",
            	danhSachNhanSu.size(), soGD, soTP, soNV
            	));
            	}
            	public static void main(String[] args) {
            	try {
            	UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
            	} catch (Exception ignored) {}
            	SwingUtilities.invokeLater(() -> {
            	new QuanLyDoanhNghiep().setVisible(true);
            	});
            	}
            	}