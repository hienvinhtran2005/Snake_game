package view;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;
import javax.swing.ImageIcon;

import javax.swing.JPanel;
import javax.swing.SwingUtilities;

import model.Game;
import resources.Settings;
import resources.Settings.Colors;

public class Camera extends JPanel {

    private static final long serialVersionUID = 1L;

    private int homeX, homeY, homeW = 100, homeH = 40;
    private int restartX, restartY, restartW = 100, restartH = 40;
    private boolean isMouseOverHome = false;
    private boolean isMouseOverRestart = false;
    private Image iconHome = new ImageIcon(getClass().getResource("/resources/home.png")).getImage();
    private Image iconRestart = new ImageIcon(getClass().getResource("/resources/restart.png")).getImage();

    public Camera() {
        this.setFocusable(true);
        addKeyListener(Game.getController());
        this.setPreferredSize(new java.awt.Dimension(Settings.W * Settings.SIZE_CASE, Settings.H * Settings.SIZE_CASE));


        // Bắt sự kiện click
        addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent e) {
                if (Game.end && Game.showGameOverBox) {
                    int mx = e.getX();
                    int my = e.getY();

                    if (mx >= homeX && mx <= homeX + homeW && my >= homeY && my <= homeY + homeH) {
                        System.out.println("HOME CLICKED");
                        // Gọi lại menu từ lớp Window
                        java.awt.Window topWindow = SwingUtilities.getWindowAncestor(Camera.this);
                        if (topWindow instanceof Window) {
                            ((Window) topWindow).returnToMenu();
                        }
                    }

                    if (mx >= restartX && mx <= restartX + restartW && my >= restartY && my <= restartY + restartH) {
                        System.out.println("RESTART CLICKED");
                        Game.reinitialisation();
                        requestFocusInWindow(); // Đảm bảo nhận lại phím
                    }
                }
            }
        });

        // Bắt sự kiện di chuyển chuột
        addMouseMotionListener(new java.awt.event.MouseMotionAdapter() {
            @Override
            public void mouseMoved(java.awt.event.MouseEvent e) {
                if (Game.end && Game.showGameOverBox) {
                    int mx = e.getX();
                    int my = e.getY();

                    isMouseOverHome = mx >= homeX && mx <= homeX + homeW && my >= homeY && my <= homeY + homeH;
                    isMouseOverRestart = mx >= restartX && mx <= restartX + restartW && my >= restartY && my <= restartY + restartH;

                    repaint(); // Vẽ lại để hiển thị hiệu ứng
                }
            }
        });
    }

    @Override
    public void paintComponent(Graphics g) {
        Graphics2D g2d = (Graphics2D) g;
        Ground.shake();

        // Vẽ nền
        g2d.drawImage(Ground.imgTerrain, (int) Ground.decalage_shaking_x - Settings.SIZE_CASE, (int) Ground.decalage_shaking_y, null);
        g2d.drawImage(Ground.imgTerrain, Ground.imgTerrain.getWidth() + (int) Ground.decalage_shaking_x - 2 * Settings.SIZE_CASE, (int) Ground.decalage_shaking_y, null);

        // Vẽ các đối tượng
        for (Display d : Display.displayableMap.values()) {
            d.animationLoop();
            d.display(g2d);
        }

        // Vẽ menu
        g2d.setColor(Colors.MENU.value);
        g2d.fillRect(0, 0, Settings.W * Settings.SIZE_CASE, (int) (1 * Settings.SIZE_CASE));
        g2d.setColor(Colors.MENU_DARKER.value);
        g2d.fillRect(0, (int) (1 * Settings.SIZE_CASE) - 2, Settings.W * Settings.SIZE_CASE, 2);
        g2d.setColor(Colors.TRANSPARENT_SHADOW.value);
        g2d.fillRect(0, (int) (1 * Settings.SIZE_CASE), Settings.W * Settings.SIZE_CASE, 5);
        g2d.drawImage(Settings.Images.MENU_APPLE.value, 2, 4, 28, 22, null);
        g2d.setColor(Colors.FONT_DARK.value);
        g.setFont(Settings.f);
        g.drawString(String.valueOf(Game.score), 32, 23);
        g2d.setColor(Colors.FONT.value);
        g.drawString(String.valueOf(Game.score), 32, 21);

        // GAME OVER
        if (Game.end && Game.showGameOverBox) {
            g2d.setColor(new Color(0, 0, 0, 150));
            g2d.fillRect(0, 0, getWidth(), getHeight());

            int boxW = 300;
            int boxH = 200;
            int boxX = (getWidth() - boxW) / 2;
            int boxY = (getHeight() - boxH) / 2;

            g2d.setColor(new Color(255, 255, 255, 230));
            g2d.fillRoundRect(boxX, boxY, boxW, boxH, 30, 30);

            g2d.setColor(Color.RED);
            g2d.setStroke(new BasicStroke(4));
            g2d.drawRoundRect(boxX, boxY, boxW, boxH, 30, 30);

            // Text
            g2d.setFont(new Font("Arial", Font.BOLD, 28));
            g2d.drawString("GAME OVER", boxX + 60, boxY + 50);

            g2d.setFont(new Font("Arial", Font.PLAIN, 20));
            g2d.drawString("Score: " + Game.score, boxX + 60, boxY + 90);

            // Nút HOME và RESTART tròn
            homeW = homeH = 60;
            restartW = restartH = 60;
            homeX = boxX + 45;
            homeY = boxY + 120;
            restartX = boxX + 165;
            restartY = boxY + 120;

            int iconSize = 36;

            // HOME
            g2d.setColor(new Color(255, 0, 0, isMouseOverHome ? 120 : 60));
            g2d.fillOval(homeX, homeY, homeW, homeH);
            g2d.drawImage(iconHome, homeX + (homeW - iconSize) / 2, homeY + (homeH - iconSize) / 2, iconSize, iconSize, null);

            // RESTART
            g2d.setColor(new Color(255, 0, 0, isMouseOverRestart ? 120 : 60));
            g2d.fillOval(restartX, restartY, restartW, restartH);
            g2d.drawImage(iconRestart, restartX + (restartW - iconSize) / 2, restartY + (restartH - iconSize) / 2, iconSize, iconSize, null);
        }
    }
}
