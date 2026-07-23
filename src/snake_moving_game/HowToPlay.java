package snake_moving_game;

import java.awt.Image;
import java.awt.Toolkit;
import javax.swing.*;

public class HowToPlay extends JFrame {
    private Home homeFrame;
    private static final int FRAME_WIDTH = 900;
    private static final int FRAME_HEIGHT = 500;

    public HowToPlay(Home home) {
        this.homeFrame = home;
        initComponents();
    }

    private void initComponents() {
        // Cấu hình cửa sổ
        setSize(FRAME_WIDTH, FRAME_HEIGHT);
        setResizable(false);
        setLocationRelativeTo(null); // căn giữa màn hình
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        // Gán icon cho cửa sổ
        Image icon = Toolkit.getDefaultToolkit().getImage(getClass().getResource("/img/logo.png"));
        setIconImage(icon);

        // Label để chứa hình nền hướng dẫn
        JLabel howToPlayLabel = new JLabel();
        ImageIcon howToPlayIcon = new ImageIcon(getClass().getResource("/img/HowToPlay.png")); // bạn cần thêm ảnh này
        if (howToPlayIcon.getImage() == null) {
            System.out.println("Không tìm thấy ảnh HowToPlay.png");
            howToPlayLabel.setText("Không thể tải hình ảnh!");
            howToPlayLabel.setBounds(0, 0, FRAME_WIDTH, FRAME_HEIGHT);
        } else {
            // Resize ảnh đúng kích thước cửa sổ
            Image img = howToPlayIcon.getImage().getScaledInstance(FRAME_WIDTH, FRAME_HEIGHT, Image.SCALE_SMOOTH);
            howToPlayIcon = new ImageIcon(img);
            howToPlayLabel.setIcon(howToPlayIcon);
            howToPlayLabel.setBounds(0, 0, FRAME_WIDTH, FRAME_HEIGHT);
        }

        // Tạo nút Home
        JButton homeButton = new JButton();
        ImageIcon homeIcon = new ImageIcon(getClass().getResource("/img/back_button.png")); // nên là hình nút quay lại
        if (homeIcon.getImage() == null) {
            System.out.println("Không tìm thấy ảnh back_button.png");
            homeButton.setText("Home");
            homeButton.setBounds(10, 10, 100, 40);
        } else {
            Image buttonImg = homeIcon.getImage().getScaledInstance(50, 40, Image.SCALE_SMOOTH);
            homeIcon = new ImageIcon(buttonImg);
            homeButton.setIcon(homeIcon);
            homeButton.setBorderPainted(false);
            homeButton.setContentAreaFilled(false);
            homeButton.setFocusPainted(false);
            homeButton.setBounds(10, 10, 50, 40);
        }

        // Xử lý sự kiện bấm nút Home
        homeButton.addActionListener(e -> {
            homeFrame.setVisible(true); // hiển thị lại menu chính
            dispose(); // đóng cửa sổ hướng dẫn
        });

        // Bố cục
        getContentPane().setLayout(null);
        getContentPane().add(howToPlayLabel); // đặt background trước
        getContentPane().add(homeButton);     // đặt nút lên trên

        // Đảm bảo nút hiển thị phía trên hình nền
        getContentPane().setComponentZOrder(homeButton, 0);
        getContentPane().setComponentZOrder(howToPlayLabel, 1);
    }
}
