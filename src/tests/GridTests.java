package tests;

import model.Cell;
import model.Grid;

public class GridTests {
    private Grid grid;
    private int errors = 0;
    private boolean ok;

    public GridTests() {
        this.grid = new Grid(2, 2);
    }

    public boolean classTest() {
        System.out.println("\tLancement de getPosXTest");
        try {
            assert (this.grid instanceof Grid);
            System.out.println("Success !");
        } catch (AssertionError e) {
            errors++;
            System.err.println("getPosXTest a échoué : " + e.getMessage());
        }

        this.ok = errors == 0 ? true : false;
        return this.ok;
    }

    public boolean getNumColsTest() {
        System.out.println("\tLancement de getNumColsTest");
        try {
            assert this.grid.getNumCols() == 2; 
            System.out.println("Success !");
        } catch (AssertionError e) {
            errors++;
            System.err.println("getNumColsTest a échoué !");
        }

        try {
            assert !(this.grid.getNumCols() == 5);
            System.out.println("Success !");
        } catch (AssertionError e) {
            errors++;
            System.err.println("getNumColsTest a échoué !");
        }

        this.ok = errors == 0 ? true : false;
        return this.ok;
    }

    public boolean getNumRowsTest() {
        System.out.println("\tLancement de getNumRowsTest");
        try {
            assert this.grid.getNumCols() == 2; 
            System.out.println("Success !");
        } catch (AssertionError e) {
            errors++;
            System.err.println("getNumRowsTest a échoué !");
        }

        try {
            assert !(this.grid.getNumCols() == 5);
            System.out.println("Success !");
        } catch (AssertionError e) {
            errors++;
            System.err.println("getNumRowsTest a échoué !");
        }

        this.ok = errors == 0 ? true : false;
        return this.ok;
    }

    public boolean getCellsGridTest() {
        System.out.println("\tLancement de getCellsGridTest");
        try {
            assert this.grid.getCellsGrid().length == 2;
            System.out.println("Success !");
        } catch (AssertionError e) {
            errors++;
            System.err.println("getCellsGridTest a échoué !");
        }

        try {
            assert !(this.grid.getCellsGrid().length == 0);
            System.out.println("Success !");
        } catch (AssertionError e) {
            errors++;
            System.err.println("getCellsGridTest a échoué !");
        }

        this.ok = errors == 0 ? true : false;
        return this.ok;
    }

    public boolean cellsGridInstanceTest() {
        System.out.println("\tLancement de cellsGridInstanceTest");
        try {
            for (Cell[] row : this.grid.getCellsGrid()) {
                for (Cell cell : row) {
                    assert (cell instanceof Cell);
                }
            }
            System.out.println("Success !");
        } catch (AssertionError e) {
            errors++;
            System.err.println("cellsGridInstanceTest a échoué !");
        }
        this.ok = errors == 0 ? true : false;
        return this.ok;
    }

    public boolean getCellTest() {
        System.out.println("\tLancement de getCellTest");
        try {
            assert this.grid.getCell(0, 1) == this.grid.getCellsGrid()[0][1];
            System.out.println("Success !");
        } catch (AssertionError e) {
            errors++;
            System.err.println("getCellTest a échoué !");
        }

        this.ok = errors == 0 ? true : false;
        return this.ok;
    }

    public boolean setAliveTest() {
        System.out.println("\tLancement de setCellTest");
        this.grid.setCell(1, 1, true);
        try {
            assert this.grid.getCell(1, 1).isAlive();

            System.out.println("Success !");
        } catch (AssertionError e) {
            errors++;
            System.err.println("setCellTest a échoué !");
        }
        this.ok = errors == 0 ? true : false;
        return this.ok;
    }

    public boolean getAliveNeighborsCountTest() {
        System.out.println("\tLancement de getAliveNeighborsCountTest");
        this.grid.setCell(0, 1, true);
        this.grid.setCell(1, 0, true);
        this.grid.setCell(1, 1, false);
        try {
            assert this.grid.getAliveNeighborsCount(0, 0) == 2;
            System.out.println("Success !");
        } catch (AssertionError e) {
            errors++;
            System.err.println("getAliveNeighborsCountTest a échoué !");
        }

        try {
            assert !(this.grid.getAliveNeighborsCount(0, 0) == 3);
            System.out.println("Success !");
        } catch (AssertionError e) {
            errors++;
            System.err.println("getAliveNeighborsCountTest a échoué !");
        }

        try {
            this.grid.getAliveNeighborsCount(10, 5);
            errors++;
            System.err.println("getAliveNeighborsCountTest a échoué !");
        } catch (IllegalArgumentException e) {
            System.out.println("Success !");
        }
        this.ok = errors == 0 ? true : false;
        return this.ok;
    }

    public boolean clearGridTest() {
        System.out.println("\tLancement de clearGridTest");
        this.grid.clearGrid();
        try {
            for (Cell[] row : this.grid.getCellsGrid()) {
                for (Cell cell : row) {
                    assert !(cell.isAlive());
                }
            }
            System.out.println("Success !");
        } catch (AssertionError e) {
            errors++;
            System.err.println("clearGridTest a échoué !");
        }
        this.ok = errors == 0 ? true : false;
        return this.ok;
    }

    public boolean isValidPositionTest() {
        System.out.println("\tLancement de isValidPositionTest");
        this.grid.setCell(1, 1, true);
        try {
            assert this.grid.isValidPosition(0, 1);
            System.out.println("Success !");
        } catch (AssertionError e) {
            errors++;
            System.err.println("isValidPositionTest a échoué !");
        }

        try {
            assert !this.grid.isValidPosition(2, 3);
            System.out.println("Success !");
        } catch (AssertionError e) {
            errors++;
            System.err.println("isValidPositionTest a échoué !");
        }
        this.ok = errors == 0 ? true : false;
        return this.ok;
    }
}
