package model;

import util.AbstractListenableModel;

/**
 * Cell class represents a cell in the grid of the game of life.
 * A cell can be either alive or dead.
 * A cell can be observed by other classes.
 */
public class Cell extends AbstractListenableModel {
    /**
     * The state of the cell.
     */
    private boolean alive;

    /**
     * The x position of the cell.
     */
    private int posX;

    /**
     * The y position of the cell.
     */
    private int posY;

    /**
     * Constructor for a cell.
     * @param posX The x position of the cell.
     * @param posY The y position of the cell.
     */
    public Cell(int posX, int posY) {
        this.alive = false;
        this.posX = posX;
        this.posY = posY;
    }

    /**
     * Get the x position of the cell.
     * @return The x position of the cell.
     */
    public int getPosX() {
        return this.posX;
    }

    /**
     * Get the y position of the cell.
     * @return The y position of the cell.
     */
    public int getPosY() {
        return this.posY;
    }

    /**
     * Get the state of the cell.
     * @return The state of the cell.
     */
    public boolean isAlive() {
        return this.alive;
    }

    /**
     * Set the state of the cell.
     * @param alive The state of the cell.
     */
    public void setAlive(boolean alive) {
        this.alive = alive;
        this.fireChange();
    }
}
