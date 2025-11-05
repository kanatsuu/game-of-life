package util.figures;

import java.awt.Point;
import java.util.ArrayList;
import java.util.List;

/**
 * Class that represents a glider gun figure.
 */
public class GliderGun extends Figure {
    /**
     * List of points that represent the coordinates of the glider gun.
     */
    private static List<Point> pointsCoords = new ArrayList<>();

    static {
        pointsCoords.add(new Point(-2, 1));
        pointsCoords.add(new Point(0, 1));
        pointsCoords.add(new Point(-12, 2));
        pointsCoords.add(new Point(-11, 2));
        pointsCoords.add(new Point(-4, 2));
        pointsCoords.add(new Point(-3, 2));
        pointsCoords.add(new Point(10, 2));
        pointsCoords.add(new Point(11, 2));
        pointsCoords.add(new Point(-13, 3));
        pointsCoords.add(new Point(-9, 3));
        pointsCoords.add(new Point(-4, 3));
        pointsCoords.add(new Point(-3, 3));
        pointsCoords.add(new Point(10, 3));
        pointsCoords.add(new Point(11, 3));
        pointsCoords.add(new Point(-24, 4));
        pointsCoords.add(new Point(-23, 4));
        pointsCoords.add(new Point(-14, 4));
        pointsCoords.add(new Point(-8, 4));
        pointsCoords.add(new Point(-4, 4));
        pointsCoords.add(new Point(-3, 4));
        pointsCoords.add(new Point(-24, 5));
        pointsCoords.add(new Point(-23, 5));
        pointsCoords.add(new Point(-14, 5));
        pointsCoords.add(new Point(-10, 5));
        pointsCoords.add(new Point(-8, 5));
        pointsCoords.add(new Point(-7, 5));
        pointsCoords.add(new Point(-2, 5));
        pointsCoords.add(new Point(0, 5));
        pointsCoords.add(new Point(-14, 6));
        pointsCoords.add(new Point(-8, 6));
        pointsCoords.add(new Point(0, 6));
        pointsCoords.add(new Point(-13, 7));
        pointsCoords.add(new Point(-9, 7));
        pointsCoords.add(new Point(-12, 8));
        pointsCoords.add(new Point(-11, 8));
    }

    /**
     * Constructor that creates a new glider gun.
     */
    public GliderGun() {
        super(pointsCoords);
    }
}
