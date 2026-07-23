package model;

import java.util.LinkedList;
import java.util.List;

import controller.Controller;
import data.Top10;
import javax.swing.JOptionPane;
import model.Apple.Type;
import resources.Settings;
import resources.Settings.Direction;
import view.Display;
import view.Menu;
import view.Window;

/**
 * The class game handles all the event happening inside the game such as the
 * main loop of the game
 *
 */
public class Game {
    //Controller

    private static int baseSpeed = 20;
    private static long speedEffectEndTime = 0; // thời điểm hiệu ứng kết thúc
    private static boolean isSpeedChanged = false;
    private static Thread speedTimer;
    static Controller ctrl = new Controller();
    //Physical objects to remove from the game
    static List<Physical> toRemove = new LinkedList<>();
    //Physical objects to add int the game
    static List<Physical> toAdd = new LinkedList<>();
    //List of the components of the game
    static List<Physical> listComponents = new LinkedList<>();
    //Snake
    public static Player snake;
    //Tells if the game is ended or not
    public static boolean end = false;
    public static boolean showGameOverBox = false;
    //score
    public static int score = 0;

    public static void gameOver(int score) {
        // Kiểm tra nếu người chơi có điểm trong Top 10
        String playerName = JOptionPane.showInputDialog("Nhap ten cua ban de luu vao Top Rank:");

        // Kiểm tra nếu người chơi đã nhập tên và không trống
        if (playerName != null && !playerName.trim().isEmpty()) {
            // Lưu điểm vào Top 10
            Top10.addScore(playerName, score);
            JOptionPane.showMessageDialog(null, "Diem cua ban da duoc luu vao Top Rank!");
        }
    }

    /**
     * Main loop of the game. This function is enclenched every 5ms
     */
    public static void loop() {
        System.out.println("loop: end = " + end);
        if (!end) {
            handleController();
            handleObjects();
        }
        loopObjects();
        Menu.handleMenu();
    }

    /**
     * Handle the controls of the game (refering to class controller)
     */
    public static void handleController() {
        if (ctrl.getStatePressed(Controller.Control.LEFT.value)) {
            snake.move(Direction.LEFT);
        } else if (ctrl.getStatePressed(Controller.Control.UP.value)) {
            snake.move(Direction.UP);
        } else if (ctrl.getStatePressed(Controller.Control.RIGHT.value)) {
            snake.move(Direction.RIGHT);
        } else if (ctrl.getStatePressed(Controller.Control.DOWN.value)) {
            snake.move(Direction.DOWN);
        }
    }

    /**
     * Handle all the adding/removing event of the game
     */
    public static void handleObjects() {
        for (Physical d : toRemove) {
            listComponents.remove(d);
        }
        toRemove.clear();
        for (Physical d : toAdd) {
            listComponents.add(d);
        }
        toAdd.clear();
    }

    /**
     * Handle all the events of the components of the game (such as colliding)
     */
    public static void loopObjects() {
        for (Physical d : listComponents) {
            d.calculCollision(listComponents);
            d.loop();
            listComponents.removeAll(toRemove);
            toRemove.clear();
        }
    }

    /**
     * Reinitialisation of the game
     */
    public static void reinitialisation() {
        end = false;
        showGameOverBox = false;
        listComponents.clear();
        Display.clear();

        // Reset trạng thái tốc độ
        speedEffectEndTime = 0;
        isSpeedChanged = false;
        if (speedTimer != null && speedTimer.isAlive()) {
            speedTimer.interrupt();
        }

        // Khởi tạo mới
        score = 0;
        snake = new Player(120 + Settings.DECALAGE_PERSO_CASE_X + Player.SIZE / 2, 60 + Settings.DECALAGE_PERSO_CASE_Y - Player.SIZE / 2);
        snake.setSpeed(baseSpeed); // <-- Quan trọng
        Apple pomme1 = new Apple(5, 5, Apple.Type.NORMAL);
        add(snake);
        add(pomme1);
        genereApple();
        int numObstacles = 7;
        for (int i = 0; i < numObstacles; i++) {
            boolean validPosition = false;
            int casex, casey;
            do {
                casex = (int) (Settings.W * Math.random());
                casey = (int) (((Settings.H - 2) * Math.random())) + 1; // Ensure obstacle fits within grid
                validPosition = isValidObstaclePosition(casex, casey, snake, pomme1);
            } while (!validPosition);
            Obstacle obstacle = new Obstacle(casex, casey);
            add(obstacle);
        }

        //Window.drawing.requestFocusInWindow();
        // view.Window.drawing.requestFocusInWindow();
    }

    private static boolean isValidObstaclePosition(int casex, int casey, Player snake, Apple apple) {
        // Check snake position (head and initial segment)
        int snakeCaseX = (int) (snake.getFirstPositionX() / Settings.SIZE_CASE);
        int snakeCaseY = (int) (snake.getFirstPositionY() / Settings.SIZE_CASE);
        int appleCaseX = (int) (apple.getX() / Settings.SIZE_CASE);
        int appleCaseY = (int) (apple.getY() / Settings.SIZE_CASE);

        List<int[]> snakePositions = snake.getListPosition();

        for (int dx = 0; dx < 2; dx++) {
            for (int dy = 0; dy < 2; dy++) {
                int obsCaseX = casex + dx;
                int obsCaseY = casey + dy;

                // Check trùng rắn
                for (int[] pos : snakePositions) {
                    if (obsCaseX == pos[0] && obsCaseY == pos[1]) {
                        return false;
                    }
                }

                // Check trùng apple
                if (obsCaseX == appleCaseX && obsCaseY == appleCaseY) {
                    return false;
                }

                // Check boundaries
                if (obsCaseX >= Settings.W || obsCaseY >= Settings.H) {
                    return false;
                }
            }
        }

        return true;
    }

    /**
     * Remove a physical object from the game
     *
     * @param d, a physical object
     */
    public static void remove(Physical d) {
        toRemove.add(d);
        //to also remove from the screen
        Display.remove(d);
    }

    /**
     * Add a physical object into the game
     *
     * @param d
     */
    public static void add(Physical d) {
        toAdd.add(d);
        //to add into the screen
        Display.add(d);
    }

    /**
     * Add a physical object into the game at a specified index
     *
     * @param d
     * @param index
     */
    public static void add(Physical d, int index) {
        listComponents.add(index, d);
        Display.add(d);
    }

    /**
     * Switch the state of the menu to loose state
     */
    public static void beginLooseState() {
        showGameOverBox = true; // gọi bảng GameOver
        end = true;

    }

    /**
     * Generation of a new apple at a random position of the screen
     */
    public static void genereApple() {
        int casex, casey;
        boolean validPosition;

        do {
            casex = (int) (Settings.W * Math.random());
            casey = (int) (((Settings.H - 1) * Math.random())) + 1;
            validPosition = true;

            // Check trùng obstacle hoặc apple khác
            for (Physical p : listComponents) {
                int px = (int) (p.getX() / Settings.SIZE_CASE);
                int py = (int) (p.getY() / Settings.SIZE_CASE);

                // Obstacle: chiếm 2x2 ô
                if (p instanceof Obstacle) {
                    for (int dx = 0; dx < 2; dx++) {
                        for (int dy = 0; dy < 2; dy++) {
                            if (casex == px + dx && casey == py + dy) {
                                validPosition = false;
                                break;
                            }
                        }
                        if (!validPosition) {
                            break;
                        }
                    }
                }

                // Apple: không trùng apple khác
                if (p instanceof Apple) {
                    if (casex == px && casey == py) {
                        validPosition = false;
                        break;
                    }
                }
            }

            // Check trùng với rắn
            if (validPosition && snake != null) {
                List<int[]> snakePositions = snake.getListPosition();
                for (int[] pos : snakePositions) {
                    if (casex == pos[0] && casey == pos[1]) {
                        validPosition = false;
                        break;
                    }
                }
            }

        } while (!validPosition);

        // Dùng luôn casex, casey sau khi kiểm tra
        int x = casex;
        int y = casey;

        double r = Math.random();
        Apple.Type type;
        if (r < 0.75) {
            type = Apple.Type.NORMAL;
        } else if (r < 0.85) {
            type = Apple.Type.SPEED_UP;
        } else if (r < 0.95) {
            type = Apple.Type.SLOW_DOWN;
        } else {
            type = Apple.Type.GOLDEN;
        }

        Apple newApple = new Apple(x, y, type);
        add(newApple);
    }

    /**
     * Return the list of the physical objects of the game
     *
     * @return A List<Physical> object
     */
    public static List<Physical> getListePhysical() {
        return listComponents;
    }

    /**
     * Return the controller of the game
     *
     * @return A Controller object
     */
    public static Controller getController() {
        return ctrl;
    }

    public static void applySpeedEffect(boolean faster) {
        long currentTime = System.currentTimeMillis();
        long duration = 5000;
        if (!isSpeedChanged || (isSpeedChanged && ((faster && snake.getSpeed() > baseSpeed) || (!faster && snake.getSpeed() < baseSpeed)))) {
            speedEffectEndTime = Math.max(speedEffectEndTime, currentTime) + duration;

            if (!isSpeedChanged) {

                double multiplier = faster ? 1.4 : 0.7;
                long newSpeed = Math.max(1, Math.round(baseSpeed * multiplier));
                snake.setSpeed(newSpeed);
            }
            if (speedTimer != null && speedTimer.isAlive()) {
                return; // đã có thread đang đếm ngược
            }

            speedTimer = new Thread(() -> {
                while (true) {
                    try {
                        Thread.sleep(500); // kiểm tra mỗi 0.5s
                        if (System.currentTimeMillis() >= speedEffectEndTime) {
                            snake.setSpeed(baseSpeed);
                            isSpeedChanged = false;
                            break;
                        }
                    } catch (InterruptedException e) {
                        break; // bị ngắt thì dừng luôn
                    }
                }
            });
            speedTimer.start();
        }

    }

}
