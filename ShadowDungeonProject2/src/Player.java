import bagel.*;
import bagel.util.Point;
import bagel.util.Rectangle;

import java.util.ArrayList;

/**
 * Player character that can move around and between rooms, defeat enemies, collect coins
 */
public class Player implements Shootable {
    private Point prevPosition;
    private Point position;
    private Image currImage;
    private double health;
    private double speed;
    private double coins = 0;
    private boolean faceLeft = false;
    private double keyNumber = 0;
    private int weaponLevel = 0;
    private String state = "original";
    private ArrayList<Bullet>  bullets;

    private final Image PLAYER_RIGHT =  new Image("res/player_right.png");
    private final Image PLAYER_LEFT =  new Image("res/player_left.png");
    private final Image ROBOT_RIGHT =  new Image("res/robot_right.png");
    private final Image ROBOT_LEFT =  new Image("res/robot_left.png");
    private final Image MARINE_RIGHT =  new Image("res/marine_right.png");
    private final Image MARINE_LEFT =  new Image("res/marine_left.png");

    private Image rightImage;
    private Image leftImage;

    /**
     * Constructor
     * @param position Point: start position of player
     */
    public Player(Point position) {
        this.position = position;
        this.state = "original";
        this.speed = Double.parseDouble(ShadowDungeon.getGameProps().getProperty("movingSpeed"));
        this.health = Double.parseDouble(ShadowDungeon.getGameProps().getProperty("initialHealth"));
        this.currImage = PLAYER_RIGHT;
        this.bullets = new ArrayList<>();
    }

    /**
     * update player according to input
     * @param input Input
     */
    public void update(Input input) {
        // check movement keys and mouse cursor
        double currX = position.x;
        double currY = position.y;

        if (input.isDown(Keys.A)) {
            currX -= speed;
        }
        if (input.isDown(Keys.D)) {
            currX += speed;
        }
        if (input.isDown(Keys.W)) {
            currY -= speed;
        }
        if (input.isDown(Keys.S)) {
            currY += speed;
        }

        faceLeft = input.getMouseX() < currX;

        // update the player position accordingly and ensure it can't move past the game window
        Rectangle rect = currImage.getBoundingBoxAt(new Point(currX, currY));
        Point topLeft = rect.topLeft();
        Point bottomRight = rect.bottomRight();
        if (topLeft.x >= 0 && bottomRight.x <= Window.getWidth() && topLeft.y >= 0 && bottomRight.y <= Window.getHeight()) {
            move(currX, currY);
        }

        if (!state.equals("original") && input.wasPressed(MouseButtons.LEFT)) {
            Point target = input.getMousePosition();
            shoot(target);
        }

        // update bullet's damage based on Weapon Level
        for (Bullet bullet : bullets) {
            switch (weaponLevel) {
                case 0:
                    bullet.setBulletDamage(30);
                    break;
                case 1:
                    bullet.setBulletDamage(50);
                    break;
                case 2:
                    bullet.setBulletDamage(100);
            }
            bullet.update();
            bullet.draw();
        }
    }

    /**
     * Shoot bullet to target
     * @param target point: coordinate of target
     */
    public void shoot(Point target) {
        Bullet newBullet = new Bullet(position, target);
        bullets.add(newBullet);
    }

    /**
     * Move player to new position
     * @param x
     * @param y
     */
    public void move(double x, double y) {
        prevPosition = position;
        position = new Point(x, y);
    }

    /**
     * Render player according to state
     */
    public void draw() {
        if (state.equals("original")) {
            leftImage = PLAYER_LEFT;
            rightImage = PLAYER_RIGHT;
        }
        if (state.equals("robot")) {
            leftImage = ROBOT_LEFT;
            rightImage = ROBOT_RIGHT;
        }

        if (state.equals("marine")) {
            leftImage = MARINE_LEFT;
            rightImage = MARINE_RIGHT;
        }

        currImage = faceLeft ? leftImage : rightImage;
        currImage.draw(position.x, position.y);
        UserInterface.drawStats(health, coins,  keyNumber, weaponLevel);
    }

    /**
     * Increase player's coin by coins
     * @param coins: double, coins earned
     */
    public void earnCoins(double coins) {
        this.coins += coins;
    }

    /**
     * Decrease player's health
     * @param damage: double, damage received
     */
    public void receiveDamage(double damage) {
        health -= damage;
        if (health <= 0) {
            ShadowDungeon.changeToGameOverRoom();
        }
    }

    /**
     * Returns position
     * @return Point
     */
    public Point getPosition() { return position; }
    public Image getCurrImage() {
        return currImage;
    }

    /**
     * Returns previous position
     * @return Point coordinate of previous
     */
    public Point getPrevPosition() { return prevPosition; }

    /**
     * Set player state
     * @param state String state
     */
    public void setState(String state) { this.state = state; }

    /**
     * Increase number of keys as collecting
     */
    public void collectKey() {this.keyNumber = keyNumber + 1;}

    /**
     * Returns number of key player has
     * @return double: total key
     */
    public double getKey() {return keyNumber;}

    /**
     * Returns bullets shot by player
     * @return ArrayList of bullets
     */
    public ArrayList<Bullet> getBullets() {
        return bullets;
    }

    /**
     * Returns state of player
     * @return String: robot, marine or original
     */
    public String getState() { return state; }

    /**
     * Use current key for treasure box
     */
    public void useKey() {this.keyNumber -= 1;}

    /**
     * upgrade weapon level
     */
    public void upgradeWeapon () {this.weaponLevel += 1;}

    /**
     * Returns number of coins
     * @return double coin number
     */
    public double getCoins() {return coins;}

    /**
     * Decrease coins when buying in store
     * @param coins double: amount deducted
     */
    public void spendCoins(double coins) {this.coins -= coins;}

    /**
     * Increase health
     * @param health double: amount health increased
     */
    public void earnHealth(double health) {this.health += health;}
}
