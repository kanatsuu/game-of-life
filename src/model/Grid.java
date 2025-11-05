package model;

import util.AbstractListenableModel;
import util.ModelListener;

/**
 * Grid class represents the grid of cells in the game of life.
 * It contains a 2D array of cells and provides methods to interact with the grid.
 * It also implements the ModelListener interface to listen to changes in the cells.
 */
public class Grid extends AbstractListenableModel implements ModelListener {
    /**
     * The probability of a dead cell becoming alive in the fillRandom method.
     */
    private static final double DEAD_TO_ALIVE_PROBABILITY = 0.2;

    /**
     * The 2D array of cells in the grid.
     */
    private Cell[][] cellsGrid;

    /**
     * The number of rows in the grid.
     */
    private int numRows;

    /**
     * The number of columns in the grid.
     */
    private int numCols;

    /**
     * The number of generations in the grid.
     */
    private long generationsCount = 0;

    /**
     * Constructor to create a grid with the given number of rows and columns.
     * @param numRows number of rows in the grid
     * @param numCols number of columns in the grid
     */
    public Grid(int numRows, int numCols) {
        this.numCols = numCols;
        this.numRows = numRows;
        this.cellsGrid = new Cell[numRows][numCols];
        fillcellsGrid();
    }

    /**
     * Fill the grid with cells.
     */
    public void fillcellsGrid() {
        for (int i = 0; i < this.numRows; i++) {
            for (int j = 0; j < this.numCols; j++) {
                Cell cell = new Cell(j, i);
                cell.addListener(this);
                this.cellsGrid[i][j] = cell;
            }
        }
    }

    /**
     * Get the number of columns in the grid.
     * @return number of columns in the grid
     */
    public int getNumCols() {
        return this.numCols;
    }

    /**
     * Get the number of rows in the grid.
     * @return number of rows in the grid
     */
    public int getNumRows() {
        return this.numRows;
    }

    /**
     * Get the number of generations in the grid.
     * @return number of generations in the grid
     */
    public long getGenerationsCount() {
        return this.generationsCount;
    }

    /**
     * Set the number of generations in the grid.
     * @param generationsCount number of generations in the grid
     */
    public void setGenerationsCount(long generationsCount) {
        this.generationsCount = generationsCount;
    }

    /**
     * Get the 2D array of cells in the grid.
     * @return 2D array of cells in the grid
     */
    public Cell[][] getCellsGrid() {
        return this.cellsGrid;
    }

    /**
     * Get the cell at the given row and column in the grid.
     * @param row row of the cell
     * @param col column of the cell
     * @return cell at the given row and column
     */
    public Cell getCell(int row, int col) {
        return this.cellsGrid[row][col];
    }

    /**
     * Set the cell at the given row and column in the grid.
     * @param row row of the cell
     * @param col column of the cell
     * @param alive state of the cell
     */
    public void setCell(int row, int col, boolean alive) {
        this.cellsGrid[row][col].setAlive(alive);
    }

    /**
     * Get the number of alive neighbors of the cell at the given row and column.
     * @param row row of the cell
     * @param col column of the cell
     * @return number of alive neighbors of the cell
     * @throws IllegalArgumentException if the position is invalid
     */
    public int getAliveNeighborsCount(int row, int col) throws IllegalArgumentException {
        int aliveNeighbours = 0;
        if (!isValidPosition(row, col)) {
            throw new IllegalArgumentException("Invalid position");
        }
        for (int i = row - 1; i <= row + 1; i++) {
            for (int j = col - 1; j <= col + 1; j++) {
                if (isValidPosition(i, j)) {
                    if (i != row || j != col) {
                        if (this.getCell(i, j).isAlive()) {
                            aliveNeighbours++;
                        }
                    }
                }
            }
        }
        return aliveNeighbours;
    }

    /**
     * Calculate the next generation of the grid based on the rules of the game of life.
     */
    public void nextGeneration() {
        boolean[][] nextState = new boolean[numRows][numCols];
        generationsCount++;
        for (int i = 0; i < numRows; i++) {
            for (int j = 0; j < numCols; j++) {
                Cell currentCell = getCell(i, j);
                int aliveNeighbors = getAliveNeighborsCount(i, j);
                if (currentCell.isAlive()) {
                    if (aliveNeighbors < 2 || aliveNeighbors > 3) {
                        nextState[i][j] = false;
                    } else {
                        nextState[i][j] = true;
                    }
                } else {
                    if (aliveNeighbors == 3) {
                        nextState[i][j] = true;
                    } else {
                        nextState[i][j] = false;
                    }
                }
            }
        }

        for (int i = 0; i < numRows; i++) {
            for (int j = 0; j < numCols; j++) {
                setCell(i, j, nextState[i][j]);
            }
        }
    }

    /**
     * Clear the grid by setting all cells to dead.
     */
    public void clearGrid() {
        for (Cell[] row : this.cellsGrid) {
            for (Cell cell : row) {
                cell.setAlive(false);
            }
        }
    }

    /**
     * Fill the grid with random alive and dead cells.
     */
    public void fillRandom() {
        for (Cell[] row : this.cellsGrid) {
            for (Cell cell : row) {
                if (!cell.isAlive()) {
                    cell.setAlive(Math.random() < Grid.DEAD_TO_ALIVE_PROBABILITY);
                }
            }
        }
    }

    /**
     * Handle the model update event.
     * @param source The source of the event.
     */
    @Override
    public void modelUpdated(Object source) {
        this.fireChange();
    }

    /**
     * Check if the given position is valid.
     * @param i row index
     * @param j column index
     * @return true if the position is valid, false otherwise
     */
    public boolean isValidPosition(int i, int j) {
        return i >= 0 && i < this.numRows && j >= 0 && j < this.numCols;
    }
}
