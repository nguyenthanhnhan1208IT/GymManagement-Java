package nguyenthanhnhanGiT2;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

// LỚP CHÍNH KHỞI TẠO CỬA SỔ (Đã sửa đúng vị trí và bỏ class bọc ngoài dư thừa)
public class HeartApp extends JFrame {

    public HeartApp() {
        this.add(new HeartPanel());
        this.setTitle("Hiệu Ứng Trái Tim Đập");
        this.setSize(600, 600);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setResizable(false);
        this.setLocationRelativeTo(null);
        this.setVisible(true);
    }

    public static void main(String[] args) {
        // Khởi chạy ứng dụng trên luồng giao diện an toàn
        SwingUtilities.invokeLater(() -> new HeartApp());
    }
}

// LỚP VẼ ĐỒ HỌA TRÁI TIM VÀ XỬ LÝ HOẠT ẢNH
class HeartPanel extends JPanel implements ActionListener {
    private double scale = 1.0;          // Tỷ lệ co giãn của trái tim
    private boolean growing = true;       // Trạng thái đang phình ra hay thu nhỏ
    private final Timer timer;

    public HeartPanel() {
        this.setBackground(Color.BLACK); // Nền đen để màu đỏ của trái tim nổi bật nhất
        
        // Cứ mỗi 15 mili-giây sẽ cập nhật lại khung hình một lần để tạo chuyển động mượt mà
        timer = new Timer(15, this);
        timer.start();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;

        // Bật tính năng chống răng cưa giúp nét vẽ trái tim mịn màng
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        int width = getWidth();
        int height = getHeight();

        // Di chuyển hệ tọa độ về chính giữa màn hình
        g2d.translate(width / 2, height / 2);

        // Đổ màu đỏ rực cho trái tim
        g2d.setColor(new Color(230, 10, 40));

        // Khởi tạo một hình vẽ đa giác cong để định hình trái tim
        Polygon p = new Polygon();

        // Sử dụng phương trình toán học định hình trái tim
        for (double angle = 0; angle < 2 * Math.PI; angle += 0.01) {
            double x = 16 * Math.pow(Math.sin(angle), 3);
            double y = 13 * Math.cos(angle) - 5 * Math.cos(2 * angle) - 2 * Math.cos(3 * angle) - Math.cos(4 * angle);

            int targetX = (int) (x * 10 * scale);
            int targetY = (int) (-y * 10 * scale); 

            p.addPoint(targetX, targetY);
        }

        // Vẽ và lấp đầy màu vào đa giác hình trái tim
        g2d.fillPolygon(p);
        
        // Vẽ thêm dòng chữ lãng mạn phía dưới trái tim
        g2d.setColor(Color.WHITE);
        g2d.setFont(new Font("Arial", Font.ITALIC, 16));
        String text = "Made with Java Swing";
        FontMetrics fm = g2d.getFontMetrics();
        g2d.drawString(text, -fm.stringWidth(text) / 2, 200);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        // Logic thuật toán tạo nhịp đập co giãn liên tục
        if (growing) {
            scale += 0.006; 
            if (scale >= 1.15) { 
                growing = false;
            }
        } else {
            scale -= 0.006; 
            if (scale <= 0.95) { 
                growing = true;
            }
        }
        repaint(); 
    }
}
