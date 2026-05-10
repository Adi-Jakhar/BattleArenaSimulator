import javax.swing.*;
import java.awt.*;

public class BattlePanel extends JPanel {
    private Image playerImg;
    private Image enemyImg;
    private Image bgImg;

    private int enemyOffsetX = 0;
    private boolean isFlashing = false;

    public BattlePanel() {
        // Attempt to load images from assets folder
        playerImg = new ImageIcon("src/assets/player.png").getImage();
        enemyImg = new ImageIcon("src/assets/enemy.png").getImage();
        bgImg = new ImageIcon("src/assets/background.png").getImage();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        Graphics2D g2d = (Graphics2D) g;
        // Keep pixel art sharp when scaling up
        g2d.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_NEAREST_NEIGHBOR);

        // Draw background or a fallback color if not found
        if (bgImg != null && bgImg.getWidth(this) > 0) {
            g2d.drawImage(bgImg, 0, 0, getWidth(), getHeight(), this);
        } else {
            g2d.setColor(new Color(135, 206, 235)); // Sky blue
            g2d.fillRect(0, 0, getWidth(), getHeight() / 2);
            g2d.setColor(new Color(34, 139, 34)); // Grass green
            g2d.fillRect(0, getHeight() / 2, getWidth(), getHeight() / 2);

            // Draw some decorative ellipses for battle spots
            g2d.setColor(new Color(0, 100, 0, 100)); // Dark green shadow
            g2d.fillOval(450, 180, 250, 80); // Enemy spot
            g2d.fillOval(80, 350, 250, 80); // Player spot
        }

        // Draw enemy with shake offset
        if (enemyImg != null && enemyImg.getWidth(this) > 0) {
            g2d.drawImage(enemyImg, 480 + enemyOffsetX, 20, 200, 200, this);
        } else {
            g2d.setColor(Color.RED);
            g2d.fillRect(500 + enemyOffsetX, 100, 150, 150);
            g2d.setColor(Color.WHITE);
            g2d.drawString("Enemy", 550 + enemyOffsetX, 170);
        }

        // Draw player
        if (playerImg != null && playerImg.getWidth(this) > 0) {
            g2d.drawImage(playerImg, 100, 180, 220, 220, this);
        } else {
            g2d.setColor(Color.BLUE);
            g2d.fillRect(100, 250, 150, 150);
            g2d.setColor(Color.WHITE);
            g2d.drawString("Player", 150, 320);
        }

        // Flash effect for attacks
        if (isFlashing) {
            g2d.setColor(new Color(255, 255, 255, 150));
            g2d.fillRect(0, 0, getWidth(), getHeight());
        }
    }

    public void shakeEnemy() {
        new Thread(() -> {
            try {
                for (int i = 0; i < 6; i++) {
                    enemyOffsetX = (i % 2 == 0) ? 15 : -15;
                    repaint();
                    Thread.sleep(50);
                }
                enemyOffsetX = 0;
                repaint();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }).start();
    }

    public void flashScreen() {
        new Thread(() -> {
            try {
                isFlashing = true;
                repaint();
                Thread.sleep(80);
                isFlashing = false;
                repaint();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }).start();
    }
}
