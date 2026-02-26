import bagel.Input;

import java.util.ArrayList;
import java.util.Map;
import java.util.Properties;

/**
 * Room with doors that are locked until the plaer defeats all enemies
 */
public class BattleRoom {
    private Player player;
    private Door primaryDoor;
    private Door secondaryDoor;
    private ArrayList<Enemy> enemies;
    private ArrayList<TreasureBox> treasureBoxes;
    private ArrayList<Obstacles> obstacles;
    private ArrayList<River> rivers;
    private ArrayList<Bullet> bullets;
    private ArrayList<Fireball> fireballs;
    private boolean stopCurrentUpdateCall = false; // this determines whether to prematurely stop the update execution
    private boolean isComplete = false;
    private final String nextRoomName;
    private final String roomName;
    private boolean gamePaused = false;
    private Store store;

    /**
     * Constructor
     * @param roomName name of room
     * @param nextRoomName next room name
     */
    public BattleRoom(String roomName, String nextRoomName) {
        obstacles = new ArrayList<>();
        rivers = new ArrayList<>();
        treasureBoxes = new ArrayList<>();
        enemies = new ArrayList<>();
        fireballs = new ArrayList<>();
        bullets = new ArrayList<>();
        this.roomName = roomName;
        this.nextRoomName = nextRoomName;
        store = new Store();
    }

    /**
     * Extract entities' information from Game Properties
     * @param gameProperties contains properties of game's objects
     */
    public void initEntities(Properties gameProperties) {
        // find the configuration of game objects for this room
        for (Map.Entry<Object, Object> entry: gameProperties.entrySet()) {
            String roomSuffix = String.format(".%s", roomName);

            if (entry.getKey().toString().contains(roomSuffix)) {
                String objectType = entry.getKey().toString()
                        .substring(0, entry.getKey().toString().length() - roomSuffix.length());
                String propertyValue = entry.getValue().toString();

                // ignore if the value is 0
                if (propertyValue.equals("0")) {
                    continue;
                }

                if (objectType.equals("keyBulletKin")) {
                    KeyBulletKin keyBulletKin = new KeyBulletKin(IOUtils.parseRoute(propertyValue));
                    enemies.add(keyBulletKin);
                }

                String[] coordinates;
                for (String coords: propertyValue.split(";")) {
                    switch (objectType) {
                        case "primarydoor":
                            coordinates = propertyValue.split(",");
                            primaryDoor = new Door(IOUtils.parseCoords(propertyValue), coordinates[2], this);
                            break;
                        case "secondarydoor":
                            coordinates = propertyValue.split(",");
                            secondaryDoor = new Door(IOUtils.parseCoords(propertyValue), coordinates[2], this);
                            break;
                        case "wall":
                            Wall wall = new Wall(IOUtils.parseCoords(coords));
                            obstacles.add(wall);
                            break;
                        case "basket":
                            Basket basket = new Basket(IOUtils.parseCoords(coords));
                            obstacles.add(basket);
                            break;
                        case "table":
                            Table table = new Table(IOUtils.parseCoords(coords));
                            obstacles.add(table);
                            break;
                        case "treasurebox":
                            TreasureBox treasureBox = new TreasureBox(IOUtils.parseCoords(coords),
                                    Double.parseDouble(coords.split(",")[2]));
                            treasureBoxes.add(treasureBox);
                            break;
                        case "river":
                            River river = new River(IOUtils.parseCoords(coords));
                            rivers.add(river);
                            break;
                        case "ashenBulletKin":
                            AshenBulletKin ashenBulletKin = new AshenBulletKin(IOUtils.parseCoords(coords));
                            enemies.add(ashenBulletKin);
                            break;
                        case "bulletKin":
                            BulletKin bulletKin = new BulletKin(IOUtils.parseCoords(coords));
                            enemies.add(bulletKin);
                            break;
                        default:
                    }
                }
            }
        }
    }

    /**
     * Update room every frame
     * @param input inputs from user
     */
    public void update(Input input) {
        // update and draw all active game objects in this room
        primaryDoor.update(player, bullets, fireballs);
        primaryDoor.draw();
        if (stopUpdatingEarlyIfNeeded()) {
            return;
        }

        secondaryDoor.update(player,  bullets, fireballs);
        secondaryDoor.draw();
        if (stopUpdatingEarlyIfNeeded()) {
            return;
        }

        // Check PAUSE game status, update objects if not PAUSED
        if (store.storeActivate(input)) {
            // Render store
            store.draw();
            store.storePurchase(input, player);
        } else {
            for (Enemy enemy : enemies) {
                ArrayList<Fireball> enemyFireBalls = enemy.getFireballs();
                fireballs.addAll(enemyFireBalls);
                enemy.update(player, bullets);
            }

            for (Obstacles obstacle: obstacles) {
                obstacle.update(player, bullets, fireballs);
            }

            for (River river: rivers) {
                river.update(player);
            }

            for (TreasureBox treasureBox: treasureBoxes) {
                if (treasureBox.isActive()) {
                    treasureBox.update(input, player);
                }
            }

            if (player != null) {
                player.update(input);
                bullets.addAll(player.getBullets());
            }
        }

        // Render all objects
        for (Obstacles obstacle: obstacles) {
            obstacle.draw();
        }

        for (River river: rivers) {
            river.draw();
        }

        for (Enemy enemy : enemies) {
            enemy.draw();
        }

        for (TreasureBox treasureBox: treasureBoxes) {
            if (treasureBox.isActive()) {
                treasureBox.draw();
            }
        }

        if (player != null) {
            player.draw();
        }

        if (store.isActivate()) {
            store.draw();
        }

        if (noMoreEnemies() && !isComplete()) {
            setComplete(true);
            unlockAllDoors();
        }
    }

    private boolean stopUpdatingEarlyIfNeeded() {
        if (stopCurrentUpdateCall) {
            player = null;
            stopCurrentUpdateCall = false;
            return true;
        }
        return false;
    }

    /**
     * Stop current Update
     */
    public void stopCurrentUpdateCall() {
        stopCurrentUpdateCall = true;
    }

    /**
     * Set the player
     * @param player player of game
     */
    public void setPlayer(Player player) {
        this.player = player;
    }

    /**
     * Find doors based on their next room
     * @param roomName next room's name
     * @return Door This returns door by destination
     */
    public Door findDoorByDestination(String roomName) {
        if (primaryDoor.toRoomName.equals(roomName)) {
            return primaryDoor;
        } else {
            return secondaryDoor;
        }
    }

    /**
     * Unlock all doors
     */
    private void unlockAllDoors() {
        primaryDoor.unlock(false);
        secondaryDoor.unlock(false);
    }

    /**
     * Check if the room is complete
     * @return boolean This returns if room is done or not
     */
    public boolean isComplete() {
        return isComplete;
    }

    /**
     * Set complete
     * @param complete the complete status
     */
    public void setComplete(boolean complete) {
        isComplete = complete;
    }

    /**
     * Activate enemies in room
     */
    public void activateEnemies() {
        for (Enemy enemy: enemies) {
            enemy.setActive(true);
        }
    }

    /**
     * Check whether all enemies die
     * @return boolean
     */
    public boolean noMoreEnemies() {
        for (Enemy enemy: enemies) {
            if (!enemy.isDead()) {
                return false;
            }
        }
        return true;
    }
}
