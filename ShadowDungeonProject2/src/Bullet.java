import bagel.*;
import bagel.util.Point;
import bagel.util.Rectangle;

/**
 * Bullet class shot by player, interact with enemies and obstacles
 */
public class Bullet {
    private final Image image;
    private final double BULLET_SPEED = 4;
    private boolean active = false;
    private Point position;
    private final Point direction;
    private double damage = 30;

    /**
     * Constructor
     * @param position coordinate of bullet
     * @param target coordinate of target
     */
    public Bullet(Point position, Point target) {
        this.image = new Image("res/bullet.png");
        active = true;
        this.position = position;

        double deltaX = target.x - position.x;
        double deltaY = target.y - position.y;
        double distance = position.distanceTo(target);

        if (distance > 0) {
            // Normalized direction
            this.direction = new Point(deltaX / distance, deltaY / distance);
        } else {
            this.direction = new Point(0, 0);
        }
    }

    /**
     * Update bullet method
     */
    public void update(){
        double currentX = position.x;
        double currentY = position.y;

        if (active) {
            currentX += direction.x * BULLET_SPEED;
            currentY += direction.y * BULLET_SPEED;
        }

        Rectangle rect = image.getBoundingBoxAt(new Point(currentX, currentY));
        Point topLeft = rect.topLeft();
        Point bottomRight = rect.bottomRight();
        if (topLeft.x >= 0 && bottomRight.x <= Window.getWidth() && topLeft.y >= 0 && bottomRight.y <= Window.getHeight()) {
            move(currentX, currentY);
        } else {
            setActive(false);
        }
    }

    /**
     * Render bullet method
     */
    public void draw() {
        if (active) {
            image.draw(position.x, position.y);
        }
    }

    /**
     * Move bullet to new position
     * @param x x coordinate of new position
     * @param y y coordinate of new position
     */
    public void move(double x, double y) {
        position = new Point(x, y);
    }

    /**
     * Set active status
     * @param active boolean indicating active status
     */
    public void setActive(boolean active) {
        this.active = active;
    }

    /**
     * Check if a bullet is active
     * @return boolean for active bullet
     */
    public boolean isActive() {return active;}

    /**
     * Returns bullet's image
     * @return Image bullet image
     */
    public Image getCurrImage(){
        return this.image;
    }

    /**
     * Returns position of bullet
     * @return Point This returns bullet's position
     */
    public Point getPosition() {
        return position;
    }

    /**
     * Returns this bullet's damage
     * @return double This returns bullet damage
     */
    public double getBulletDamage() {return this.damage;}

    /**
     * Set bullet's damage to a number
     * @param bulletDamage assigned damage for bullet
     */
    public void setBulletDamage(double bulletDamage) {this.damage = bulletDamage;}

}
