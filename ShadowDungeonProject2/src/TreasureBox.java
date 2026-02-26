import bagel.Image;
import bagel.Input;
import bagel.Keys;
import bagel.util.Point;

/**
 * Chest that can be unlocked by the player to earn coins
 */
public class TreasureBox {
    private final Point position;
    private final Image image;
    private final double coinValue;
    private boolean active = true;

    /**
     * Constructor
     * @param position Point: coordinate of treasure box
     * @param coinValue double: COIN value
     */
    public TreasureBox(Point position, double coinValue) {
        this.position = position;
        this.coinValue = coinValue;
        this.image = new Image("res/treasure_box.png");
    }

    /**
     * update table
     * @param input Input
     * @param player Player
     */
    public void update(Input input, Player player) {
        if (hasCollidedWith(player) && input.wasPressed(Keys.K) && player.getKey() > 0) {
            player.earnCoins(coinValue);
            active = false;
            player.useKey();
        }
    }

    /**
     * Draw table
     */
    public void draw() {
        image.draw(position.x, position.y);
    }

    public boolean hasCollidedWith(Player player) {
        return image.getBoundingBoxAt(position).intersects(player.getCurrImage().getBoundingBoxAt(player.getPosition()));
    }

    /**
     * Check active
     * @return boolean
     */
    public boolean isActive() {
        return active;
    }
}