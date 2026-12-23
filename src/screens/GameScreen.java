package screens;

import app.App;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import models.Cell;
import models.Snake;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.Random;

public class GameScreen extends JPanel {

    private App app;
    private final Timer timer;
    private final Snake snake = new Snake();
    private final Random random = new Random();

    // consts
    public static final int BOARD_SIZE = 600;
    public static final int CELL_SIZE = 25;
    public static final int GRID_COUNT = BOARD_SIZE / CELL_SIZE;

    public GameScreen(App app) {
        this.app = app;

    }

    public JPanel create() {
        JPanel gameScreen = new JPanel();
        gameScreen.setSize(new Dimension(600, 600));
        gameScreen.setLayout(board);
        return gameScreen;
    }
}
