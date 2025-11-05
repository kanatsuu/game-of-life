import gui.GUI;

/**
 * Main class to start the game of life.
 */
public class Main {
    /**
     * Main method to start the game of life.
     * @param args Command line arguments. If two arguments are provided, they are used as the number of rows and columns
     */
    public static void main(String[] args) {
        Integer rows, cols;
        if (args.length == 2) {
            rows = Integer.valueOf(args[0]);
            cols = Integer.valueOf(args[1]);
        } else {
            rows = 200;
            cols = 200;
        }
        GUI gameOfLife = new GUI(rows, cols);
        javax.swing.SwingUtilities.invokeLater(() -> {
            gameOfLife.showGUI();
            new Thread(() -> {
                while (true) {
                    if (gameOfLife.isRunning()) {
                        gameOfLife.getGrid().nextGeneration();
                        gameOfLife.updateGenerationText();
                    }
                    try {
                        Thread.sleep(gameOfLife.getRefreshDelayMilis());
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }
            }).start();
        });
    }
}
