package tests;

public class launchingTest {
    public static void main(String[] args) {
        boolean ok = true;
        CellTests cellTests = new CellTests();
        GridTests gridTests = new GridTests();
        System.out.println("Lancement du test...");

        // CellTests
        ok = ok & cellTests.classTest();
        ok = ok & cellTests.getPosXTest();
        ok = ok & cellTests.getPosYTest();
        ok = ok & cellTests.isAliveTest();
        ok = ok & cellTests.setAliveTest();

        System.out.println();

        // GridTests
        ok = ok & gridTests.classTest();
        ok = ok & gridTests.getNumColsTest();
        ok = ok & gridTests.getNumRowsTest();
        ok = ok & gridTests.cellsGridInstanceTest();
        ok = ok & gridTests.getCellsGridTest();
        ok = ok & gridTests.getCellTest();
        ok = ok & gridTests.setAliveTest();
        ok = ok & gridTests.getAliveNeighborsCountTest();
        ok = ok & gridTests.clearGridTest();
        ok = ok & gridTests.isValidPositionTest();

        System.out.println(ok ? "Les tests sont terminés avec succès !" : "Au moins un test a échoué !");
    }
}
