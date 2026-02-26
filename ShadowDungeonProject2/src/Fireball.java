import bagel.*;
import bagel.util.Point;
import bagel.util.Rectangle;

public class Fireball {
    private final Image image;
    private final int FIREBALL_SPEED = 2;
    private boolean active = false;
    private Point position;
    private final int DAMAGE = 40;
    private final Point direction;

    /**
     * Constructor
     * @param position Point fireball initial position
     * @param target Point target's position
     */
    public Fireball (Point position, Point target) {
        this.image = new Image("res/fireball.png");
        active = true;
        this.position = position;

        double deltaX = target.x - position.x;
        double deltaY = target.y - position.y;
        double distance = Math.sqrt(deltaX * deltaX + deltaY * deltaY);

        if (distance > 0) {
            this.direction = new Point(deltaX / distance, deltaY / distance);
        } else {
            this.direction = new Point(0, 0);
        }
    }

    /**
     * Update fireball
     * @param player Player update fireball with player's coordinate
     */
    public void update(Player player) {
        double currentX = position.x;
        double currentY = position.y;

        if (active) {
            currentX += direction.x * FIREBALL_SPEED;
            currentY += direction.y * FIREBALL_SPEED;
        }

        Rectangle rect = image.getBoundingBoxAt(new Point(currentX, currentY));
        Point topLeft = rect.topLeft();
        Point bottomRight = rect.bottomRight();
        if (topLeft.x >= 0 && bottomRight.x <= Window.getWidth() && topLeft.y >= 0 && bottomRight.y <= Window.getHeight()) {
            move(currentX, currentY);
        } else {
            setActive(false);
        }

        if (isActive() && hasCollide(player)) {
            player.receiveDamage(DAMAGE);
            setActive(false);
        }
    }

    /**
     * Check collision
     * @param player Player to get player's image and position
     * @return boolean
     */
    public boolean hasCollide(Player player) {
        return image.getBoundingBoxAt(position).intersects(player.getCurrImage().getBoundingBoxAt(player.getPosition()));
    }

    /**
     * Move fireball to new position
     * @param x coordinate of x
     * @param y coordinate of y
     */
    public void move(double x, double y) {
        position = new Point(x, y);
    }

    /**
     * Render fireball image
     */
    public void draw() {
        if (active) {
            image.draw(position.x, position.y);
        }
    }

    /**
     * Set active state for fireball
     * @param active boolean active state
     */
    public void setActive(boolean active) {
        this.active = active;
    }

    /**
     * Check if active
     * @return boolean active state
     */
    public boolean isActive() {return active;}

    /**
     * Returns fireball image
     * @return Image fireball
     */
    public Image getCurrImage(){
        return this.image;
    }

    /**
     * Returns position of fireball
     * @return Point position
     */
    public Point getPosition() {
        return position;
    }
}
