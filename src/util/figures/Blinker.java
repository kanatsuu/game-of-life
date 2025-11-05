package util.figures;

import java.awt.Point;
import java.util.ArrayList;
import java.util.List;

/**
 * Class that represents a blinker figure.
 */
public class Blinker extends Figure {
    /**
     * List of points that represent the coordinates of the blinker.
     */
    private static List<Point> pointsCoords = new ArrayList<>();

    static {
        pointsCoords.add(new Point(0, 1));
        pointsCoords.add(new Point(0, 2));
    }

    /**
     * Constructor that creates a new blinker.
     */
    public Blinker() {
        super(pointsCoords);
    }
}
