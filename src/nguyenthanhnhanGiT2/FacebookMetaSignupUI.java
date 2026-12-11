package nguyenthanhnhanGiT2;




import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;

public class FacebookMetaSignupUI extends JFrame {

    private final Color FB_BLUE = new Color(24, 119, 242);
    private final Color BG_WHITE = Color.WHITE;
    private final Color BORDER_GRAY = new Color(204, 208, 213);
    private final Color TEXT_DARK = new Color(28, 30, 33);
    private final Color TEXT_MUTED = new Color(101, 103, 107);

    public FacebookMetaSignupUI() {
        setTitle("Facebook - Get started with a Meta account");
        setSize(580, 820);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(BG_WHITE);
        setLayout(new BorderLayout());

        // Panel chính chứa toàn bộ form
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBackground(BG_WHITE);
        mainPanel.setBorder(new EmptyBorder(25, 45, 30, 45));

        // 1. Tiêu đề chính & Mô tả
        JLabel lblTitle = new JLabel("Get started on Facebook with a Meta account");
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 22));
        lblTitle.setForeground(TEXT_DARK);
        lblTitle.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel lblSubtitle = new JLabel("<html>A Meta Account lets you access multiple Meta technologies, such as Facebook, easily and securely.</html>");
        lblSubtitle.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        lblSubtitle.setForeground(TEXT_MUTED);
        lblSubtitle.setAlignmentX(Component.LEFT_ALIGNMENT);

        mainPanel.add(lblTitle);
        mainPanel.add(Box.createRigidArea(new Dimension(0, 6)));
        mainPanel.add(lblSubtitle);
        mainPanel.add(Box.createRigidArea(new Dimension(0, 20)));

        // 2. Mục Name (First name & Surname)
        mainPanel.add(createSectionLabel("Name"));
        mainPanel.add(Box.createRigidArea(new Dimension(0, 6)));

        JPanel namePanel = new JPanel(new GridLayout(1, 2, 12, 0));
        namePanel.setBackground(BG_WHITE);
        namePanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 44));
        namePanel.setAlignmentX(Component.LEFT_ALIGNMENT);

        JTextField txtFirstName = createStyledTextField("First name");
        JTextField txtSurname = createStyledTextField("Surname");
        namePanel.add(txtFirstName);
        namePanel.add(txtSurname);

        mainPanel.add(namePanel);
        mainPanel.add(Box.createRigidArea(new Dimension(0, 18)));

        // 3. Mục Date of birth (Day, Month, Year)
        mainPanel.add(createSectionLabel("Date of birth (?)"));
        mainPanel.add(Box.createRigidArea(new Dimension(0, 6)));

        JPanel dobPanel = new JPanel(new GridLayout(1, 3, 12, 0));
        dobPanel.setBackground(BG_WHITE);
        dobPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 44));
        dobPanel.setAlignmentX(Component.LEFT_ALIGNMENT);

        String[] days = new String[31];
        for (int i = 0; i < 31; i++) days[i] = String.valueOf(i + 1);
        JComboBox<String> cbDay = createStyledComboBox(days);

        String[] months = {"January", "February", "March", "April", "May", "June",
                "July", "August", "September", "October", "November", "December"};
        JComboBox<String> cbMonth = createStyledComboBox(months);

        String[] years = new String[100];
        for (int i = 0; i < 100; i++) years[i] = String.valueOf(2025 - i);
        JComboBox<String> cbYear = createStyledComboBox(years);

        dobPanel.add(cbDay);
        dobPanel.add(cbMonth);
        dobPanel.add(cbYear);

        mainPanel.add(dobPanel);
        mainPanel.add(Box.createRigidArea(new Dimension(0, 18)));

        // 4. Mục Gender
        mainPanel.add(createSectionLabel("Gender (?)"));
        mainPanel.add(Box.createRigidArea(new Dimension(0, 6)));

        String[] genders = {"Select your gender", "Female", "Male", "Custom"};
        JComboBox<String> cbGender = createStyledComboBox(genders);
        cbGender.setMaximumSize(new Dimension(Integer.MAX_VALUE, 44));
        cbGender.setAlignmentX(Component.LEFT_ALIGNMENT);

        mainPanel.add(cbGender);
        mainPanel.add(Box.createRigidArea(new Dimension(0, 18)));

        // 5. Mục Mobile number or email address
        mainPanel.add(createSectionLabel("Mobile number or email address"));
        mainPanel.add(Box.createRigidArea(new Dimension(0, 6)));

        JTextField txtContact = createStyledTextField("Mobile number or email address");
        txtContact.setMaximumSize(new Dimension(Integer.MAX_VALUE, 44));
        txtContact.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel lblContactNote = new JLabel("<html>You may receive notifications from us. <font color='#1877F2'>Learn why we ask for your contact information</font></html>");
        lblContactNote.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        lblContactNote.setForeground(TEXT_MUTED);
        lblContactNote.setAlignmentX(Component.LEFT_ALIGNMENT);

        mainPanel.add(txtContact);
        mainPanel.add(Box.createRigidArea(new Dimension(0, 6)));
        mainPanel.add(lblContactNote);
        mainPanel.add(Box.createRigidArea(new Dimension(0, 18)));

        // 6. Mục Password (có nút ẩn/hiện mật khẩu)
        mainPanel.add(createSectionLabel("Password"));
        mainPanel.add(Box.createRigidArea(new Dimension(0, 6)));

        JPanel passPanel = new JPanel(new BorderLayout());
        passPanel.setBackground(BG_WHITE);
        passPanel.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(BORDER_GRAY, 1, true),
                new EmptyBorder(0, 12, 0, 8)
        ));
        passPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 44));
        passPanel.setAlignmentX(Component.LEFT_ALIGNMENT);

        JPasswordField txtPassword = new JPasswordField();
        txtPassword.setBorder(null);
        txtPassword.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        txtPassword.setEchoChar('•');

        JButton btnTogglePass = new JButton("👁");
        btnTogglePass.setBackground(BG_WHITE);
        btnTogglePass.setBorder(null);
        btnTogglePass.setFocusPainted(false);
        btnTogglePass.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnTogglePass.addActionListener(e -> {
            if (txtPassword.getEchoChar() == (char) 0) {
                txtPassword.setEchoChar('•');
            } else {
                txtPassword.setEchoChar((char) 0);
            }
        });

        passPanel.add(txtPassword, BorderLayout.CENTER);
        passPanel.add(btnTogglePass, BorderLayout.EAST);

        mainPanel.add(passPanel);
        mainPanel.add(Box.createRigidArea(new Dimension(0, 20)));

        // 7. Các đoạn văn bản điều khoản phía dưới
        String policyText = "<html>" +
                "<p style='margin-bottom:8px;'>People who use our service may have uploaded your contact information to Facebook. <font color='#1877F2'>Learn more</font>.</p>" +
                "<p style='margin-bottom:8px;'>By tapping Submit, you agree to create an account and to Facebook's <font color='#1877F2'>Terms, Privacy Policy</font> and <font color='#1877F2'>Cookies Policy</font>.</p>" +
                "<p>The <font color='#1877F2'>Privacy Policy</font> describes the ways we can use the information we collect when you create an account. For example, we use this information to provide, personalise and improve our products, including ads.</p>" +
                "</html>";
        JLabel lblPolicy = new JLabel(policyText);
        lblPolicy.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        lblPolicy.setForeground(TEXT_MUTED);
        lblPolicy.setAlignmentX(Component.LEFT_ALIGNMENT);

        mainPanel.add(lblPolicy);
        mainPanel.add(Box.createRigidArea(new Dimension(0, 22)));

        // 8. Nút Submit
        JButton btnSubmit = new JButton("Submit");
        btnSubmit.setBackground(FB_BLUE);
        btnSubmit.setForeground(Color.WHITE);
        btnSubmit.setFont(new Font("Segoe UI", Font.BOLD, 15));
        btnSubmit.setFocusPainted(false);
        btnSubmit.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnSubmit.setMaximumSize(new Dimension(Integer.MAX_VALUE, 42));
        btnSubmit.setAlignmentX(Component.LEFT_ALIGNMENT);

        btnSubmit.addActionListener(e -> {
            String name = txtFirstName.getText().trim();
            if (name.isEmpty() || name.equals("First name")) {
                JOptionPane.showMessageDialog(this, "Vui lòng nhập đầy đủ thông tin đăng ký!", "Thông báo", JOptionPane.WARNING_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(this, "Đăng ký thành công cho tài khoản: " + name + "!", "Thành công", JOptionPane.INFORMATION_MESSAGE);
            }
        });

        mainPanel.add(btnSubmit);

        // Bọc trong JScrollPane để tránh bị cắt chữ trên màn hình nhỏ
        JScrollPane scrollPane = new JScrollPane(mainPanel);
        scrollPane.setBorder(null);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        add(scrollPane, BorderLayout.CENTER);
    }

    // Tạo nhãn tiêu đề cho từng mục (Name, Date of birth, Gender...)
    private JLabel createSectionLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("Segoe UI", Font.BOLD, 13));
        label.setForeground(TEXT_DARK);
        label.setAlignmentX(Component.LEFT_ALIGNMENT);
        return label;
    }

    // Tạo ô nhập liệu có placeholder giống giao diện web
    private JTextField createStyledTextField(String placeholder) {
        JTextField textField = new JTextField(placeholder);
        textField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        textField.setForeground(TEXT_MUTED);
        textField.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(BORDER_GRAY, 1, true),
                new EmptyBorder(8, 12, 8, 12)
        		));
        		textField.addFocusListener(new FocusAdapter() {
        		@Override
        		public void focusGained(FocusEvent e) {
        		if (textField.getText().equals(placeholder)) {
        		textField.setText("");
        		textField.setForeground(TEXT_DARK);
        		}
        		}
        		@Override
        		public void focusLost(FocusEvent e) {
        		if (textField.getText().isEmpty()) {
        		textField.setText(placeholder);
        		textField.setForeground(TEXT_MUTED);
        		}
        		}
        		});
        		return textField;
        		}
        		// Tạo hộp chọn thả xuống (Dropdown)
        		private JComboBox createStyledComboBox(String[] items) {
        		JComboBox comboBox = new JComboBox<>(items);
        		comboBox.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        		comboBox.setBackground(BG_WHITE);
        		comboBox.setForeground(TEXT_DARK);
        		comboBox.setBorder(new LineBorder(BORDER_GRAY, 1, true));
        		return comboBox;
        		}
        		public static void main(String[] args) {
        		SwingUtilities.invokeLater(() -> {
        		new FacebookMetaSignupUI().setVisible(true);
        		});
        		}
        		}