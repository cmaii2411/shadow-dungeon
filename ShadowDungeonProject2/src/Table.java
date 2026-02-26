import bagel.Image;
import bagel.util.Point;

/**
 * Table, a subclass of Obstacle,
 */
public class Table extends Obstacles {
    public Table(Point position) {
        super(position, new Image("res/table.png"));
    }

    /**
     * draw table
     */
    public void draw() {
        if (isActive()) {
            super.draw();
        }
    }
}
