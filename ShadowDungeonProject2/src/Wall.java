import bagel.Image;
import bagel.util.Point;
import java.util.ArrayList;

/**
 * Obstacle that blocks the player from moving through it
 */
public class Wall extends Obstacles {
    public Wall(Point position) {
        super(position, new Image("res/wall.png"));
    }

    /**
     * Update walls
     * @param player Player: main player
     * @param bullets ArrayList<Bullet>: bullets in game
     * @param fireballs ArrayList<Fireballs>: fireballs in game
     */
    @Override
    public void update(Player player, ArrayList<Bullet> bullets, ArrayList<Fireball> fireballs) {
        super.update(player, bullets, fireballs);
        setActive(true);
    }
}