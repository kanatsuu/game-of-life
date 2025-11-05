package util.figures;

import java.awt.Point;
import java.util.List;
import java.util.Random;

import gui.GridView;
import model.Grid;
import util.AbstractListenableModel;

/**
 * Abstract class for figures that can be drawn on a grid.
 */
public abstract class Figure extends AbstractListenableModel {
    private List<Point> pointsCoords;

    /**
     * Constructor that creates a new figure with the given points.
     * @param pointsCoords the points that make up the figure
     */
    public Figure(List<Point> pointsCoords) {
        this.pointsCoords = pointsCoords;
    }

    /**
     * Draws the figure on the given grid.
     * @param grid the grid to draw the figure on
     * @param gridView the view to update after drawing the figure
     */
    public void drawFigures(Grid grid, GridView gridView) {
        Random random = new Random();
        int abs = random.nextInt(grid.getNumCols());
        int ord = random.nextInt(grid.getNumRows());
        Point startingPoint = new Point(abs, ord);
        grid.getCell(startingPoint.x, startingPoint.y).setAlive(true);
        for (Point point : this.pointsCoords) {
            int x = point.x += startingPoint.x;
            int y = point.y += startingPoint.y;
            grid.getCell(x, y).setAlive(true);
        }
        this.fireChange();
    }
}
