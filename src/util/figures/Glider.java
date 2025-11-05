package util.figures;

import java.awt.Point;
import java.util.ArrayList;
import java.util.List;

/**
 * Class that represents a glider figure.
 */
public class Glider extends Figure {
    /**
     * List of points that represent the coordinates of the glider.
     */
    private static List<Point> pointsCoords = new ArrayList<>();

    static {
        pointsCoords.add(new Point(-2, 1));
        pointsCoords.add(new Point(0, 1));
        pointsCoords.add(new Point(-1, 2));
        pointsCoords.add(new Point(0, 2));
    }

    /**
     * Constructor that creates a new glider.
     */
    public Glider() {
        super(pointsCoords);
    }
}
