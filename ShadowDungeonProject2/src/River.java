import bagel.Image;
import bagel.util.Point;

/**
 * Hazard that applies damage for as long as the player is on it
 */
public class River{
    private final Point position;
    private final Image image;
    private final double damagePerFrame;

    /**
     * Constructor
     * @param position Point: river's position
     */
    public River(Point position) {
        this.position = position;
        this.image = new Image("res/river.png");
        damagePerFrame = Double.parseDouble(ShadowDungeon.getGameProps().getProperty("riverDamagePerFrame"));
    }

    /**
     * Update river's damage on player
     * @param player Player: game's player
     */
    public void update(Player player) {
        if (hasCollidedWith(player) && player.getState().equals("robot")) {
            player.receiveDamage(damagePerFrame);
        }
    }

    /**
     * Render river to rooms
     */
    public void draw() {
        image.draw(position.x, position.y);
    }

    /**
     * Check collision with player
     * @param player Player: to get player's image and position
     * @return
     */
    public boolean hasCollidedWith(Player player) {
        return image.getBoundingBoxAt(position).intersects(player.getCurrImage().getBoundingBoxAt(player.getPosition()));
    }
}
