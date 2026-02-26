import bagel.*;
import bagel.util.Point;
import java.util.ArrayList;

/**
 * Enemy class, implement Shootable, abstract class of all enemies
 */
public abstract class Enemy implements Shootable {
    private double health;
    private double coin;
    private boolean active = false;
    private boolean dead = false;
    private Image image;
    private ArrayList<Fireball> fireballs;

    private Point position;
    private static final double DAMAGE = 0.2;

    /**
     * Constructor
     * @param position Point position of enemy
     * @param image Imaage enemy image
     * @param health double health stats
     * @param coin double coin value
     */
    public Enemy(Point position, Image image, double health, double coin) {
        this.position = position;
        this.image = image;
        this.health = health;
        this.coin = coin;
        fireballs = new ArrayList<>();
    }

    /**
     * Check collision with player
     * @param player Player get player image and position
     * @return boolean
     */
    public boolean hasCollidedWith(Player player) {
        return image.getBoundingBoxAt(position).intersects(player.getCurrImage().getBoundingBoxAt(player.getPosition()));
    }

    /**
     * Update enemy with game's player and bullets damage
     * @param player Player
     * @param bullets ArrayList with bullets
     */
    public void update(Player player, ArrayList<Bullet> bullets) {
        if (hasCollidedWith(player) && !dead) {
            player.receiveDamage(DAMAGE);
        }

        for (Bullet bullet : bullets) {
            if (hasCollidedWithBullet(bullet) && bullet.isActive()) {
                health -= bullet.getBulletDamage();
                // Enemy dies
                if (health <= 0) {
                    dead = true;
                    active = false;
                }
                if (!dead) {bullet.setActive(false);}
            }
        }

        if (isDead() && coin > 0) {
            //Player earns coin when kills enemies
            player.earnCoins(coin);
            if (player.getState().equals("robot")) {
                player.earnCoins(5);
            }
            coin = 0;
        }

        for (Fireball fireball : fireballs) {
            fireball.update(player);
            fireball.draw();
        }
    }

    /**
     * Enemy shoots fireball
     * @param player Player fireball's target
     */
    @Override
    public void shoot(Point player) {
        Fireball newBall = new Fireball(this.position, player);
        fireballs.add(newBall);
    }

    /**
     * Render enemies
     */
    public void draw() {
        if (active && !dead) {
            image.draw(position.x, position.y);
        }
    }

    /**
     * Check collision with bullet
     * @param bullet Bullet takes position and image
     * @return boolean
     */
    public boolean hasCollidedWithBullet(Bullet bullet) {
        return image.getBoundingBoxAt(position).intersects(bullet.getCurrImage().getBoundingBoxAt(bullet.getPosition()));
    }

    /**
     * Get health stats
     * @return double enemy's health
     */
    public double getHealth() { return health; }

    /**
     * Check if enemy is dead
     * @return boolean enemy is dead
     */
    public boolean isDead() {
        return dead;
    }

    /**
     * Check if enemy active
     * @return boolean active or not
     */
    public boolean isActive() {
        return active;
    }

    /**
     * Set enemy active
     * @param active boolean enemy's state
     */
    public void setActive(boolean active) {
        this.active = active;
    }

    /**
     * Get enemy position
     * @return Point the enemy's position
     */
    public Point getPosition() { return this.position; }

    /**
     * Set position to new position
     * @param newPosition Point is new position for enemy
     */
    public void setPosition(Point newPosition) {
        this.position = newPosition;
    }

    /**
     * Get image of enemy
     * @return Image enemy's image
     */
    public Image getImage() { return image; }

    /**
     * Get enemy's fireballs
     * @return ArrayList fireballs shoot by enemy
     */
    public ArrayList<Fireball> getFireballs() { return fireballs; }
}
