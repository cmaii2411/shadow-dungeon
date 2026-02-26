import bagel.*;
import bagel.util.Point;
import java.util.ArrayList;

/**
 * Ashen Bullet Kin, subclass of Enemy, implemented in BattleRooms
 */
public class AshenBulletKin extends Enemy {
    private final int shootFrequency = Integer.parseInt(ShadowDungeon.getGameProps().getProperty("ashenBulletKinShootFrequency"));;
    private int frameSinceLastShot = 0;

    /**
     * Constructor
     * @param position Point for setting coordinate of enemy
     */
    public AshenBulletKin(Point position) {
        super(position, new Image("res/ashen_bullet_kin.png"),
                Double.parseDouble(ShadowDungeon.getGameProps().getProperty("ashenBulletKinHealth")),
                Double.parseDouble(ShadowDungeon.getGameProps().getProperty("ashenBulletKinCoin")));
    }

    /**
     * This method is used to update Ashen Bullet Kin
     * @param player  Player the main player of the game
     * @param bullets an array list of all bullets in the room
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
