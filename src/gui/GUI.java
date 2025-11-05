package gui;

import java.awt.BorderLayout;
import java.awt.Container;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSlider;
import javax.swing.JTextPane;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

import model.Grid;
import util.figures.Blinker;
import util.figures.Glider;
import util.figures.GliderGun;

/**
 * Represents the graphical user interface of the game.
 */
public class GUI extends JFrame implements ActionListener, ChangeListener, ItemListener, KeyListener {
    /**
     * The panel containing the grid.
     */
    private GridView gridPanel;

    /**
     * The grid.
     */
    private Grid grid;

    /**
     * The panel containing the menu.
     */
    private JPanel menuPanel;

    /**
     * The text pane displaying the generation number.
     */
    private JTextPane generationText;

    /**
     * The play/pause button.
     */
    private JButton playPauseButton;

    /**
     * The random button.
     */
    private JButton randomButton;

    /**
     * The clear button.
     */
    private JButton clearButton;

    /**
     * The speed slider.
     */
    private JSlider speedSlider;

    /**
     * The base delay in milliseconds between each generation.
     */
    private int baseDelayMilis = 125;

    /**
     * The delay in milliseconds between each generation.
     */
    private int refreshDelayMilis = baseDelayMilis;

    /**
     * The figure list.
     */
    private JComboBox<String> figuresList;

    /**
     * Whether the game is running.
     */
    private boolean running = false;

    /**
     * Constructs a new GUI with the specified number of rows and columns.
     * @param rows the number of rows in the grid
     * @param cols the number of columns in the grid
     */
    public GUI(int rows, int cols) {
        super("Le jeu de la vie");

        this.gridPanel = new GridView(rows, cols);
        this.grid = gridPanel.getGrid();

        Container container = this.getContentPane();
        container.setLayout(new BorderLayout());
        this.menuPanel = new JPanel();
        this.menuPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        menuPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 20, 0));

        JScrollPane scrollPane = new JScrollPane(this.gridPanel);
        scrollPane.getHorizontalScrollBar().setUnitIncrement(16);
        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_NEVER);

        container.add(scrollPane);
        container.add(this.menuPanel, BorderLayout.SOUTH);

        createButtons();
        createFiguresList();
        createSpeedSlider();
        createGenerationText();

        this.setFocusable(true);
        this.addKeyListener(this);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        int height = (int) (screenSize.height * 0.6);
        int width = (int) (screenSize.width * 0.5);
        this.setSize(width, height);
        this.setLocationRelativeTo(null);
    }

    /**
     * Returns whether the game is running.
     * @return true if the game is running, false otherwise
     */
    public boolean isRunning() {
        return this.running;
    }

    /**
     * Sets whether the game is running.
     * @param running true if the game is running, false otherwise
     */
    public void setRunning(boolean running) {
        this.running = running;
    }

    /**
     * Returns the delay in milliseconds between each generation.
     * @return the delay in milliseconds between each generation
     */
    public int getRefreshDelayMilis() {
        return this.refreshDelayMilis;
    }

    /**
     * Returns the grid panel.
     * @return the grid panel
     */
    public GridView getGridPanel() {
        return this.gridPanel;
    }

    /**
     * Returns the grid.
     * @return the grid
     */
    public Grid getGrid() {
        return this.grid;
    }

    /**
     * Shows the GUI.
     */
    public void showGUI() {
        this.setVisible(true);
    }

    /**
     * Updates the generation text.
     */
    public void updateGenerationText() {
        generationText.setText("Génération : " + grid.getGenerationsCount());
    }

    /**
     * Plays the game.
     */
    public void play() {
        this.setRunning(true);
        playPauseButton.setText("Pause");
    }

    /**
     * Pauses the game.
     */
    public void pause() {
        this.setRunning(false);
        playPauseButton.setText("Play");
    }

    /**
     * Resets the game.
     */
    public void reset() {
        this.grid.clearGrid();
        this.pause();
        this.speedSlider.setValue(4);
        this.grid.setGenerationsCount(0);
        updateGenerationText();
    }

    /**
     * Handles the specified action event.
     */
    @Override
    public void actionPerformed(ActionEvent e) {
        Object source = e.getSource();
        if (source == this.clearButton) {
            this.reset();
        } else if (source == this.playPauseButton) {
            if (this.isRunning()) {
                this.pause();
            } else {
                this.play();
            }
        } else if (source == this.randomButton) {
            this.grid.fillRandom();
        }
        this.requestFocusInWindow();
    }

    /**
     * Handles the specified change event.
     */
    @Override
    public void stateChanged(ChangeEvent e) {
        Object source = e.getSource();
        if (source == this.speedSlider) {
            this.refreshDelayMilis = baseDelayMilis - speedSlider.getValue() * 15;
        }
        this.requestFocusInWindow();
    }

    /**
     * Handles the specified item event.
     */
    @Override
    public void itemStateChanged(ItemEvent e) {
        if (e.getStateChange() == ItemEvent.SELECTED) {
            JComboBox figure = (JComboBox) e.getSource();
            String fig = (String) figure.getSelectedItem();

            switch (fig) {
                case "Blinker":
                    new Blinker().drawFigures(this.grid, gridPanel);
                    break;
                case "Glider":
                    new Glider().drawFigures(this.grid, gridPanel);
                    break;
                case "GliderGun":
                    new GliderGun().drawFigures(this.grid, gridPanel);
                    break;
                default:
                    break;
            }
        }
    }

    /**
     * Creates the buttons.
     */
    private void createButtons() {
        this.playPauseButton = new JButton("Play");
        this.playPauseButton.addActionListener(this);
        this.menuPanel.add(playPauseButton);

        this.randomButton = new JButton("Random");
        this.randomButton.addActionListener(this);
        this.menuPanel.add(randomButton);

        this.clearButton = new JButton("Clear");
        this.clearButton.addActionListener(this);
        this.menuPanel.add(clearButton);
    }

    /**
     * Creates the speed slider.
     */
    private void createSpeedSlider() {
        this.speedSlider = new JSlider(JSlider.HORIZONTAL, 0, 8, 4);
        this.speedSlider.setMajorTickSpacing(1);
        this.speedSlider.setPaintTicks(true);
        this.speedSlider.addChangeListener(this);
        this.menuPanel.add(this.speedSlider);
    }

    /**
     * Creates the figures list.
     */
    private void createFiguresList() {
        this.figuresList = new JComboBox<String>(new String[] { "Glider", "Blinker", "GliderGun" });
        this.figuresList.addItemListener(this);
        this.menuPanel.add(this.figuresList);
    }

    /**
     * Creates the generation text.
     */
    private void createGenerationText() {
        this.generationText = new JTextPane();
        this.generationText.setText("Génération : " + grid.getGenerationsCount());
        this.generationText.setPreferredSize(new Dimension(150, 20));
        this.generationText.setBackground(null);
        this.menuPanel.add(this.generationText);
    }

    /**
     * Handles the specified key event.
     */
    @Override
    public void keyPressed(KeyEvent e) {
        int keyCode = e.getKeyCode();

        switch (keyCode) {
            case KeyEvent.VK_P:
                if (this.isRunning()) {
                    this.pause();
                } else {
                    this.play();
                }
                break;
            case KeyEvent.VK_R:
                this.grid.fillRandom();
                break;
            case KeyEvent.VK_C:
                this.reset();
                break;
            case KeyEvent.VK_F:
                this.speedSlider.setValue(speedSlider.getValue() + 1);
                break;
            case KeyEvent.VK_S:
                this.speedSlider.setValue(speedSlider.getValue() - 1);
                break;
        }
    }

    /**
     * Unused.
     */
    @Override
    public void keyReleased(KeyEvent e) {
    }

    /**
     * Unused.
     */
    @Override
    public void keyTyped(KeyEvent e) {
    }
}
