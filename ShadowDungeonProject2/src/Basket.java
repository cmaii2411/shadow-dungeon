import bagel.Image;
import bagel.util.Point;
import java.util.ArrayList;

/**
 * Basket class, awards coins when shot
 */
public class Basket extends Obstacles{
    private final int VALUE = 20;
    private boolean notEmpty = true;

    /**
     * Constructor
     * @param position position of basket in the room
     */
    public Basket(Point position) {
        super(position, new Image("res/basket.png"));
    }

    /**
     * Draw basket on the screen
     */
    public void draw() {
        if (isActive()) {
            super.draw();
        }
    }

    /**
     * Update method for basket everytime interacts with
     * @param player main player
     * @param bullets array list of bullets in room
     * @param fireballs array list of fireballs in room
     */
    @Override
    public void update(Player player, ArrayList<Bullet> bullets, ArrayList<Fireball> fireballs) {
        super.update(player, bullets, fireballs);
        if (!isActive() && notEmpty) {
            player.earnCoins(VALUE);
            notEmpty = false;
        }
    }
}
