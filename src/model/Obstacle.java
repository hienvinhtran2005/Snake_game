package model;

import java.util.List;
import resources.Settings;

/**
 * Class representing an obstacle in the game that causes the snake to die upon collision.
 */
public class Obstacle extends Physical {

    /**
     * Constructor
     * @param _casex number of the case on which the obstacle is located (x-axis)
     * @param _casey number of the case on which the obstacle is located (y-axis)
     */
    public Obstacle(double _casex, double _casey) {
        super(_casex * Settings.SIZE_CASE, _casey * Settings.SIZE_CASE);
        width = Settings.OBSTACLE_SIZE;
        height = Settings.OBSTACLE_SIZE;
    }

    

    /**
     * Handle collision with the snake, triggering game over.
     */
    @Override
    public int actionCollisionPerso(int arg) {
        Game.snake.loose();
        return 0;
    }

    /**
     * No collision calculations needed for obstacles (static objects).
     */
    @Override
    public void calculCollision(List<Physical> objects) {
        // Static obstacle, no collision calculations needed
    }
}