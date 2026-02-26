import bagel.Input;
import bagel.Keys;
import bagel.Image;
import bagel.util.Point;

import java.util.Map;
import java.util.Properties;

/**
 * Room where the game starts
 */
public class PrepRoom {
    private Player player;
    private Door door;
    private RestartArea restartArea;
    private Point marinePosition;
    private Point robotPosition;

    private boolean stopCurrentUpdateCall = false; // this determines whether to prematurely stop the update execution

    /**
     * Instantiate object from properties file
     * @param gameProperties game properties file
     */
    public void initEntities(Properties gameProperties) {
        // find the configuration of game objects for this room
        for (Map.Entry<Object, Object> entry: gameProperties.entrySet()) {
            String roomSuffix = String.format(".%s", ShadowDungeon.PREP_ROOM_NAME);
            if (entry.getKey().toString().contains(roomSuffix)) {
                String objectType = entry.getKey().toString().substring(0, entry.getKey().toString().length() - roomSuffix.length());
                String propertyValue = entry.getValue().toString();

                switch (objectType) {
                    case "door":
                        String[] coordinates = propertyValue.split(",");
                        door = new Door(IOUtils.parseCoords(propertyValue), coordinates[2]);
                        break;
                    case "restartarea":
                        restartArea = new RestartArea(IOUtils.parseCoords(propertyValue));
                        break;
                    default:
                }
            }

            if (entry.getKey().toString().equals("Robot")) {
                String propertyValue = entry.getValue().toString();
                robotPosition = new Point(IOUtils.parseCoords(propertyValue).x, IOUtils.parseCoords(propertyValue).y);
            }

            if (entry.getKey().toString().equals("Marine")) {
                String propertyValue = entry.getValue().toString();
                marinePosition = new Point(IOUtils.parseCoords(propertyValue).x, IOUtils.parseCoords(propertyValue).y);
            }
        }
    }

    /**
     * Update room to inputs
     * @param input Input
     */
    public void update(Input input) {
        UserInterface.drawStartMessages();

        Image robotImage = new Image("res/robot_sprite.png");
        robotImage.draw(robotPosition.x, robotPosition.y);

        Image marineImage = new Image("res/marine_sprite.png");
        marineImage.draw(marinePosition.x, marinePosition.y);

        // update and draw all game objects in this room
        door.update(player);
        door.draw();
        if (stopUpdatingEarlyIfNeeded()) {
            return;
        }

        restartArea.update(input, player);
        restartArea.draw();

        if (player != null) {
            player.update(input);
            player.draw();
        }

        // door unlock mechanism
        if (input.wasPressed(Keys.R) && !findDoor().isUnlocked()) {
            findDoor().unlock(false);
        }

        // choose character
        if (input.wasPressed(Keys.R)) {
            player.setState("robot");
        }
        if (input.wasPressed(Keys.M)) {
            player.setState("marine");
        }
    }

    /**
     * Check if need stop updating early
     * @return
     */
    private boolean stopUpdatingEarlyIfNeeded() {
        if (stopCurrentUpdateCall) {
            player = null;
            stopCurrentUpdateCall = false;
            return true;
        }
        return false;
    }

    /**
     * Set player
     * @param player Player
     */
    public void setPlayer(Player player) {
        this.player = player;
    }

    /**
     * Stop current update
     */
    public void stopCurrentUpdateCall() {
        stopCurrentUpdateCall = true;
    }

    /**
     * Returns door
     * @return Door
     */
    public Door findDoor() {
        return door;
    }

    /**
     * Returns door by destination
     * @return Door
     */
    public Door findDoorByDestination() {
        return door;
    }
}
