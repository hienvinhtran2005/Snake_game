/*
 * AboutUs frame for displaying the about us information
 */
package snake_moving_game;

import java.awt.Image;
import java.awt.Toolkit;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class AboutUs extends JFrame {
    private Home homeFrame;
    private static final int FRAME_WIDTH = 800;
    private static final int FRAME_HEIGHT = 500;

    public AboutUs(Home home) {
        this.homeFrame = home;
        initComponents();
    }

    private void initComponents() {
        // Set frame properties
        setSize(FRAME_WIDTH, FRAME_HEIGHT);
        setResizable(false);
        setLocationRelativeTo(null); // Center the frame
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        // Set frame icon
        Image icon = Toolkit.getDefaultToolkit().getImage(getClass().getResource("/img/logo.png"));
        if (icon != null) {
            setIconImage(icon);
        } else {
            System.out.println("Frame icon not found at: " + getClass().getResource("/img/logo.png"));
        }

        // Create label for About Us image as background
        JLabel aboutUsLabel = new JLabel();
        ImageIcon aboutUsIcon = new ImageIcon(getClass().getResource("/img/AboutUs.png"));
        if (aboutUsIcon.getImage() == null) {
            System.out.println("AboutUs image not found at: " + getClass().getResource("/img/AboutUs.png"));
            aboutUsLabel.setText("Hình ảnh không tải được! Kiểm tra file AboutUs.png trong thư mục img.");
            aboutUsLabel.setBounds(0, 0, FRAME_WIDTH, FRAME_HEIGHT);
        } else {
            // Scale image to exactly 800x500 to fill the frame
            Image img = aboutUsIcon.getImage().getScaledInstance(FRAME_WIDTH, FRAME_HEIGHT, Image.SCALE_SMOOTH);
            aboutUsIcon = new ImageIcon(img);
            aboutUsLabel.setIcon(aboutUsIcon);
            aboutUsLabel.setBounds(0, 0, FRAME_WIDTH, FRAME_HEIGHT); // Fill entire frame
        }

        // Create Home button
        JButton homeButton = new JButton();
        ImageIcon homeIcon = new ImageIcon(getClass().getResource("/img/back_button.png"));
        if (homeIcon.getImage() == null) {
            System.out.println("Back button image not found at: " + getClass().getResource("/img/back_button.png"));
            homeButton.setText("Home");
            homeButton.setBounds(10, 10, 100, 40); // Default size for text button
        } else {
            // Use original button size or scale to 50x50 for visibility
            Image buttonImg = homeIcon.getImage().getScaledInstance(50, 40, Image.SCALE_SMOOTH);
            homeIcon = new ImageIcon(buttonImg);
            homeButton.setIcon(homeIcon);
            homeButton.setBorderPainted(false);
            homeButton.setContentAreaFilled(false);
            homeButton.setFocusPainted(false);
            homeButton.setBounds(10, 10, homeIcon.getIconWidth(), homeIcon.getIconHeight());
        }

        // Add action listener for Home button
        homeButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                homeFrame.setVisible(true); // Show Home frame
                dispose(); // Close AboutUs frame
            }
        });

        // Set layout and add components
        getContentPane().setLayout(null);
        getContentPane().add(aboutUsLabel); // Add background label first
        getContentPane().add(homeButton);   // Add button on top

        // Ensure button is on top of the image
        getContentPane().setComponentZOrder(homeButton, 0);
        getContentPane().setComponentZOrder(aboutUsLabel, 1);
    }
}