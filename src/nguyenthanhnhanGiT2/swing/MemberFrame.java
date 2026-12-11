
package nguyenthanhnhanGiT2.swing;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

import nguyenthanhnhanGiT2.dao.MemberDAO;
import nguyenthanhnhanGiT2.entity.Member;

public class MemberFrame extends JFrame {

    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private JTextField txtName;
    private JTextField txtPhone;
    private JTextField txtEmail;
    private JTextField txtSearch;

    private JComboBox<String> cboGender;

    private JTable table;
    private DefaultTableModel model;

    private MemberDAO dao = new MemberDAO();

    public MemberFrame() {

        setTitle("GYM MANAGEMENT - MEMBER");
        setSize(1000, 650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Tiêu đề
        JLabel lblTitle = new JLabel(
                "QUAN LY HOI VIEN PHONG GYM",
                JLabel.CENTER
        );

        lblTitle.setFont(new Font("Arial", Font.BOLD, 25));

        add(lblTitle, BorderLayout.NORTH);

        // Form nhập thông tin
        JPanel pnlForm = new JPanel(new GridLayout(4, 2, 10, 10));

        pnlForm.setBorder(
                BorderFactory.createTitledBorder("Thong tin hoi vien")
        );

        txtName = new JTextField();
        txtPhone = new JTextField();
        txtEmail = new JTextField();

        cboGender = new JComboBox<>(
                new String[]{"Nam", "Nu", "Khac"}
        );

        pnlForm.add(new JLabel("Ho va ten:"));
        pnlForm.add(txtName);

        pnlForm.add(new JLabel("So dien thoai:"));
        pnlForm.add(txtPhone);

        pnlForm.add(new JLabel("Email:"));
        pnlForm.add(txtEmail);

        pnlForm.add(new JLabel("Gioi tinh:"));
        pnlForm.add(cboGender);

        // Bảng hội viên
        model = new DefaultTableModel(
                new String[]{
                        "Ma hoi vien",
                        "Ho va ten",
                        "So dien thoai",
                        "Email",
                        "Gioi tinh",
                        "Ngay tham gia"
                }, 0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        table = new JTable(model);
        table.setRowHeight(25);

        JScrollPane scrollPane = new JScrollPane(table);

        // Khu vực tìm kiếm
        JPanel pnlSearch = new JPanel(new FlowLayout(FlowLayout.LEFT));

        txtSearch = new JTextField(20);

        JButton btnSearch = new JButton("Tim kiem");
        JButton btnShowAll = new JButton("Hien thi tat ca");

        pnlSearch.add(new JLabel("Tim theo ten:"));
        pnlSearch.add(txtSearch);
        pnlSearch.add(btnSearch);
        pnlSearch.add(btnShowAll);

        // Các nút chức năng
        JPanel pnlButtons = new JPanel();

        JButton btnAdd = new JButton("Them");
        JButton btnUpdate = new JButton("Sua");
        JButton btnDelete = new JButton("Xoa");
        JButton btnRefresh = new JButton("Lam moi");

        pnlButtons.add(btnAdd);
        pnlButtons.add(btnUpdate);
        pnlButtons.add(btnDelete);
        pnlButtons.add(btnRefresh);

        // Kết hợp giao diện
        JPanel pnlTop = new JPanel(new BorderLayout(10, 10));

        pnlTop.add(pnlForm, BorderLayout.CENTER);
        pnlTop.add(pnlSearch, BorderLayout.SOUTH);

        JPanel pnlBottom = new JPanel(new BorderLayout());

        pnlBottom.add(pnlButtons, BorderLayout.CENTER);

        add(pnlTop, BorderLayout.NORTH);

        // Đưa tiêu đề và form vào cùng khu vực phía trên
        JPanel pnlMain = new JPanel(new BorderLayout(10, 10));
        pnlMain.add(lblTitle, BorderLayout.NORTH);
        pnlMain.add(pnlTop, BorderLayout.CENTER);

        add(pnlMain, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(pnlBottom, BorderLayout.SOUTH);

        // Sự kiện nút
        btnAdd.addActionListener(e -> addMember());

        btnUpdate.addActionListener(e -> updateMember());

        btnDelete.addActionListener(e -> deleteMember());

        btnRefresh.addActionListener(e -> {
            clearForm();
            loadMembers();
        });

        btnSearch.addActionListener(e -> searchMember());

        btnShowAll.addActionListener(e -> {
            txtSearch.setText("");
            loadMembers();
        });

        // Chọn dòng trong bảng
        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                showSelectedMember();
            }
        });

        loadMembers();
    }

    // Hiển thị danh sách hội viên
    private void loadMembers() {

        model.setRowCount(0);

        List<Member> list = dao.getAll();

        for (Member m : list) {

            model.addRow(new Object[]{
                    m.getMemberId(),
                    m.getFullName(),
                    m.getPhone(),
                    m.getEmail(),
                    m.getGender(),
                    m.getJoinDate()
            });
        }
    }

    // Thêm hội viên
    private void addMember() {

        try {

            String name = txtName.getText().trim();
            String phone = txtPhone.getText().trim();
            String email = txtEmail.getText().trim();
            String gender = cboGender.getSelectedItem().toString();

            if (name.isEmpty() || phone.isEmpty()) {
                JOptionPane.showMessageDialog(
                        this,
                        "Vui long nhap ho ten va so dien thoai!"
                );
                return;
            }

            Member m = new Member(
                    0,
                    name,
                    phone,
                    email,
                    gender,
                    new java.sql.Date(System.currentTimeMillis())
            );

            if (dao.insert(m)) {

                JOptionPane.showMessageDialog(
                        this,
                        "Them hoi vien thanh cong!"
                );

                clearForm();
                loadMembers();

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Them that bai!"
                );
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }

    // Sửa hội viên
    private void updateMember() {

        int row = table.getSelectedRow();

        if (row == -1) {
            JOptionPane.showMessageDialog(
                    this,
                    "Vui long chon hoi vien can sua!"
            );
            return;
        }

        try {

            int id = Integer.parseInt(
                    model.getValueAt(row, 0).toString()
            );

            String name = txtName.getText().trim();
            String phone = txtPhone.getText().trim();
            String email = txtEmail.getText().trim();
            String gender = cboGender.getSelectedItem().toString();

            if (name.isEmpty() || phone.isEmpty()) {
                JOptionPane.showMessageDialog(
                        this,
                        "Ho ten va so dien thoai khong duoc de trong!"
                );
                return;
            }

            Member m = new Member(
                    id,
                    name,
                    phone,
                    email,
                    gender,
                    new java.sql.Date(System.currentTimeMillis())
            );

            if (dao.update(m)) {

                JOptionPane.showMessageDialog(
                        this,
                        "Cap nhat thanh cong!"
                );

                clearForm();
                loadMembers();

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Cap nhat that bai!"
                );
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }

    // Xóa hội viên
    private void deleteMember() {

        int row = table.getSelectedRow();

        if (row == -1) {
            JOptionPane.showMessageDialog(
                    this,
                    "Vui long chon hoi vien can xoa!"
            );
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Ban co chac chan muon xoa hoi vien nay?",
                "Xac nhan",
                JOptionPane.YES_NO_OPTION
        );

        if (confirm == JOptionPane.YES_OPTION) {

            int id = Integer.parseInt(
                    model.getValueAt(row, 0).toString()
            );

            if (dao.delete(id)) {

                JOptionPane.showMessageDialog(
                        this,
                        "Xoa thanh cong!"
                );

                clearForm();
                loadMembers();

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Xoa that bai!"
                );
            }
        }
    }

    // Tìm kiếm hội viên theo tên
    private void searchMember() {

        String keyword = txtSearch.getText().trim().toLowerCase();

        model.setRowCount(0);

        List<Member> list = dao.getAll();

        for (Member m : list) {

            if (m.getFullName() != null &&
                    m.getFullName().toLowerCase().contains(keyword)) {

                model.addRow(new Object[]{
                        m.getMemberId(),
                        m.getFullName(),
                        m.getPhone(),
                        m.getEmail(),
                        m.getGender(),
                        m.getJoinDate()
                });
            }
        }
    }

    // Hiển thị thông tin khi chọn dòng
    private void showSelectedMember() {

        int row = table.getSelectedRow();

        if (row != -1) {

            txtName.setText(model.getValueAt(row, 1).toString());
            txtPhone.setText(model.getValueAt(row, 2).toString());

            Object email = model.getValueAt(row, 3);
            txtEmail.setText(email == null ? "" : email.toString());

            cboGender.setSelectedItem(
                    model.getValueAt(row, 4).toString()
            );
        }
    }

    // Xóa dữ liệu trên form
    private void clearForm() {

        txtName.setText("");
        txtPhone.setText("");
        txtEmail.setText("");

        cboGender.setSelectedIndex(0);

        table.clearSelection();
    }

}
