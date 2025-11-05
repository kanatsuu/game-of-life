package gui;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.GridLayout;
import java.awt.Rectangle;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.JPanel;

import model.Cell;
import model.Grid;
import util.ModelListener;

/**
 * The GridView class represents the view of the grid in the game of life.
 * It is a JPanel that displays the grid of cells.
 * It listens to the model and updates itself when the model changes.
 */
public class GridView extends JPanel implements ModelListener {
    /**
     * The grid of cells.
     */
    private final Grid grid;

    /**
     * The size of each cell in the grid.
     */
    private final int cellSize;

    /**
     * The current row of the cursor.
     */
    private int currentRow = 0;

    /**
     * The current column of the cursor.
     */
    private int currentCol = 0;

    /**
     * Constructs a new GridView with the specified number of rows and columns.
     * @param rows the number of rows in the grid
     * @param cols the number of columns in the grid
     */
    public GridView(int rows, int cols) {
        super(new GridLayout(rows, cols));
        this.grid = new Grid(rows, cols);
        this.grid.addListener(this);
        this.cellSize = 10;

        int width = grid.getNumCols() * cellSize;
        int height = grid.getNumRows() * cellSize;
        setPreferredSize(new Dimension(width, height));

        addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                int col = e.getX() / cellSize;
                int row = e.getY() / cellSize;

                Cell cell = grid.getCell(row, col);
                cell.setAlive(!cell.isAlive());
            }
        });
    }

    /**
     * Sets the current position of the cursor.
     * @param row the row of the cursor
     * @param col the column of the cursor
     */
    public void setCurrentPosition(int row, int col) {
        currentRow = row;
        currentCol = col;
    }

    /**
     * Returns the grid of cells.
     * @return the grid of cells
     */
    public Grid getGrid() {
        return this.grid;
    }

    /**
     * Method called when the model is updated.
     * @param source the object that triggered the update
     */
    public void modelUpdated(Object source) {
        this.repaint();
    }

    /**
     * Paints the grid of cells.
     * @param g the graphics context
     */
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Cell[][] cellsGrid = grid.getCellsGrid();
        for (int i = 0; i < grid.getNumRows(); i++) {
            for (int j = 0; j < grid.getNumCols(); j++) {
                Cell cell = cellsGrid[i][j];
                if (cell.isAlive()) {
                    g.setColor(Color.BLACK);
                } else {
                    g.setColor(Color.WHITE);
                }
                g.fillRect(j * cellSize, i * cellSize, cellSize, cellSize);
                g.setColor(Color.LIGHT_GRAY);
                g.drawRect(j * cellSize, i * cellSize, cellSize, cellSize);
            }
        }
    }
}
