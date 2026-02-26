import bagel.*;
import bagel.Image;

/**
 * Store appearing when game pausedh for user to upgrade weapons, buy health or restart game
 */
public class Store {
    private final Image image = new Image("res/store.png");
    private boolean activate = false;

    /**
     * Activate store
     * @param input Input
     * @return boolean: active store or not
     */
    public boolean storeActivate(Input input) {
        if (input.wasPressed(Keys.SPACE)) {
            activate = !activate;
        }
        return activate;
    };

    /**
     * Purchase things from store
     * @param input Input
     * @param player Player
     */
    public void storePurchase(Input input, Player player) {
        final double PURCHASE_PRICE = 50;

        if (input.wasPressed(Keys.L)) {
            if (player.getCoins() >= PURCHASE_PRICE) {
                player.spendCoins(PURCHASE_PRICE);
                player.upgradeWeapon();
            }
        }

        if (input.wasPressed(Keys.E)) {
            if (player.getCoins() >= PURCHASE_PRICE) {
                player.spendCoins(PURCHASE_PRICE);
                player.earnHealth(50);
            }
        }

        // Restart game (P key)
        if (input.wasPressed(Keys.P)) {
            ShadowDungeon.resetGameState(ShadowDungeon.getGameProps());
        }
    };

    /**
     * draw store
     */
    public void draw(){
        if (activate) {
            image.draw((Window.getWidth()) /2,
                    (Window.getHeight()) /2);
        }
    }

    /**
     * Check if store is activated or not
     * @return boolean
     */
    public boolean isActivate() {return activate;}

}
