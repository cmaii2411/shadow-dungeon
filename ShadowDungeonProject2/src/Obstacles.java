import bagel.*;
import bagel.util.Point;
import java.util.ArrayList;

/**
 * Obstacles class, abstract of Wall, Table and Basket
 */
public abstract class Obstacles {
    private final Point position;
    private final Image image;
    private boolean active = true;

    /**
     * Constructor
     * @param position Point: obstacle's coordinate
     * @param image Image: obstacle image
     */
    public Obstacles(Point position, Image image) {
        this.position = position;
        this.image = image;
    }

    /**
     * update obstacles
     * @param player Player: main player
     * @param bullets ArrayList<Bullet>: bullets in game
     * @param fireballs ArrayList<Fireballs>: fireballs in game
     */
    public void update(Player player, ArrayList<Bullet> bullets, ArrayList<Fireball> fireballs) {
        if (hasCollidedWith(player) && active) {
            // set the player to its position prior to attempting to move through this wall
            player.move(player.getPrevPosition().x, player.getPrevPosition().y);
        }

        for (Bullet bullet : bullets) {
            if (bullet.isActive() && hasCollidedWith(bullet) && active) {
                bullet.setActive(false);
                setActive(false);
            }
        }

        for (Fireball fireball : fireballs) {
            if (fireball.isActive() && hasCollidedWith(fireball)  && active) {
                fireball.setActive(false);
            }
        }
    }

    /**
     * render image
     */
    public void draw() {
        image.draw(position.x, position.y);
    }

    /**
     * Check collision player
     * @param player Player: game's player
     * @return boolean
     */
    public boolean hasCollidedWith(Player player) {
        return image.getBoundingBoxAt(position).intersects(player.getCurrImage().getBoundingBoxAt(player.getPosition()));
    }

    /**
     * Check collision with bullets
     * @param bullet Bullet: to get bullet image and position
     * @return boolean
     */
    public boolean hasCollidedWith(Bullet bullet) {
        return image.getBoundingBoxAt(position).intersects(bullet.getCurrImage().getBoundingBoxAt(bullet.getPosition()));
    }

    /**
     * Check collision with fireballs
     * @param fireball Fireball: to get fireball
     * @return boolean
     */
    public boolean hasCollidedWith(Fireball fireball) {
        return image.getBoundingBoxAt(position).intersects(fireball.getCurrImage().getBoundingBoxAt(fireball.getPosition()));
    }

    /**
     * Set obstacle active
     * @param active boolean
     */
    public void setActive(boolean active) {
        this.active = active;
    }

    /**
     * Check if obstacle is active
     * @return boolean
     */
    public boolean isActive() {return active;}
}
