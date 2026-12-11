package nguyenthanhnhanGiT2;
	
		// TODO Auto-generated method stub
	import javax.swing.*;
	import java.awt.*;
	import java.awt.event.ActionEvent;
	import java.awt.event.ActionListener;

	public class AuthFormApp extends JFrame {
	
	    public AuthFormApp() {
	        // Cài đặt cho JFrame
	        setTitle("Form NTN");
	        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	        setSize(400, 250);
	        setLocationRelativeTo(null); // Hiện giữa màn hình

	        // Tạo font chữ
	        Font font = new Font("Arial", Font.PLAIN, 14);

	        // Tạo JPanel với GridLayout(4 hàng, 2 cột, khoảng cách ngang 10, khoảng cách dọc 10)
	        JPanel panel = new JPanel(new GridLayout(4, 2, 10, 10));
	        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

	        // Tạo các thành phần
	        JLabel lblUser = new JLabel("Tên đăng nhập:");
	        JTextField txtUser = new JTextField();

	        JLabel lblPass = new JLabel("Mật khẩu:");
	        JPasswordField txtPass = new JPasswordField();

	        JLabel lblConfirm = new JLabel("Xác nhận MK:");
	        JPasswordField txtConfirm = new JPasswordField();

	        JButton btnRegister = new JButton("OK");

	        // Set font cho các thành phần
	        lblUser.setFont(font);
	        lblPass.setFont(font);
	        lblConfirm.setFont(font);
	        btnRegister.setFont(font);
	        txtUser.setFont(font);
	        txtPass.setFont(font);
	        txtConfirm.setFont(font);

	        // Thêm vào panel theo thứ tự (Hàng 1, Hàng 2, Hàng 3, Hàng 4)
	        panel.add(lblUser);
	        panel.add(txtUser);

	        panel.add(lblPass);
	        panel.add(txtPass);

	        panel.add(lblConfirm);
	        panel.add(txtConfirm);

	        panel.add(new JLabel()); // Ô trống giữ chỗ
	        panel.add(btnRegister);

	        // Xử lý sự kiện khi nhấn nút Đăng Ký
	        btnRegister.addActionListener(new ActionListener() {
	            @Override
	            public void actionPerformed(ActionEvent e) {
	                String password = new String(txtPass.getPassword());
	                String confirm = new String(txtConfirm.getPassword());
	                try {
                		Class.forName("com.mysql.jdbc.Driver");
                		System.out.println("Khong loi");
                	}
                	catch(Exception ex) {
                		ex.printStackTrace();
                	}
	                if (!password.equals(confirm)) {
	                	
	                	
	                	
	                	
	                    JOptionPane.showMessageDialog(panel, "Mật khẩu xác nhận không khớp!", "Lỗi", JOptionPane.ERROR_MESSAGE);
	                } else {
	                    JOptionPane.showMessageDialog(panel, "Đăng ký thành công!", "Thông báo", JOptionPane.INFORMATION_MESSAGE);
	                }
	            }
	        });

	        // Add panel vào JFrame
	        this.add(panel);
	    }

	    // Hàm main để chạy chương trình
	    public static void main(String[] args) {
	        SwingUtilities.invokeLater(new Runnable() {
	            @Override
	            public void run() {
	                new AuthFormApp().setVisible(true); // Hiển thị cửa sổ
	            }
	        });
	    }
	}
