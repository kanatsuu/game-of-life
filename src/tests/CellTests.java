package tests;

import model.Cell;

public class CellTests {
    private Cell cell;
    private int errors = 0;
    private boolean ok;

    public CellTests() {
        this.cell = new Cell(0, 4);
        this.ok = true;
    }

    public boolean classTest() {
        System.out.println("\tLancement de getPosXTest");
        try {
            assert (this.cell instanceof Cell);
            System.out.println("Success !");
        } catch (AssertionError e) {
            errors++;
            System.err.println("getPosXTest a échoué : " + e.getMessage());
        }

        this.ok = errors == 0 ? true : false;
        return this.ok;
    }

    public boolean getPosXTest() {
        System.out.println("\tLancement de getPosXTest");
        try {
            assert this.cell.getPosX() == 0;
            System.out.println("Success !");
        } catch (AssertionError e) {
            errors++;
            System.err.println("getPosXTest a échoué : " + e.getMessage());
        }

        try {
            assert !(this.cell.getPosX() == 4);
            System.out.println("Success !");
        } catch (AssertionError e) {
            errors++;
            System.err.println("getPosXTest a échoué : " + e.getMessage());
        }

        this.ok = errors == 0 ? true : false;
        return this.ok;
    }

    public boolean getPosYTest() {
        System.out.println("\tLancement de getPosYTest");
        try {
            assert this.cell.getPosY() == 4;
            System.out.println("Success !");
        } catch (AssertionError e) {
            errors++;
            System.err.println("getPosYTest a échoué : " + e.getMessage());
        }

        try {
            assert !(this.cell.getPosY() == 1);
            System.out.println("Success !");
        } catch (AssertionError e) {
            errors++;
            System.err.println("getPosYTest a échoué : " + e.getMessage());
        }

        this.ok = errors == 0 ? true : false;
        return this.ok;
    }

    public boolean isAliveTest() {
        System.out.println("\tLancement de isAliveTest");
        try {
            assert !this.cell.isAlive();
            System.out.println("Success !");
        } catch (AssertionError e) {
            errors++;
            System.err.println("isAliveTest a échoué : " + e.getMessage());
        }

        this.ok = errors == 0 ? true : false;
        return this.ok;
    }

    public boolean setAliveTest() {
        System.out.println("\tLancement de setAliveTest");
        this.cell.setAlive(true);
        try {
            assert this.cell.isAlive();
            System.out.println("Success !");
        } catch (AssertionError e) {
            errors++;
            System.err.println("setAliveTest a échoué : " + e.getMessage());
        }

        this.ok = errors == 0 ? true : false;
        return this.ok;
    }
}
