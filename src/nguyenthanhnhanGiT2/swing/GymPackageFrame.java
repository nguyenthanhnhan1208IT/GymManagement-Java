package nguyenthanhnhanGiT2.swing;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.text.DecimalFormat;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import javax.swing.table.DefaultTableModel;

import nguyenthanhnhanGiT2.dao.GymPackageDAO;
import nguyenthanhnhanGiT2.entity.GymPackage;

public class GymPackageFrame extends JFrame {

    private static final long serialVersionUID = 1L;
    private static final DecimalFormat PRICE_FORMAT = new DecimalFormat("#,###");

    private JTextField txtName;
    private JTextField txtDuration;
    private JTextField txtPrice;
    private JTextField txtDescription;
    private JTextField txtSearch;

    private JButton btnAdd;
    private JButton btnUpdate;
    private JButton btnDelete;
    private JButton btnRefresh;
    private JButton btnSearch;
    private JButton btnShowAll;

    private JTable table;
    private DefaultTableModel model;

    private final GymPackageDAO dao = new GymPackageDAO();

    public GymPackageFrame() {
        setTitle("QUẢN LÝ GÓI TẬP GYM");
        setSize(950, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        initComponents();
        initEvents();
        loadPackages();
    }

    private void initComponents() {
        JLabel lblTitle = new JLabel("QUẢN LÝ GÓI TẬP GYM", JLabel.CENTER);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 25));

        JPanel pnlForm = new JPanel(new GridLayout(4, 2, 10, 10));
        pnlForm.setBorder(BorderFactory.createTitledBorder("Thông tin gói tập"));

        txtName = new JTextField();
        txtDuration = new JTextField();
        txtPrice = new JTextField();
        txtDescription = new JTextField();

        pnlForm.add(new JLabel("Tên gói tập:"));
        pnlForm.add(txtName);

        pnlForm.add(new JLabel("Thời hạn (ngày):"));
        pnlForm.add(txtDuration);

        pnlForm.add(new JLabel("Giá tiền (VNĐ):"));
        pnlForm.add(txtPrice);

        pnlForm.add(new JLabel("Mô tả:"));
        pnlForm.add(txtDescription);

        txtSearch = new JTextField(20);
        btnSearch = new JButton("Tìm kiếm");
        btnShowAll = new JButton("Hiển thị tất cả");

        JPanel pnlSearch = new JPanel(new FlowLayout(FlowLayout.LEFT));
        pnlSearch.add(new JLabel("Tìm tên gói:"));
        pnlSearch.add(txtSearch);
        pnlSearch.add(btnSearch);
        pnlSearch.add(btnShowAll);

        model = new DefaultTableModel(
                new String[]{"Mã gói", "Tên gói", "Thời hạn (ngày)", "Giá tiền", "Mô tả"},
                0
        ) {
            private static final long serialVersionUID = 1L;

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        table = new JTable(model);
        table.setRowHeight(25);
        JScrollPane scrollPane = new JScrollPane(table);

        btnAdd = new JButton("Thêm");
        btnUpdate = new JButton("Sửa");
        btnDelete = new JButton("Xóa");
        btnRefresh = new JButton("Làm mới");

        JPanel pnlButtons = new JPanel();
        pnlButtons.add(btnAdd);
        pnlButtons.add(btnUpdate);
        pnlButtons.add(btnDelete);
        pnlButtons.add(btnRefresh);

        JPanel pnlTop = new JPanel(new BorderLayout(10, 10));
        pnlTop.add(lblTitle, BorderLayout.NORTH);
        pnlTop.add(pnlForm, BorderLayout.CENTER);
        pnlTop.add(pnlSearch, BorderLayout.SOUTH);

        setLayout(new BorderLayout(10, 10));
        add(pnlTop, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(pnlButtons, BorderLayout.SOUTH);
    }

    private void initEvents() {
        btnAdd.addActionListener(e -> addPackage());
        btnUpdate.addActionListener(e -> updatePackage());
        btnDelete.addActionListener(e -> deletePackage());

        btnRefresh.addActionListener(e -> {
            txtSearch.setText("");
            clearForm();
            loadPackages();
        });

        btnSearch.addActionListener(e -> searchPackage());
        txtSearch.addActionListener(e -> searchPackage());

        btnShowAll.addActionListener(e -> {
            txtSearch.setText("");
            loadPackages();
        });

        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                showSelectedPackage();
            }
        });
    }

    private String formatPrice(double price) {
        return PRICE_FORMAT.format(price);
    }

    private double parsePriceInput(String rawPrice) {
        String normalized = rawPrice.trim().replace(",", "").replace(".", "");
        return Double.parseDouble(normalized);
    }

    private void renderPackages(List<GymPackage> list) {
        model.setRowCount(0);
        if (list == null) {
            return;
        }
        for (GymPackage p : list) {
            model.addRow(new Object[]{
                    p.getPackageId(),
                    p.getPackageName(),
                    p.getDuration(),
                    formatPrice(p.getPrice()),
                    p.getDescription()
            });
        }
    }

    private void loadPackages() {
        renderPackages(dao.getAll());
    }

    private GymPackage getFormData(int id) {
        String name = txtName.getText().trim();
        String durationText = txtDuration.getText().trim();
        String priceText = txtPrice.getText().trim();
        String description = txtDescription.getText().trim();

        if (name.isEmpty() || durationText.isEmpty() || priceText.isEmpty()) {
            throw new IllegalArgumentException(
                    "Vui lòng nhập đầy đủ tên gói tập, thời hạn và giá tiền!"
            );
        }

        int duration;
        double price;

        try {
            duration = Integer.parseInt(durationText);
            price = parsePriceInput(priceText);
        } catch (NumberFormatException ex) {
            throw new IllegalArgumentException(
                    "Thời hạn phải là số nguyên và giá tiền phải là số hợp lệ!"
            );
        }

        if (duration <= 0) {
            throw new IllegalArgumentException("Thời hạn gói tập phải lớn hơn 0 ngày!");
        }

        if (price < 0) {
            throw new IllegalArgumentException("Giá tiền không được nhỏ hơn 0!");
        }

        return new GymPackage(id, name, duration, price, description);
    }

    private void addPackage() {
        try {
            GymPackage p = getFormData(0);
            if (dao.insert(p)) {
                JOptionPane.showMessageDialog(this, "Thêm gói tập thành công!");
                loadPackages();
                clearForm();
            } else {
                JOptionPane.showMessageDialog(this, "Thêm gói tập thất bại!");
            }
        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(this, e.getMessage(), "Cảnh báo", JOptionPane.WARNING_MESSAGE);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Không thể thêm gói tập. Vui lòng thử lại!", "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void updatePackage() {
        int row = table.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn gói tập cần sửa trên bảng!");
            return;
        }

        try {
            int id = Integer.parseInt(model.getValueAt(row, 0).toString());
            GymPackage p = getFormData(id);

            if (dao.update(p)) {
                JOptionPane.showMessageDialog(this, "Cập nhật gói tập thành công!");
                loadPackages();
                clearForm();
            } else {
                JOptionPane.showMessageDialog(this, "Cập nhật gói tập thất bại!");
            }
        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(this, e.getMessage(), "Cảnh báo", JOptionPane.WARNING_MESSAGE);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Không thể cập nhật gói tập. Vui lòng thử lại!", "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void deletePackage() {
        int row = table.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn gói tập cần xóa trên bảng!");
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Bạn có chắc chắn muốn xóa gói tập này?",
                "Xác nhận xóa",
                JOptionPane.YES_NO_OPTION
        );

        if (confirm == JOptionPane.YES_OPTION) {
            try {
                int id = Integer.parseInt(model.getValueAt(row, 0).toString());
                if (dao.delete(id)) {
                    JOptionPane.showMessageDialog(this, "Xóa gói tập thành công!");
                    loadPackages();
                    clearForm();
                } else {
                    JOptionPane.showMessageDialog(
                            this,
                            "Xóa thất bại! Gói tập có thể đang được sử dụng."
                    );
                }
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Không thể xóa gói tập. Vui lòng thử lại!", "Lỗi", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void searchPackage() {
        String keyword = txtSearch.getText().trim().toLowerCase();
        List<GymPackage> all = dao.getAll();
        if (all == null) {
            model.setRowCount(0);
            return;
        }

        List<GymPackage> filtered = all.stream()
                .filter(p -> p.getPackageName() != null
                        && p.getPackageName().toLowerCase().contains(keyword))
                .toList();

        renderPackages(filtered);
    }

    private void showSelectedPackage() {
        int row = table.getSelectedRow();
        if (row == -1) {
            return;
        }

        Object name = model.getValueAt(row, 1);
        Object duration = model.getValueAt(row, 2);
        Object price = model.getValueAt(row, 3);
        Object description = model.getValueAt(row, 4);

        txtName.setText(name == null ? "" : name.toString());
        txtDuration.setText(duration == null ? "" : duration.toString());
        txtPrice.setText(price == null ? "" : price.toString());
        txtDescription.setText(description == null ? "" : description.toString());
    }

    private void clearForm() {
        txtName.setText("");
        txtDuration.setText("");
        txtPrice.setText("");
        txtDescription.setText("");
        table.clearSelection();
        txtName.requestFocusInWindow();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new GymPackageFrame().setVisible(true));
    }
}