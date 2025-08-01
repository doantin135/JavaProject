package com.mycompany.snakegame;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.util.Random;
public class GamePanel extends JPanel implements ActionListener{

	static final int SCREEN_WIDTH = 1300;
	static final int SCREEN_HEIGHT = 750;
	static final int UNIT_SIZE = 50;
	static final int GAME_UNITS = (SCREEN_WIDTH*SCREEN_HEIGHT)/(UNIT_SIZE*UNIT_SIZE);
	int DELAY = GameFrame.selectedDelay;
	final int x[] = new int[GAME_UNITS];
	final int y[] = new int[GAME_UNITS]; 
	int bodyParts = 6;
	int applesEaten;
	int appleX;
	int appleY;
	char direction = 'R';
	boolean running = false;
	Timer timer;
	Random random;
	
	GamePanel(){
		random = new Random();
		this.setPreferredSize(new Dimension(SCREEN_WIDTH,SCREEN_HEIGHT));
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
                //  Vẽ táo đẹp hơn
                g.setColor(new Color(255, 0, 0));
                g.fillOval(appleX, appleY, UNIT_SIZE, UNIT_SIZE);

                // Cuống táo
                g.setColor(new Color(139, 69, 19));
                g.fillRect(appleX + UNIT_SIZE/2 - 3, appleY - 8, 6, 10);

                // Lá táo
                g.setColor(new Color(0, 200, 0));
                g.fillOval(appleX + UNIT_SIZE/2 + 2, appleY - 10, 12, 12);

                //  Vẽ rắn đẹp hơn
                for (int i = 0; i < bodyParts; i++) {
                    if (i == 0) { 
                        // Đầu rắn
                        g.setColor(new Color(0, 200, 0));
                        g.fillRoundRect(x[i], y[i], UNIT_SIZE, UNIT_SIZE, 25, 25);

                        // Mắt rắn
                        g.setColor(Color.white);
                        g.fillOval(x[i] + 10, y[i] + 10, 10, 10);
                        g.fillOval(x[i] + 30, y[i] + 10, 10, 10);

                        g.setColor(Color.black);
                        g.fillOval(x[i] + 12, y[i] + 12, 5, 5);
                        g.fillOval(x[i] + 32, y[i] + 12, 5, 5);
                    } 
                    else { 
                        // Thân rắn bo tròn
                        g.setColor(new Color(34, 139, 34));
                        g.fillRoundRect(x[i], y[i], UNIT_SIZE, UNIT_SIZE, 20, 20);

                        // Viền cho gọn
                        g.setColor(Color.black);
                        g.drawRoundRect(x[i], y[i], UNIT_SIZE, UNIT_SIZE, 20, 20);
                    }
                }

                // 🏆 Hiển thị điểm số
                g.setColor(Color.red);
                g.setFont(new Font("Ink Free", Font.BOLD, 40));
                FontMetrics metrics = getFontMetrics(g.getFont());
                g.drawString("Score: " + applesEaten,
                        (SCREEN_WIDTH - metrics.stringWidth("Score: " + applesEaten)) / 2,
                        g.getFont().getSize());

            } else {
                gameOver(g);
            }
}

	public void newApple(){
		appleX = random.nextInt((int)(SCREEN_WIDTH/UNIT_SIZE))*UNIT_SIZE;
		appleY = random.nextInt((int)(SCREEN_HEIGHT/UNIT_SIZE))*UNIT_SIZE;
	}
	public void move(){
		for(int i = bodyParts;i>0;i--) {
			x[i] = x[i-1];
			y[i] = y[i-1];
		}
		
		switch(direction) {
		case 'U':
			y[0] = y[0] - UNIT_SIZE;
			break;
		case 'D':
			y[0] = y[0] + UNIT_SIZE;
			break;
		case 'L':
			x[0] = x[0] - UNIT_SIZE;
			break;
		case 'R':
			x[0] = x[0] + UNIT_SIZE;
			break;
		}
		
	}
	public void checkApple() {
		if((x[0] == appleX) && (y[0] == appleY)) {
			bodyParts++;
			applesEaten++;
			newApple();
		}
	}
	public void checkCollisions() {
		//checks if head collides with body
		for(int i = bodyParts;i>0;i--) {
			if((x[0] == x[i])&& (y[0] == y[i])) {
				running = false;
			}
		}
		//check if head touches left border
		if(x[0] < 0) {
			running = false;
		}
		//check if head touches right border
		if(x[0] > SCREEN_WIDTH) {
			running = false;
		}
		//check if head touches top border
		if(y[0] < 0) {
			running = false;
		}
		//check if head touches bottom border
		if(y[0] > SCREEN_HEIGHT) {
			running = false;
		}
		
		if(!running) {
			timer.stop();
		}
	}
	public void gameOver(Graphics g) {
		//Score
		g.setColor(Color.red);
		g.setFont( new Font("Ink Free",Font.BOLD, 40));
		FontMetrics metrics1 = getFontMetrics(g.getFont());
		g.drawString("Score: "+applesEaten, (SCREEN_WIDTH - metrics1.stringWidth("Score: "+applesEaten))/2, g.getFont().getSize());
		//Game Over text
		g.setColor(Color.red);
		g.setFont( new Font("Ink Free",Font.BOLD, 75));
		FontMetrics metrics2 = getFontMetrics(g.getFont());
		g.drawString("Game Over", (SCREEN_WIDTH - metrics2.stringWidth("Game Over"))/2, SCREEN_HEIGHT/2);
                
                // Thông báo nhấn R để chơi lại
                g.setColor(Color.white);
                g.setFont(new Font("Ink Free", Font.BOLD, 35));
                FontMetrics metrics3 = getFontMetrics(g.getFont());
                g.drawString("Press R to Restart", 
                    (SCREEN_WIDTH - metrics3.stringWidth("Press R to Restart")) / 2, 
                    SCREEN_HEIGHT / 2 + 80);
                
                // Sau khi vẽ "Press R to Restart"
                    String playerName = JOptionPane.showInputDialog(null, "Nhập tên của bạn:", "Lưu điểm", JOptionPane.PLAIN_MESSAGE);
                    if (playerName != null && !playerName.isEmpty()) {
                        ScoreManager.saveScore(playerName, applesEaten);
                    }

                    // Hiển thị bảng xếp hạng
                    java.util.List<String> topScores = ScoreManager.getTopScores();
                    StringBuilder sb = new StringBuilder("🏆 Top 5 Điểm Cao:\n");
                    for (String s : topScores) {
                        sb.append(s.replace(":", " - ")).append("\n");
                    }
                    JOptionPane.showMessageDialog(null, sb.toString(), "Bảng xếp hạng", JOptionPane.INFORMATION_MESSAGE);

	}
        
        public void restartGame() {
                bodyParts = 6;
                applesEaten = 0;
                direction = 'R';
                running = true;
                for (int i = 0; i < GAME_UNITS; i++) {
                    x[i] = 0;
                    y[i] = 0;
                }
                startGame();
                repaint();
        }

	@Override
	public void actionPerformed(ActionEvent e) {
		
		if(running) {
			move();
			checkApple();
			checkCollisions();
		}
		repaint();
	}
	
	public class MyKeyAdapter extends KeyAdapter{
		@Override
		public void keyPressed(KeyEvent e) {
			switch(e.getKeyCode()) {
			case KeyEvent.VK_LEFT:
				if(direction != 'R') {
					direction = 'L';
				}
				break;
			case KeyEvent.VK_RIGHT:
				if(direction != 'L') {
					direction = 'R';
				}
				break;
			case KeyEvent.VK_UP:
				if(direction != 'D') {
					direction = 'U';
				}
				break;
			case KeyEvent.VK_DOWN:
				if(direction != 'U') {
					direction = 'D';
				}
				break;
                        case KeyEvent.VK_R:
                                if (!running) {
                                    restartGame();
                                }
                                break;
			}
		}
	}
}
