import bagel.Image;
import bagel.Window;
import bagel.util.Point;
import bagel.util.Rectangle;

import java.util.ArrayList;
/**
 * Enemy that gets removed when the player overlaps with it
 */
public class KeyBulletKin extends Enemy {
    private final double MOVING_SPEED = Double.parseDouble(ShadowDungeon.getGameProps().getProperty("keyBulletKinSpeed"));
    private ArrayList<Point> routes = new ArrayList<>();
    private final Image keyImage = new Image("res/key.png");
    private Point nextPosition;
    private boolean keyActive = true;
    private int currentRouteIndex = 0;

    /**
     * Constructor
     * @param routes: array list of Point representing enemy's path
     */
    public KeyBulletKin(ArrayList<Point> routes) {
        super(routes.get(0), new Image("res/key_bullet_kin.png"),
                Double.parseDouble(ShadowDungeon.getGameProps().getProperty("keyBulletKinHealth")), 0);
        this.routes = routes;
        this.nextPosition = routes.get(1);
    }

    /**
     * update key bullet tin with player and bullets
     * @param player Player
     * @param bullets ArrayList with bullets
     */
    @Override
    public void update(Player player, ArrayList<Bullet> bullets){
        super.update(player, bullets);

        if (!isDead()) {
            move();
        }
        if (isDead() && keyActive && keyCollidedWith(player) ) {
            keyActive = false;
            player.collectKey();
        }
    }

    /**
     * Render key bullet kin
     */
    @Override
    public void draw(){
        if (isDead() && keyActive) {
            keyImage.draw(getPosition().x, getPosition().y);
        } else if (isActive() && !isDead()) {
            getImage().draw(getPosition().x, getPosition().y);
        }
    }

    /**
     * Check collision with player
     * @param player: Player to get player's position and image
     * @return boolean
     */
    public boolean keyCollidedWith(Player player) {
        return keyImage.getBoundingBoxAt(getPosition()).intersects(player.getCurrImage().getBoundingBoxAt(player.getPosition()));
    }

    /**
     * Move key bullet kin in its route
     */
    public void move() {
        double currentX = getPosition().x;
        double currentY = getPosition().y;

        if (Math.abs(currentX - nextPosition.x) < MOVING_SPEED &&
                Math.abs(currentY - nextPosition.y) < MOVING_SPEED) {
            // Move to next route point
            currentRouteIndex = (currentRouteIndex + 1) % routes.size();
            nextPosition = routes.get(currentRouteIndex);
        }

        double deltaX = nextPosition.x - currentX;
        double deltaY = nextPosition.y - currentY;

        // Calculate distance
        double distance = getPosition().distanceTo(nextPosition);

        // Calculate direction
        double directionX = deltaX / distance;
        double directionY = deltaY / distance;

        if (isActive()) {
            currentX += directionX * MOVING_SPEED;
            currentY += directionY * MOVING_SPEED;
        }

        Rectangle rect = getImage().getBoundingBoxAt(new Point(currentX, currentY));
        Point topLeft = rect.topLeft();
        Point bottomRight = rect.bottomRight();
        if (topLeft.x >= 0 && bottomRight.x <= Window.getWidth() && topLeft.y >= 0 && bottomRight.y <= Window.getHeight()) {
            setPosition(new Point(currentX, currentY));
        }
    }
}
