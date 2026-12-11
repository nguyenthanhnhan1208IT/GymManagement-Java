package nguyenthanhnhanGiT2;




import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class FacebookFeedUI extends JFrame {

    private JPanel feedContainer;
    private JTextArea txtStatus;

    // Bảng màu chuẩn của Facebook
    private final Color FB_BLUE = new Color(24, 119, 242);
    private final Color FB_BG = new Color(240, 242, 245);
    private final Color BORDER_COLOR = new Color(218, 224, 233);
    private final Color TEXT_GRAY = new Color(101, 103, 107);

    public FacebookFeedUI() {
        setTitle("Facebook - Bảng tin (Java Swing)");
        setSize(650, 750);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        getContentPane().setBackground(FB_BG);

        // 1. THANH HEADER TRÊN CÙNG
        add(createHeader(), BorderLayout.NORTH);

        // 2. KHU VỰC BẢNG TIN (CÓ THANH CUỘN)
        feedContainer = new JPanel();
        feedContainer.setLayout(new BoxLayout(feedContainer, BoxLayout.Y_AXIS));
        feedContainer.setBackground(FB_BG);
        feedContainer.setBorder(new EmptyBorder(15, 60, 15, 60));

        // Thêm khung đăng bài viết mới
        feedContainer.add(createPostBox());
        feedContainer.add(Box.createRigidArea(new Dimension(0, 15)));

        // Thêm sẵn 2 bài viết mẫu
        addNewPost("Nguyễn Văn A", "Vừa xong · Công khai", 
                   "Chào mọi người! Mình vừa code xong giao diện Facebook bằng Java Swing thuần.");
        addNewPost("Cộng đồng Lập trình Java", "2 giờ trước · Công khai", 
                   "Java Swing tuy cổ điển nhưng rất tuyệt vời để học tư duy hướng đối tượng và bố cục giao diện (Layout Manager).");

        JScrollPane scrollPane = new JScrollPane(feedContainer);
        scrollPane.setBorder(null);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16); // Cuộn mượt hơn
        add(scrollPane, BorderLayout.CENTER);
    }

    // Tạo thanh điều hướng màu xanh phía trên
    private JPanel createHeader() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(FB_BLUE);
        header.setPreferredSize(new Dimension(650, 55));
        header.setBorder(new EmptyBorder(10, 20, 10, 20));

        JLabel lblLogo = new JLabel("facebook");
        lblLogo.setFont(new Font("Segoe UI", Font.BOLD, 26));
        lblLogo.setForeground(Color.WHITE);

        JTextField txtSearch = new JTextField(" Tìm kiếm trên Facebook...");
        txtSearch.setPreferredSize(new Dimension(220, 32));
        txtSearch.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        txtSearch.setForeground(TEXT_GRAY);
        txtSearch.setBorder(new LineBorder(Color.WHITE, 1, true));

        header.add(lblLogo, BorderLayout.WEST);
        header.add(txtSearch, BorderLayout.EAST);
        return header;
    }

    // Tạo khung nhập trạng thái và nút Đăng
    private JPanel createPostBox() {
        JPanel postBox = new JPanel(new BorderLayout(10, 10));
        postBox.setBackground(Color.WHITE);
        postBox.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(BORDER_COLOR, 1),
                new EmptyBorder(12, 15, 12, 15)
        ));
        postBox.setMaximumSize(new Dimension(Integer.MAX_VALUE, 130));

        txtStatus = new JTextArea("Bạn đang nghĩ gì thế?");
        txtStatus.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        txtStatus.setForeground(TEXT_GRAY);
        txtStatus.setLineWrap(true);
        txtStatus.setWrapStyleWord(true);
        txtStatus.setRows(3);

        // Xóa chữ gợi ý khi click vào ô nhập
        txtStatus.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                if (txtStatus.getText().equals("Bạn đang nghĩ gì thế?")) {
                    txtStatus.setText("");
                    txtStatus.setForeground(Color.BLACK);
                }
            }
        });

        JButton btnPost = new JButton("Đăng bài");
        btnPost.setBackground(FB_BLUE);
        btnPost.setForeground(Color.WHITE);
        btnPost.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnPost.setFocusPainted(false);
        btnPost.setCursor(new Cursor(Cursor.HAND_CURSOR));

        // Sự kiện khi bấm nút Đăng bài
        btnPost.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String content = txtStatus.getText().trim();
                if (!content.isEmpty() && !content.equals("Bạn đang nghĩ gì thế?")) {
                    // Chèn bài viết mới ngay dưới khung đăng bài (vị trí index 2)
                    JPanel newPost = createSinglePost("Người dùng Java", "Vừa xong · Công khai", content);
                    feedContainer.add(newPost, 2);
                    feedContainer.add(Box.createRigidArea(new Dimension(0, 15)), 3);
                    
                    // Cập nhật lại giao diện
                    feedContainer.revalidate();
                    feedContainer.repaint();
                    txtStatus.setText("");
                }
            }
        });

        postBox.add(new JScrollPane(txtStatus), BorderLayout.CENTER);
        postBox.add(btnPost, BorderLayout.SOUTH);
        return postBox;
    }

    // Hàm hỗ trợ thêm bài viết vào cuối danh sách
    private void addNewPost(String author, String time, String content) {
        feedContainer.add(createSinglePost(author, time, content));
        feedContainer.add(Box.createRigidArea(new Dimension(0, 15)));
    }

    // Tạo giao diện cho một bài viết hoàn chỉnh
    private JPanel createSinglePost(String author, String time, String content) {
        JPanel post = new JPanel(new BorderLayout(5, 10));
        post.setBackground(Color.WHITE);
        post.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(BORDER_COLOR, 1),
                new EmptyBorder(12, 15, 8, 15)
        ));

        // Phần đầu bài viết: Tên người đăng & Thời gian
        JPanel headerPanel = new JPanel(new GridLayout(2, 1));
        headerPanel.setBackground(Color.WHITE);
        JLabel lblAuthor = new JLabel(author);
        lblAuthor.setFont(new Font("Segoe UI", Font.BOLD, 15));
        JLabel lblTime = new JLabel(time);
        lblTime.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblTime.setForeground(TEXT_GRAY);
        headerPanel.add(lblAuthor);
        headerPanel.add(lblTime);

        // Phần nội dung bài viết
        JTextArea lblContent = new JTextArea(content);
        lblContent.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        lblContent.setEditable(false);
        lblContent.setLineWrap(true);
        lblContent.setWrapStyleWord(true);
        lblContent.setBackground(Color.WHITE);

        // Phần nút tương tác: Thích, Bình luận, Chia sẻ
        JPanel actionPanel = new JPanel(new GridLayout(1, 3, 5, 0));
        actionPanel.setBackground(Color.WHITE);
        actionPanel.setBorder(BorderFactory.createMatteBorder(1, 0, 0, 0, BORDER_COLOR));

        JButton btnLike = createActionButton("Thích");
        JButton btnComment = createActionButton("Bình luận");
        JButton btnShare = createActionButton("Chia sẻ");

        // Đổi màu chữ khi bấm Thích
        btnLike.addActionListener(e -> {
            if (btnLike.getForeground().equals(FB_BLUE)) {
                btnLike.setForeground(TEXT_GRAY);
                btnLike.setText("Thích");
            } else {
                btnLike.setForeground(FB_BLUE);
                btnLike.setText("Đã thích");
            }
        });

        actionPanel.add(btnLike);
        actionPanel.add(btnComment);
        actionPanel.add(btnShare);

        post.add(headerPanel, BorderLayout.NORTH);
        post.add(lblContent, BorderLayout.CENTER);
        post.add(actionPanel, BorderLayout.SOUTH);

        // Tự động điều chỉnh chiều cao theo nội dung
        post.setMaximumSize(new Dimension(Integer.MAX_VALUE, 180));
        return post;
    }

    private JButton createActionButton(String text) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btn.setForeground(TEXT_GRAY);
        btn.setBackground(Color.WHITE);
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return btn;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new FacebookFeedUI().setVisible(true);
        });
    }
}
