package nguyenthanhnhanGiT2;


	import javax.swing.*;
	import java.awt.*;
	import java.awt.event.ActionEvent;
	import java.awt.event.ActionListener;

	public class LearningApp extends JFrame {
	    
	    public LearningApp() {
	        this.setTitle("Ứng Dụng Hỗ Trợ Học Tập");
	        this.setSize(600, 500);
	        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	        this.setLocationRelativeTo(null);

	        // Tạo thanh menu tab điều hướng giữa các chức năng
	        JTabbedPane tabbedPane = new JTabbedPane();
	        tabbedPane.addTab("📖 Ôn Tập Trắc Nghiệm", new QuizPanel());
	        tabbedPane.addTab("📝 Kế Hoạch Học Tập", new TodoPanel());

	        this.add(tabbedPane);
	        this.setVisible(true);
	    }

	    public static void main(String[] args) {
	        // Chạy ứng dụng trên luồng an toàn
	        SwingUtilities.invokeLater(() -> new LearningApp());
	    }
	}

	// ====================================================
	// CHỨC NĂNG 1: ÔN TẬP TRẮC NGHIỆM (QUIZ)
	// ====================================================
	class QuizPanel extends JPanel {
	    private JLabel lblQuestion;
	    private JRadioButton[] rdAnswers;
	    private ButtonGroup btnGroup;
	    private JButton btnSubmit;
	    private int currentQuiz = 0;
	    private int score = 0;

	    // Bộ dữ liệu câu hỏi ôn tập mẫu (Cấu trúc dữ liệu và giải thuật)
	    private String[] questions = {
	        "1. khuyến khích trong tiếng anh là gì",
	        "2. Thuật toán sắp xếp nào có hiệu năng trung bình nhanh nhất trong thực tế?",
	        "3. Để tìm kiếm phần tử trên mảng đã sắp xếp, ta nên dùng thuật toán nào?"
	    };
	    private String[][] options = {
	        {"A. Encorouge", "B. Selection Sort", "C. Quick Sort", "D. Insertion Sort"},
	        {"A. Bubble Sort", "B. Selection Sort", "C. Quick Sort", "D. Insertion Sort"},
	        {"A. Tìm kiếm tuyến tính", "B. Tìm kiếm nhị phân", "C. Tìm kiếm nội suy", "D. Tất cả sai"}
	    };
	    private int[] correctAnswers = {1, 2, 1}; // Vị trí đáp án đúng (0-indexed)

	    public QuizPanel() {
	        this.setLayout(new BorderLayout(10, 10));
	        this.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

	        // Tiêu đề câu hỏi
	        lblQuestion = new JLabel(questions[currentQuiz]);
	        lblQuestion.setFont(new Font("Arial", Font.BOLD, 15));
	        this.add(lblQuestion, BorderLayout.NORTH);

	        // Khung chứa các phương án lựa chọn
	        JPanel pnlOptions = new JPanel(new GridLayout(4, 1, 5, 5));
	        rdAnswers = new JRadioButton[4];
	        btnGroup = new ButtonGroup();
	        for (int i = 0; i < 4; i++) {
	            rdAnswers[i] = new JRadioButton(options[currentQuiz][i]);
	            btnGroup.add(rdAnswers[i]);
	            pnlOptions.add(rdAnswers[i]);
	        }
	        this.add(pnlOptions, BorderLayout.CENTER);

	        // Nút nộp bài / Tiếp theo
	        btnSubmit = new JButton("Nộp Đáp Án");
	        btnSubmit.setFont(new Font("Arial", Font.BOLD, 13));
	        btnSubmit.addActionListener(new ActionListener() {
	            @Override
	            public void actionPerformed(ActionEvent e) {
	                checkAnswer();
	            }
	        });
	        this.add(btnSubmit, BorderLayout.SOUTH);
	    }

	    private void checkAnswer() {
	        int selected = -1;
	        for (int i = 0; i < 4; i++) {
	            if (rdAnswers[i].isSelected()) {
	                selected = i;
	                break;
	            }
	        }

	        if (selected == -1) {
	            JOptionPane.showMessageDialog(this, "Vui lòng chọn một đáp án!");
	            return;
	        }

	        // Kiểm tra đúng sai
	        if (selected == correctAnswers[currentQuiz]) {
	            score++;
	        }

	        currentQuiz++;
	        if (currentQuiz < questions.length) {
	            // Chuyển sang câu hỏi kế tiếp
	            lblQuestion.setText(questions[currentQuiz]);
	            btnGroup.clearSelection();
	            for (int i = 0; i < 4; i++) {
	                rdAnswers[i].setText(options[currentQuiz][i]);
	            }
	        } else {
	            // Đã hết câu hỏi, hiển thị tổng điểm số
	            lblQuestion.setText("Chúc mừng bạn đã hoàn thành bài ôn tập!");
	            for (int i = 0; i < 4; i++) rdAnswers[i].setVisible(false);
	            btnSubmit.setEnabled(false);
	            JOptionPane.showMessageDialog(this, "Kết quả của bạn: " + score + "/" + questions.length + " câu đúng!");
	        }
	    }
	}

	// ====================================================
	// CHỨC NĂNG 2: KẾ HOẠCH HỌC TẬP (TO-DO LIST)
	// ====================================================
	class TodoPanel extends JPanel {
	    private DefaultListModel<String> listModel;
	    private JList<String> todoList;
	    private JTextField txtTask;
	    private JButton btnAdd, btnDelete;

	    public TodoPanel() {
	        this.setLayout(new BorderLayout(10, 10));
	        this.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

	        // Khung nhập nhiệm vụ học tập mới
	        JPanel pnlInput = new JPanel(new BorderLayout(5, 5));
	        txtTask = new JTextField();
	        txtTask.setFont(new Font("Arial", Font.PLAIN, 14));
	        btnAdd = new JButton("Thêm Mục Tiêu");
	        
	        pnlInput.add(new JLabel("Nhiệm vụ học tập: "), BorderLayout.WEST);
	        pnlInput.add(txtTask, BorderLayout.CENTER);
	        pnlInput.add(btnAdd, BorderLayout.EAST);
	        this.add(pnlInput, BorderLayout.NORTH);

	        // Danh sách hiển thị các đầu việc
	        listModel = new DefaultListModel<>();
	        listModel.addElement("Làm bài tập Java OOP tuần 3");
	        listModel.addElement("Đọc chương 2 sách Hệ điều hành");
	        listModel.addElement("Học 20 từ vựng tiếng Anh chuyên ngành");
	        listModel.addElement("Học 200 từ vựng tiếng Anh chuyên b2");
	        
	        todoList = new JList<>(listModel);
	        todoList.setFont(new Font("Arial", Font.PLAIN, 14));
	        JScrollPane scrollPane = new JScrollPane(todoList);
	        this.add(scrollPane, BorderLayout.CENTER);

	        // Nút xóa nhiệm vụ khi hoàn thành
	        btnDelete = new JButton("Đánh dấu hoàn thành (Xóa)");
	        btnDelete.setBackground(new Color(220, 53, 69));
	        btnDelete.setForeground(Color.WHITE);
	        btnDelete.setFont(new Font("Arial", Font.BOLD, 13));
	        this.add(btnDelete, BorderLayout.SOUTH);

	        // Xử lý sự kiện Thêm
	        btnAdd.addActionListener(e -> {
	            String task = txtTask.getText().trim();
	            if (!task.isEmpty()) {
	                listModel.addElement(task);
	                txtTask.setText("");
	            } else {
	                JOptionPane.showMessageDialog(this, "Vui lòng nhập nội dung công việc!");
	            }
	        });

	        // Xử lý sự kiện Xóa
	        btnDelete.addActionListener(e -> {
	            int selectedIndex = todoList.getSelectedIndex();
	            if (selectedIndex != -1) {
	                listModel.remove(selectedIndex);
	            } else {
	                JOptionPane.showMessageDialog(this, "Hãy chọn một nhiệm vụ trong danh sách để xóa!");
	            }
	        });
	    }
	}


