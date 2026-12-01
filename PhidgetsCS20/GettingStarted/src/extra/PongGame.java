package extra;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import com.phidget22.*;

public class PongGame extends JPanel implements ActionListener, KeyListener {
    // Window and object dimensions
    private static final int WIDTH = 800, HEIGHT = 600;
    private static final int PADDLE_W = 15, PADDLE_H = 90, BALL_SIZE = 20;

    // Positions and velocities
    private int p1Y = HEIGHT / 2 - PADDLE_H / 2;
    private int p2Y = HEIGHT / 2 - PADDLE_H / 2;
    private int p1Vel = 0, p2Vel = 0;
    private int ballX = WIDTH / 2, ballY = HEIGHT / 2;
    private int ballVelX = 5, ballVelY = 5;
    private int score1 = 0, score2 = 0;

    public PongGame() {
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.BLACK);
        setFocusable(true);
        addKeyListener(this);

        // Game loop running at ~60 FPS (16ms delay)
        Timer timer = new Timer(16, this);
        timer.start();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.setColor(Color.WHITE);

        // Draw paddles, ball, and center line
        g.fillRect(20, p1Y, PADDLE_W, PADDLE_H);
        g.fillRect(WIDTH - 20 - PADDLE_W, p2Y, PADDLE_W, PADDLE_H);
        g.fillOval(ballX, ballY, BALL_SIZE, BALL_SIZE);
        g.drawLine(WIDTH / 2, 0, WIDTH / 2, HEIGHT);

        // Draw scores
        g.setFont(new Font("Monospaced", Font.BOLD, 36));
        g.drawString(String.valueOf(score1), WIDTH / 4, 50);
        g.drawString(String.valueOf(score2), WIDTH * 3 / 4, 50);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        // Move paddles and keep within screen bounds
        p1Y = Math.max(0, Math.min(HEIGHT - PADDLE_H, p1Y + p1Vel));
        p2Y = Math.max(0, Math.min(HEIGHT - PADDLE_H, p2Y + p2Vel));

        // Move ball
        ballX += ballVelX;
        ballY += ballVelY;

        // Bounce off top and bottom walls
        if (ballY <= 0 || ballY >= HEIGHT - BALL_SIZE) {
            ballVelY = -ballVelY;
        }

        // Paddle collision boxes
        Rectangle ballRect = new Rectangle(ballX, ballY, BALL_SIZE, BALL_SIZE);
        Rectangle p1Rect = new Rectangle(20, p1Y, PADDLE_W, PADDLE_H);
        Rectangle p2Rect = new Rectangle(WIDTH - 20 - PADDLE_W, p2Y, PADDLE_W, PADDLE_H);

        if (ballRect.intersects(p1Rect) || ballRect.intersects(p2Rect)) {
            ballVelX = -ballVelX;
        }

        // Scoring and reset
        if (ballX < 0) {
            score2++;
            resetBall();
        } else if (ballX > WIDTH) {
            score1++;
            resetBall();
        }

        repaint(); // Redraw screen
    }

    private void resetBall() {
        ballX = WIDTH / 2 - BALL_SIZE / 2;
        ballY = HEIGHT / 2 - BALL_SIZE / 2;
        ballVelX = -ballVelX;
    }

    @Override
    public void keyPressed(KeyEvent e) {
        int key = e.getKeyCode();
        if (key == KeyEvent.VK_W) p1Vel = -7;
        if (key == KeyEvent.VK_S) p1Vel = 7;
        if (key == KeyEvent.VK_UP) p2Vel = -7;
        if (key == KeyEvent.VK_DOWN) p2Vel = 7;
    }

    @Override
    public void keyReleased(KeyEvent e) {
        int key = e.getKeyCode();
        if (key == KeyEvent.VK_W || key == KeyEvent.VK_S) p1Vel = 0;
        if (key == KeyEvent.VK_UP || key == KeyEvent.VK_DOWN) p2Vel = 0;
    }

    @Override
    public void keyTyped(KeyEvent e) {}

    public static void main(String[] args) {
        JFrame frame = new JFrame("Pong");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setResizable(false);
        frame.add(new PongGame());
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
