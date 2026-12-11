package nguyenthanhnhanGiT2;


import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.net.URL;
import javax.imageio.ImageIO;
import java.util.ArrayList;
import java.util.Random;

public class DragonBallGame extends JFrame {
    public DragonBallGame() {
        setTitle("Dragon Ball Z - Graphical 1v1 Local Showdown");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        
        GamePanel gamePanel = new GamePanel();
        add(gamePanel);
        pack();
        
        setLocationRelativeTo(null);
        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new DragonBallGame());
    }
}

class GamePanel extends JPanel implements ActionListener, KeyListener {
    private static final int WIDTH = 1000;
    private static final int HEIGHT = 600;
    private Timer timer;
    private Random random = new Random();
    
    private boolean isGameOver = false;
    private String winner = "";

    // HÌNH ẢNH NHÂN VẬT & CHIÊU THỨC
    private Image gokuImg;
    private Image friezaImg;
    private Image kameImg;
    private Image deathBallImg;
    private Image backgroundReady;

    // NGƯỜI CHƠI 1: GOKU
    private int gokuX = 100, gokuY = 250;
    private int gokuSpeed = 8;
    private int gokuHP = 150, gokuMaxHP = 150;
    private int gokuKi = 0, gokuMaxKi = 100;
    private ArrayList<Rectangle> gokuBlasts = new ArrayList<>();
    private ArrayList<Rectangle> gokuUltimates = new ArrayList<>();
    private boolean gokuUp = false, gokuDown = false, gokuLeft = false, gokuRight = false;

    // NGƯỜI CHƠI 2: FRIEZA
    private int friezaX = 850, friezaY = 250;
    private int friezaSpeed = 8;
    private int friezaHP = 150, friezaMaxHP = 150;
    private int friezaKi = 0, friezaMaxKi = 100;
    private ArrayList<Rectangle> friezaBlasts = new ArrayList<>();
    private ArrayList<Rectangle> friezaUltimates = new ArrayList<>();
    private boolean friezaUp = false, friezaDown = false, friezaLeft = false, friezaRight = false;

    public GamePanel() {
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.BLACK);
        setFocusable(true);
        addKeyListener(this);
        
        // Tải tài nguyên hình ảnh từ Internet
        loadGameImages();
        
        timer = new Timer(16, this);
        timer.start();
    }

    private void loadGameImages() {
        try {
            // Goku Đứng (Super Saiyan)
            gokuImg = ImageIO.read(new URL("https://imgur.com"));
            // Frieza Đứng
            friezaImg = ImageIO.read(new URL("https://imgur.com"));
            // Tia đạn Kamehameha
            kameImg = ImageIO.read(new URL("https://imgur.com"));
            // Quả cầu Death Ball
            deathBallImg = ImageIO.read(new URL("https://imgur.com"));
        } catch (IOException e) {
            System.out.println("Không thể tải ảnh từ Internet. Game sẽ dùng khối màu thay thế.");
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        
        // Vẽ nền hành tinh Namek hoang tàn
        g.setColor(new Color(25, 45, 35)); 
        g.fillRect(0, 0, WIDTH, HEIGHT);
        g.setColor(new Color(140, 70, 10)); 
        g.fillRect(0, HEIGHT - 50, WIDTH, 50);

        if (isGameOver) {
            g.setFont(new Font("Arial", Font.BOLD, 50));
            g.setColor(winner.equals("GOKU") ? Color.ORANGE : Color.MAGENTA);
            g.drawString(winner + " CHIẾN THẮNG!", WIDTH / 2 - 250, HEIGHT / 2);
            g.setFont(new Font("Arial", Font.PLAIN, 20));
            g.setColor(Color.WHITE);
            g.drawString("Nhấn R để tái đấu", WIDTH / 2 - 80, HEIGHT / 2 + 60);
            return;
        }

        // Vẽ Nhân vật Goku (Nếu tải ảnh lỗi sẽ tự động vẽ hình thay thế)
        if (gokuImg != null) {
            g.drawImage(gokuImg, gokuX, gokuY, 65, 85, null);
        } else {
            g.setColor(Color.ORANGE);
            g.fillRect(gokuX, gokuY, 45, 65);
        }

        // Vẽ Nhân vật Frieza
        if (friezaImg != null) {
            g.drawImage(friezaImg, friezaX, friezaY, 65, 85, null);
        } else {
            g.setColor(Color.WHITE);
            g.fillRect(friezaX, friezaY, 45, 65);
        }

        // Vẽ đạn thường và Chiêu Cuối Goku
        for (Rectangle blast : gokuBlasts) {
            if (kameImg != null) g.drawImage(kameImg, blast.x, blast.y, blast.width, blast.height, null);
            else { g.setColor(Color.CYAN); g.fillOval(blast.x, blast.y, blast.width, blast.height); }
        }
        for (Rectangle bomb : gokuUltimates) {
            g.setColor(new Color(173, 216, 230));
            g.fillOval(bomb.x, bomb.y, bomb.width, bomb.height); // Spirit Bomb giữ hiệu ứng phát sáng hình học khổng lồ
        }

        // Vẽ đạn thường và Chiêu Cuối Frieza
        for (Rectangle blast : friezaBlasts) {
            if (deathBallImg != null) g.drawImage(deathBallImg, blast.x, blast.y, blast.width, blast.height, null);
            else { g.setColor(Color.MAGENTA); g.fillOval(blast.x, blast.y, blast.width, blast.height); }
        }
        for (Rectangle bomb : friezaUltimates) {
            g.setColor(new Color(139, 0, 139));
            g.fillOval(bomb.x, bomb.y, bomb.width, bomb.height);
        }

        // --- HỆ THỐNG GIAO DIỆN HẰNG SỐ (UI MÁU & KI) ---
        // UI GOKU (Bên trái)
        g.setColor(Color.GRAY); g.fillRect(40, 30, 300, 20);
        g.setColor(Color.GREEN); g.fillRect(40, 30, (int)(300 * ((double)gokuHP / gokuMaxHP)), 20);
        g.setColor(Color.GRAY); g.fillRect(40, 55, 200, 10);
        g.setColor(Color.YELLOW); g.fillRect(40, 55, (int)(200 * ((double)gokuKi / gokuMaxKi)), 10);
        g.setColor(Color.WHITE); g.setFont(new Font("Arial", Font.BOLD, 14));
        g.drawString("GOKU (P1) - W,A,S,D | F: Ki Blast | G: Spirit Bomb (Ulti)", 40, 22);

        // UI FRIEZA (Bên phải)
        g.setColor(Color.GRAY); g.fillRect(WIDTH - 340, 30, 300, 20);
        g.setColor(Color.GREEN); g.fillRect(WIDTH - 340, 30, (int)(300 * ((double)friezaHP / friezaMaxHP)), 20);
        g.setColor(Color.GRAY); g.fillRect(WIDTH - 240, 55, 200, 10);
        g.setColor(Color.MAGENTA); g.fillRect(WIDTH - 240, 55, (int)(200 * ((double)friezaKi / friezaMaxKi)), 10);
        g.setColor(Color.WHITE);
        g.drawString("FRIEZA (P2) - Mũi tên | 1: Death Ball | 2: Super Ulti", WIDTH - 340, 22);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (isGameOver) return;

        // Tích tụ năng lượng
        if (gokuKi < gokuMaxKi && random.nextInt(12) < 2) gokuKi++;
        if (friezaKi < friezaMaxKi && random.nextInt(12) < 2) friezaKi++;

        // Di chuyển P1
        if (gokuUp && gokuY > 40) gokuY -= gokuSpeed;
        if (gokuDown && gokuY < HEIGHT - 140) gokuY += gokuSpeed;
        if (gokuLeft && gokuX > 20) gokuX -= gokuSpeed;
        if (gokuRight && gokuX < WIDTH / 2 - 60) gokuX += gokuSpeed;

        // Di chuyển P2
        if (friezaUp && friezaY > 40) friezaY -= friezaSpeed;
        if (friezaDown && friezaY < HEIGHT - 140) friezaY += friezaSpeed;
        if (friezaLeft && friezaX > WIDTH / 2 + 20) friezaX -= friezaSpeed;
        if (friezaRight && friezaX < WIDTH - 80) friezaX += friezaSpeed;

        Rectangle gokuRect = new Rectangle(gokuX, gokuY, 65, 85);
        Rectangle friezaRect = new Rectangle(friezaX, friezaY, 65, 85);

        // Goku tấn công
        for (int i = 0; i < gokuBlasts.size(); i++) {
            Rectangle blast = gokuBlasts.get(i);
            blast.x += 15;
            if (blast.intersects(friezaRect)) {
                friezaHP -= 10; gokuBlasts.remove(i); i--;
                if (friezaHP <= 0) { isGameOver = true; winner = "GOKU"; }
                continue;
            }
            if (blast.x > WIDTH) { gokuBlasts.remove(i); i--; }
        }
        for (int i = 0; i < gokuUltimates.size(); i++) {
            Rectangle bomb = gokuUltimates.get(i);
            bomb.x += 6;
            if (bomb.intersects(friezaRect)) {
                friezaHP -= 60; gokuUltimates.remove(i); i--;
                if (friezaHP <= 0) { isGameOver = true; winner = "GOKU"; }
                continue;
            }
            if (bomb.x > WIDTH) { gokuUltimates.remove(i); i--; }
        }

        // Frieza tấn công
        for (int i = 0; i < friezaBlasts.size(); i++) {
            Rectangle ball = friezaBlasts.get(i);
            ball.x -= 15;
            if (ball.intersects(gokuRect)) {
                gokuHP -= 10; friezaBlasts.remove(i); i--;
                if (gokuHP <= 0) { isGameOver = true; winner = "FRIEZA"; }
                continue;
            }
            if (ball.x < 0) { friezaBlasts.remove(i); i--; }
        }
        for (int i = 0; i < friezaUltimates.size(); i++) {
            Rectangle bomb = friezaUltimates.get(i);
            bomb.x -= 6;
            if (bomb.intersects(gokuRect)) {
                gokuHP -= 60; friezaUltimates.remove(i); i--;
                if (gokuHP <= 0) { isGameOver = true; winner = "FRIEZA"; }
                continue;
            }
            if (bomb.x < 0) { friezaUltimates.remove(i); i--; }
        }

        repaint();
    }

    @Override
    public void keyPressed(KeyEvent e) {
        int key = e.getKeyCode();

        if (isGameOver) {
            if (key == KeyEvent.VK_R) {
                gokuHP = 150; friezaHP = 150; gokuKi = 0; friezaKi = 0;
                gokuX = 100; gokuY = 250; friezaX = 850; friezaY = 250;
                gokuBlasts.clear(); friezaBlasts.clear();
                gokuUltimates.clear(); friezaUltimates.clear();
                isGameOver = false; winner = "";
            }
            return;
        }

        // XỬ LÝ P1 (GOKU)
        if (key == KeyEvent.VK_W) gokuUp = true;
        if (key == KeyEvent.VK_S) gokuDown = true;
        if (key == KeyEvent.VK_A) gokuLeft = true;
        if (key == KeyEvent.VK_D) gokuRight = true;
        if (key == KeyEvent.VK_F && gokuKi >= 10) {
        gokuBlasts.add(new Rectangle(gokuX + 65, gokuY + 30, 35, 20));
        gokuKi -= 10;
        }
        if (key == KeyEvent.VK_G && gokuKi >= 100) {
        gokuUltimates.add(new Rectangle(gokuX + 65, gokuY - 20, 130, 130));
        gokuKi = 0;
        }
        // XỬ LÝ P2 (FRIEZA)
        if (key == KeyEvent.VK_UP) friezaUp = true;
        if (key == KeyEvent.VK_DOWN) friezaDown = true;
        if (key == KeyEvent.VK_LEFT) friezaLeft = true;
        if (key == KeyEvent.VK_RIGHT) friezaRight = true;
        if ((key == KeyEvent.VK_NUMPAD1 || key == KeyEvent.VK_1) && friezaKi >= 10) {
        friezaBlasts.add(new Rectangle(friezaX - 35, friezaY + 30, 30, 30));
        friezaKi -= 10;
        }
        if ((key == KeyEvent.VK_NUMPAD2 || key == KeyEvent.VK_2) && friezaKi >= 100) {
        friezaUltimates.add(new Rectangle(friezaX - 130, friezaY - 20, 130, 130));
        friezaKi = 0;
        }
        }
        @Override
        public void keyReleased(KeyEvent e) {
        int key = e.getKeyCode();
        if (key == KeyEvent.VK_W) gokuUp = false;
        if (key == KeyEvent.VK_S) gokuDown = false;
        if (key == KeyEvent.VK_A) gokuLeft = false;
        if (key == KeyEvent.VK_D) gokuRight = false;
        if (key == KeyEvent.VK_UP) friezaUp = false;
        if (key == KeyEvent.VK_DOWN) friezaDown = false;
        if (key == KeyEvent.VK_LEFT) friezaLeft = false;
        if (key == KeyEvent.VK_RIGHT) friezaRight = false;
        }
        @Override
        public void keyTyped(KeyEvent e) {}
        }