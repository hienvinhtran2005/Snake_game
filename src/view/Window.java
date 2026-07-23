package view;

import java.awt.Image;
import java.awt.Toolkit;

import javax.swing.JFrame;
import javax.swing.SwingUtilities;

import model.Game;
import resources.Settings;

/**
 * Window of the game
 *
 */
public class Window extends JFrame implements Runnable {

    private static final long serialVersionUID = 1L;
    //difference between the real size of the windows and the screen game
    public static int differenceHeight;
    public static int differenceWidth;
    //Camera of the game
    public static Camera drawing;

    private JFrame menuFrame; // <- để quay về menu

    /**
     * Main
     *
     * @param args
     */
//    public static void main(String[] args) {
//        // Khi chạy trực tiếp thì không có menu
//        new Window(null);
//    }
    /**
     * Constructor of the window
     */
    public Window(JFrame menuFrame) {
        super();
        this.menuFrame = menuFrame;
        Settings.genereFont();
        Ground.generateTerrain(Settings.SIZE_CASE, Settings.W, Settings.H);
        configureCamera();
        this.pack();
        getDifferencesDimension();
        setGraphicsWindow();
        setEvenementiel();
        Game.reinitialisation();
        Thread t = new Thread(this);
        t.start();
        this.pack();
    }

    public void setGraphicsWindow() {
        //This function is used for the graphics of the window

        this.setSize(Settings.W * Settings.SIZE_CASE + differenceWidth, Settings.H * Settings.SIZE_CASE + differenceHeight);
        this.setLocationRelativeTo(null); // Căn giữa cửa sổ
        this.setVisible(true);
        this.setResizable(false);
        this.setTitle("Snake Game");
        Image icon = Toolkit.getDefaultToolkit().getImage(getClass().getResource("/img/logo.png"));
        this.setIconImage(icon);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    /**
     * This function finds the differences between the real size of the window
     * and the size of the screen game
     */
    public void getDifferencesDimension() {
        differenceWidth = getSize().width - drawing.getSize().width;
        differenceHeight = getSize().height - drawing.getSize().height;
    }

    /**
     * Add the event handler to the game
     */
    public void setEvenementiel() {
        this.addKeyListener(Game.getController());
    }

    /**
     * Configure the content of the camera
     */
    public void configureCamera() {
        drawing = new Camera();
        this.setContentPane(drawing);
        setVisible(true);
    }

    /**
     * Begins the loop of the game
     */
    public void run() {
        while (true) {
            try {
                Game.loop();
                drawing.repaint();
                Thread.sleep(5);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public void returnToMenu() {
        if (menuFrame != null) {
            menuFrame.setVisible(true);
            this.dispose();
        }
    }
}
