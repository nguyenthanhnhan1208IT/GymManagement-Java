package nguyenthanhnhanGiT2;



	
		
		import javax.swing.*;
		import java.awt.*;
		import java.awt.event.ActionEvent;
		import java.awt.event.ActionListener;
		import java.awt.event.KeyAdapter;
		import java.awt.event.KeyEvent;
		import java.util.Random;

		public class SnakeGame extends JFrame {

		    public SnakeGame() {
		        this.add(new GamePanel());
		        this.setTitle("Trò chơi Rắn Săn Mồi");
		        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		        this.setResizable(false);
		        this.pack();
		        this.setVisible(true);
		        this.setLocationRelativeTo(null);
		    }

		    public static void main(String[] args) {
		        new SnakeGame();
		    }
		}

		class GamePanel extends JPanel implements ActionListener {
		    // Cấu hình kích thước màn hình
		    static final int SCREEN_WIDTH = 600;
		    static final int SCREEN_HEIGHT = 600;
		    static final int UNIT_SIZE = 25; // Kích thước một ô vuông
		    static final int GAME_UNITS = (SCREEN_WIDTH * SCREEN_HEIGHT) / UNIT_SIZE;
		    static final int DELAY = 150; // Tốc độ game (mili giây), càng nhỏ càng nhanh

		    // Tọa độ các đốt của rắn
		    final int[] x = new int[GAME_UNITS];
		    final int[] y = new int[GAME_UNITS];
		    int bodyParts = 4; // Chiều dài ban đầu của rắn

		    // Tọa độ của thức ăn
		    int appleX;
		    int appleY;
		    int applesEaten = 0; // Điểm số

		    // Hướng di chuyển: R = Phải, L = Trái, U = Lên, D = Xuống
		    char direction = 'R'; 
		    boolean running = false;
		    Timer timer;
		    Random random;

		    public GamePanel() {
		        random = new Random();
		        this.setPreferredSize(new Dimension(SCREEN_WIDTH, SCREEN_HEIGHT));
		        this.setBackground(Color.black);
		        this.setFocusable(true);
		        this.addKeyListener(new MyKeyAdapter());
		        startGame();
		    }

		    public void startGame() {
		        newApple();
		        running = true;
		        timer = new Timer(DELAY, this);
		        timer.start();
		    }

		    public void paintComponent(Graphics g) {
		        super.paintComponent(g);
		        draw(g);
		    }

		    public void draw(Graphics g) {
		        if (running) {
		            // Vẽ thức ăn (Quả táo màu đỏ)
		            g.setColor(Color.red);
		            g.fillOval(appleX, appleY, UNIT_SIZE, UNIT_SIZE);

		            // Vẽ con rắn
		            for (int i = 0; i < bodyParts; i++) {
		                if (i == 0) {
		                    g.setColor(Color.green); // Đầu rắn
		                    g.fillRect(x[i], y[i], UNIT_SIZE, UNIT_SIZE);
		                } else {
		                    g.setColor(new Color(45, 180, 0)); // Thân rắn
		                    g.fillRect(x[i], y[i], UNIT_SIZE, UNIT_SIZE);
		                }
		            }
		            
		            // Vẽ điểm số hiện tại
		            g.setColor(Color.white);
		            g.setFont(new Font("Arial", Font.BOLD, 25));
		            FontMetrics metrics = getFontMetrics(g.getFont());
		            g.drawString("Điểm: " + applesEaten, (SCREEN_WIDTH - metrics.stringWidth("Điểm: " + applesEaten)) / 2, g.getFont().getSize());
		        } else {
		            gameOver(g);
		        }
		    }

		    // Tạo ngẫu nhiên vị trí thức ăn mới
		    public void newApple() {
		        appleX = random.nextInt((int) (SCREEN_WIDTH / UNIT_SIZE)) * UNIT_SIZE;
		        appleY = random.nextInt((int) (SCREEN_HEIGHT / UNIT_SIZE)) * UNIT_SIZE;
		    }

		    // Xử lý di chuyển của rắn
		    public void move() {
		        for (int i = bodyParts; i > 0; i--) {
		            x[i] = x[i - 1];
		            y[i] = y[i - 1];
		        }

		        switch (direction) {
		            case 'U': y[0] = y[0] - UNIT_SIZE; break;
		            case 'D': y[0] = y[0] + UNIT_SIZE; break;
		            case 'L': x[0] = x[0] - UNIT_SIZE; break;
		            case 'R': x[0] = x[0] + UNIT_SIZE; break;
		        }
		    }

		    // Kiểm tra xem rắn có ăn được táo không
		    public void checkApple() {
		        if ((x[0] == appleX) && (y[0] == appleY)) {
		            bodyParts++;
		            applesEaten++;
		            newApple();
		        }
		    }

		    // Kiểm tra va chạm (va vào tường hoặc tự cắn chính mình)
		    public void checkCollisions() {
		        // Tự cắn đuôi
		        for (int i = bodyParts; i > 0; i--) {
		            if ((x[0] == x[i]) && (y[0] == y[i])) {
		                running = false;
		            }
		        }
		        // Va chạm tường trái/phải
		        if (x[0] < 0 || x[0] >= SCREEN_WIDTH) {
		            running = false;
		        }
		        // Va chạm tường trên/dưới
		        if (y[0] < 0 || y[0] >= SCREEN_HEIGHT) {
		            running = false;
		        }

		        if (!running) {
		            timer.stop();
		        }
		    }

		    // Hiển thị màn hình kết thúc game
		    public void gameOver(Graphics g) {
		        // Điểm số cuối cùng
		        g.setColor(Color.white);
		        g.setFont(new Font("Arial", Font.BOLD, 30));
		        FontMetrics metrics1 = getFontMetrics(g.getFont());
		        g.drawString("Tổng điểm: " + applesEaten, (SCREEN_WIDTH - metrics1.stringWidth("Tổng điểm: " + applesEaten)) / 2, SCREEN_HEIGHT / 3);

		        // Chữ Game Over
		        g.setColor(Color.red);
		        g.setFont(new Font("Arial", Font.BOLD, 75));
		        FontMetrics metrics2 = getFontMetrics(g.getFont());
		        g.drawString("GAME OVER", (SCREEN_WIDTH - metrics2.stringWidth("GAME OVER")) / 2, SCREEN_HEIGHT / 2);
		    }

		    @Override
		    public void actionPerformed(ActionEvent e) {
		        if (running) {
		            move();
		            checkApple();
		            checkCollisions();
		        }
		        repaint();
		    }

		    // Lắng nghe phím điều khiển từ bàn phím
		    public class MyKeyAdapter extends KeyAdapter {
		        @Override
		        public void keyPressed(KeyEvent e) {
		            switch (e.getKeyCode()) {
		                case KeyEvent.VK_LEFT:
		                    if (direction != 'R') direction = 'L';
		                    break;
		                case KeyEvent.VK_RIGHT:
		                    if (direction != 'L') direction = 'R';
		                    break;
		                case KeyEvent.VK_UP:
		                    if (direction != 'D') direction = 'U';
		                    break;
		                case KeyEvent.VK_DOWN:
		                    if (direction != 'U') direction = 'D';
		                    break;
		            }
		        }
		    }
		

	}


