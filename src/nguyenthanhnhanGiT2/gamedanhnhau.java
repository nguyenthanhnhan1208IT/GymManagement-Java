package nguyenthanhnhanGiT2;

	import javax.swing.*;
	import java.awt.*;
	import java.awt.event.ActionEvent;
	import java.awt.event.ActionListener;
	import java.awt.event.KeyAdapter;
	import java.awt.event.KeyEvent;

	public class gamedanhnhau extends JFrame {
	    public gamedanhnhau() {
	        this.add(new GamePanel());
	        this.setTitle("Trò Chơi Đối Kháng 2 Người");
	        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	        this.setResizable(false);
	        this.pack();
	        this.setVisible(true);
	        this.setLocationRelativeTo(null);
	    }

	    public static void main(String[] args) {
	        new gamedanhnhau();
	    }
	}

	class GamePanel extends JPanel implements ActionListener {
	    static final int WIDTH = 800;
	    static final int HEIGHT = 500;
	    static final int GROUND_Y = 400;
	    Timer timer;

	    // Người chơi 1 (Xanh dương) - Bên trái
	    int p1X = 150, p1Y = GROUND_Y - 80;
	    int p1Health = 100;
	    boolean p1Left, p1Right, p1Jump, p1Attack;
	    int p1YVelocity = 0;
	    boolean p1IsJumping = false;
	    int p1Direction = 1; // 1: Phải, -1: Trái
	    int p1AttackCooldown = 0;

	    // Người chơi 2 (Đỏ) - Bên phải
	    int p2X = 600, p2Y = GROUND_Y - 80;
	    int p2Health = 100;
	    boolean p2Left, p2Right, p2Jump, p2Attack;
	    int p2YVelocity = 0;
	    boolean p2IsJumping = false;
	    int p2Direction = -1; // 1: Phải, -1: Trái
	    int p2AttackCooldown = 0;

	    // Kích thước nhân vật
	    final int PLAYER_WIDTH = 50;
	    final int PLAYER_HEIGHT = 80;
	    final int SPEED = 6;
	    final int GRAVITY = 1;
	    final int JUMP_STRENGTH = -15;

	    public GamePanel() {
	        this.setPreferredSize(new Dimension(WIDTH, HEIGHT));
	        this.setBackground(new Color(40, 40, 40));
	        this.setFocusable(true);
	        this.addKeyListener(new KeyController());
	        timer = new Timer(16, this); // Chạy khoảng 60 FPS
	        timer.start();
	    }

	    @Override
	    public void paintComponent(Graphics g) {
	        super.paintComponent(g);
	        draw(g);
	    }

	    public void draw(Graphics g) {
	        // Vẽ mặt đất
	        g.setColor(Color.GRAY);
	        g.fillRect(0, GROUND_Y, WIDTH, HEIGHT - GROUND_Y);

	        // --- VẼ NGƯỜI CHƠI 1 (XANH DƯƠNG) ---
	        if (p1Health > 0) {
	            g.setColor(Color.BLUE);
	            g.fillRect(p1X, p1Y, PLAYER_WIDTH, PLAYER_HEIGHT);
	            // Vẽ tay khi đấm
	            if (p1AttackCooldown > 10) {
	                g.setColor(Color.CYAN);
	                int punchX = (p1Direction == 1) ? p1X + PLAYER_WIDTH : p1X - 30;
	                g.fillRect(punchX, p1Y + 20, 30, 15);
	            }
	        }

	        // --- VẼ NGƯỜI CHƠI 2 (ĐỎ) ---
	        if (p2Health > 0) {
	            g.setColor(Color.RED);
	            g.fillRect(p2X, p2Y, PLAYER_WIDTH, PLAYER_HEIGHT);
	            // Vẽ tay khi đấm
	            if (p2AttackCooldown > 10) {
	                g.setColor(Color.ORANGE);
	                int punchX = (p2Direction == 1) ? p2X + PLAYER_WIDTH : p2X - 30;
	                g.fillRect(punchX, p2Y + 20, 30, 15);
	            }
	        }

	        // --- VẼ THANH MÁU (UI) ---
	        // Thanh máu P1
	        g.setColor(Color.DARK_GRAY);
	        g.fillRect(50, 30, 200, 20);
	        g.setColor(Color.GREEN);
	        g.fillRect(50, 30, Math.max(0, p1Health * 2), 20);
	        g.setColor(Color.WHITE);
	        g.drawString("Player 1 (A-D-W-S)", 50, 25);

	        // Thanh máu P2
	        g.setColor(Color.DARK_GRAY);
	        g.fillRect(WIDTH - 250, 30, 200, 20);
	        g.setColor(Color.GREEN);
	        g.fillRect(WIDTH - 250, 30, Math.max(0, p2Health * 2), 20);
	        g.setColor(Color.WHITE);
	        g.drawString("Player 2 (Mũi tên & ENTER)", WIDTH - 250, 25);

	        // Hiển thị kết quả khi kết thúc game
	        if (p1Health <= 0 || p2Health <= 0) {
	            g.setFont(new Font("Arial", Font.BOLD, 50));
	            g.setColor(Color.GOLDENROD);
	            String msg = (p1Health <= 0) ? "PLAYER 2 CHIẾN THẮNG!" : "PLAYER 1 CHIẾN THẮNG!";
	            g.drawString(msg, WIDTH / 2 - 250, HEIGHT / 2);
	        }
	    }

	    @Override
	    public void actionPerformed(ActionEvent e) {
	        if (p1Health > 0 && p2Health > 0) {
	            updatePlayer1();
	            updatePlayer2();
	            checkHits();
	        }
	        repaint();
	    }

	    private void updatePlayer1() {
	        // Di chuyển ngang
	        if (p1Left && p1X > 0) { p1X -= SPEED; p1Direction = -1; }
	        if (p1Right && p1X < WIDTH - PLAYER_WIDTH) { p1X += SPEED; p1Direction = 1; }
	        
	        // Nhảy và trọng lực
	        if (p1Jump && !p1IsJumping) {
	            p1YVelocity = JUMP_STRENGTH;
	            p1IsJumping = true;
	        }
	        p1Y += p1YVelocity;
	        p1YVelocity += GRAVITY;
	        if (p1Y >= GROUND_Y - PLAYER_HEIGHT) {
	            p1Y = GROUND_Y - PLAYER_HEIGHT;
	            p1YVelocity = 0;
	            p1IsJumping = false;
	        }

	        // Đếm hồi chiêu đấm
	        if (p1AttackCooldown > 0) p1AttackCooldown--;
	    }

	    private void updatePlayer2() {
	        // Di chuyển ngang
	        if (p2Left && p2X > 0) { p2X -= SPEED; p2Direction = -1; }
	        if (p2Right && p2X < WIDTH - PLAYER_WIDTH) { p2X += SPEED; p2Direction = 1; }
	        
	        // Nhảy và trọng lực
	        if (p2Jump && !p2IsJumping) {
	            p2YVelocity = JUMP_STRENGTH;
	            p2IsJumping = true;
	        }
	        p2Y += p2YVelocity;
	        p2YVelocity += GRAVITY;
	        if (p2Y >= GROUND_Y - PLAYER_HEIGHT) {
	            p2Y = GROUND_Y - PLAYER_HEIGHT;
	            p2YVelocity = 0;
	            p2IsJumping = false;
	        }

	        // Đếm hồi chiêu đấm
	        if (p2AttackCooldown > 0) p2AttackCooldown--;
	    }

	    private void checkHits() {
	        // Khoảng cách va chạm đòn đánh (Phạm vi đấm 30px rộng, tầm cao tương đương)
	        int attackRange = 30;

	        // P1 đấm P2
	        if (p1Attack && p1AttackCooldown == 0) {
	            p1AttackCooldown = 20; // Đặt thời gian hồi đòn
	            int p1PunchRightX = p1X + PLAYER_WIDTH;
	            int p1PunchLeftX = p1X - attackRange;

	            if (p1Direction == 1) { // Đấm sang phải
	                if (p1PunchRightX >= p2X && p1PunchRightX <= p2X + PLAYER_WIDTH && p1Y + 40 >= p2Y && p1Y <= p2Y + PLAYER_HEIGHT) {
	                    p2Health -= 10;
	                }
	            } else { // Đấm sang trái
	                if (p1PunchLeftX <= p2X + PLAYER_WIDTH && p1PunchLeftX >= p2X && p1Y + 40 >= p2Y && p1Y <= p2Y + PLAYER_HEIGHT) {
	                    p2Health -= 10;
	                }
	            }
	        }

	        // P2 đấm P1
	        if (p2Attack && p2AttackCooldown == 0) {
	            p2AttackCooldown = 20;
	            int p2PunchRightX = p2X + PLAYER_WIDTH;
	            int p2PunchLeftX = p2X - attackRange;

	            if (p2Direction == 1) {
	                if (p2PunchRightX >= p1X && p2PunchRightX <= p1X + PLAYER_WIDTH && p2Y + 40 >= p1Y && p2Y <= p1Y + PLAYER_HEIGHT) {
	                    p1Health -= 10;
	                }
	            } else {
	                if (p2PunchLeftX <= p1X + PLAYER_WIDTH && p2PunchLeftX >= p1X && p2Y + 40 >= p1Y && p2Y <= p1Y + PLAYER_HEIGHT) {
	                    p1Health -= 10;
	                }
	            }
	        }
	    }

	    private class KeyController extends KeyAdapter {
	        @Override
	        public void keyPressed(KeyEvent e) {
	            int key = e.getKeyCode();
	            // Player 1 điều khiển
	            if (key == KeyEvent.VK_A) p1Left = true;
	            if (key == KeyEvent.VK_D) p1Right = true;
	            if (key == KeyEvent.VK_W) p1Jump = true;
	            if (key == KeyEvent.VK_S) p1Attack = true;

	            // Player 2 điều khiển
	            if (key == KeyEvent.VK_LEFT) p2Left = true;
	            if (key == KeyEvent.VK_RIGHT) p2Right = true;
	            if (key == KeyEvent.VK_UP) p2Jump = true;
	            if (key == KeyEvent.VK_ENTER) p2Attack = true;
	        }

	        @Override
	        public void keyReleased(KeyEvent e) {
	            int key = e.getKeyCode();
	            // Player 1 nhả phím
	            if (key == KeyEvent.VK_A) p1Left = false;
	            if (key == KeyEvent.VK_D) p1Right = false;
	            if (key == KeyEvent.VK_W) p1Jump = false;
	            if (key == KeyEvent.VK_S) p1Attack = false;

	            // Player 2 nhả phím
	            if (key == KeyEvent.VK_LEFT) p2Left = false;
	            if (key == KeyEvent.VK_RIGHT) p2Right = false;
	            if (key == KeyEvent.VK_UP) p2Jump = false;
	            if (key == KeyEvent.VK_ENTER) p2Attack = false;
	        }
	    }
	}


