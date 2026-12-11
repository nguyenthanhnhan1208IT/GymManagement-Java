package nguyenthanhnhanGiT2;
import java.awt.Font;
import java.awt.event.*;
import java.util.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class AccountManagementForm extends JFrame {
    private static final long serialVersionUID = 1L;
    private JTable tbl;
    private DefaultTableModel model;
    private JTextField txtId, txtUser, txtFirst, txtLast;
    private JPasswordField txtPass;
    private static final List<Object[]> db = new ArrayList<>(Arrays.asList(
        new Object[]{1, "admin", "123", "Nguyễn", "Tú"},
        new Object[]{2, "user", "123", "Nguyễn Anh", "Long"},
        new Object[]{7, "user346", "123", "Nguyen", "Van A"},
        new Object[]{8, "atus", "123", "Nguyen Anh", "Tu"}
    ));
    private static int autoId = 9;

    public AccountManagementForm() {
        setTitle("Account Management");
        setSize(780, 520);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);

        JLabel lbl1 = new JLabel("ACCOUNT MANAGEMENT", SwingConstants.CENTER);
        lbl1.setFont(new Font("Arial", Font.BOLD, 16));
        lbl1.setBounds(20, 20, 410, 30);
        add(lbl1);

        model = new DefaultTableModel(new String[]{"ID", "Username", "First Name", "Last Name"}, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
        };
        tbl = new JTable(model);
        tbl.setRowHeight(24);
        JScrollPane sp = new JScrollPane(tbl);
        sp.setBounds(20, 65, 410, 320);
        add(sp);

        JLabel lbl2 = new JLabel("ACCOUNT DETAIL", SwingConstants.CENTER);
        lbl2.setFont(new Font("Arial", Font.BOLD, 14));
        lbl2.setBounds(460, 40, 280, 30);
        add(lbl2);

        String[] labels = {"ID:", "Username:", "Password:", "First Name:", "Last Name:"};
        for (int i = 0; i < labels.length; i++) {
            JLabel l = new JLabel(labels[i]);
            l.setBounds(460, 90 + i * 58, 90, 30);
            add(l);
        }

        txtId = new JTextField(); txtId.setEditable(false); txtId.setBorder(null);
        txtId.setHorizontalAlignment(JTextField.CENTER); txtId.setBackground(getBackground());
        txtId.setBounds(550, 90, 180, 25); add(txtId);

        txtUser = new JTextField(); txtUser.setBounds(550, 148, 180, 32); add(txtUser);
        txtPass = new JPasswordField(); txtPass.setBounds(550, 206, 180, 32); add(txtPass);
        txtFirst = new JTextField(); txtFirst.setBounds(550, 264, 180, 32); add(txtFirst);
        txtLast = new JTextField(); txtLast.setBounds(550, 322, 180, 32); add(txtLast);

        JButton btnAdd = new JButton("Add"); btnAdd.setBounds(80, 420, 80, 28); add(btnAdd);
        JButton btnEdit = new JButton("Edit"); btnEdit.setBounds(175, 420, 80, 28); add(btnEdit);
        JButton btnDel = new JButton("Delete"); btnDel.setBounds(270, 420, 80, 28); add(btnDel);
        JButton btnRef = new JButton("Refresh"); btnRef.setBounds(365, 420, 85, 28); add(btnRef);
        JButton btnClr = new JButton("Clear"); btnClr.setBounds(465, 420, 80, 28); add(btnClr);
        JButton btnOut = new JButton("Logout"); btnOut.setBounds(560, 420, 85, 28); add(btnOut);

        load();

        tbl.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                int r = tbl.getSelectedRow();
                if (r >= 0) {
                    txtId.setText(model.getValueAt(r, 0).toString());
                    txtUser.setText(model.getValueAt(r, 1).toString());
                    txtFirst.setText(model.getValueAt(r, 2).toString());
                    txtLast.setText(model.getValueAt(r, 3).toString());
                    txtPass.setText("");
                }
            }
        });

        btnAdd.addActionListener(e -> {
            if (txtUser.getText().isEmpty() || txtPass.getPassword().length == 0) {
                JOptionPane.showMessageDialog(this, "Nhập Username & Password!"); return;
            }
            db.add(new Object[]{autoId++, txtUser.getText(), new String(txtPass.getPassword()), txtFirst.getText(), txtLast.getText()});
            load(); clear();
        });

        btnEdit.addActionListener(e -> {
            if (txtId.getText().isEmpty()) return;
            int id = Integer.parseInt(txtId.getText());
            for (Object[] row : db) {
                if ((int) row[0] == id) {
                    row[1] = txtUser.getText();
                    if (txtPass.getPassword().length > 0) row[2] = new String(txtPass.getPassword());
                    row[3] = txtFirst.getText(); row[4] = txtLast.getText();
                }
            }
            load();
        });

        btnDel.addActionListener(e -> {
            if (txtId.getText().isEmpty()) return;
            int id = Integer.parseInt(txtId.getText());
            if (JOptionPane.showConfirmDialog(this, "Xóa ID = " + id + "?") == 0) {
                db.removeIf(r -> (int) r[0] == id);
                load(); clear();
            }
        });

        btnRef.addActionListener(e -> load());
        btnClr.addActionListener(e -> clear());
        btnOut.addActionListener(e -> System.exit(0));
    }

    private void load() {
        model.setRowCount(0);
        for (Object[] r : db) model.addRow(new Object[]{r[0], r[1], r[3], r[4]});
    }

    private void clear() {
        txtId.setText(""); txtUser.setText(""); txtPass.setText(""); txtFirst.setText(""); txtLast.setText("");
        tbl.clearSelection();
    }

    public static void main(String[] args) {
        try { UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName()); } catch (Exception ignored) {}
        SwingUtilities.invokeLater(() -> new AccountManagementForm().setVisible(true));
    }
}
