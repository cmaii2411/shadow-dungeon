import bagel.*;
import bagel.util.Point;
import java.util.ArrayList;

/**
 * Bullet Kin class, subclass of Enemy, shoot fireball and interact with player
 */
public class BulletKin extends Enemy {
    private final double shootFrequency;
    private double frameSinceLastShot = 0;

    /**
     * Constructor
     * @param position Point coordinate of bulletkin
     */
    public BulletKin(Point position) {
        super(position, new Image("res/bullet_kin.png"),
                Double.parseDouble(ShadowDungeon.getGameProps().getProperty("bulletKinHealth")),
                Double.parseDouble(ShadowDungeon.getGameProps().getProperty("bulletKinCoin")));

        this.shootFrequency = Double.parseDouble(ShadowDungeon.getGameProps().getProperty("bulletKinShootFrequency"));
    }

    /**
     * update bullet kins to player and bullets
     * @param player Player main player
     * @param bullets ArrayList of bullets in the room
     */
    @Override
    public void update(Player player, ArrayList<Bullet> bullets) {
        super.update(player, bullets);
        frameSinceLastShot += 1;

        if (frameSinceLastShot >= shootFrequency && isActive()) {
            shoot(player.getPosition());
            frameSinceLastShot = 0;  // Reset counter
        }
    }
}
