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
    private int delay = 100;

    // Game Screen Variables
    int score = 0;
    Cell food;

    // consts
    public static final int BOARD_SIZE = 600;
    public static final int CELL_SIZE = 25;
    public static final int GRID_COUNT = BOARD_SIZE / CELL_SIZE;

    public GameScreen(App app) {
        this.app = app;

        timer = new Timer(delay, e -> {
            updateGame();
            repaint();
        });

        setupKeyBindings();

    }

    public void start(int delayMs) {
        score = 0;
        snake.reset(GRID_COUNT / 2, GRID_COUNT / 2);
        spawnFood();

        timer.setDelay(delay);
        timer.start();
        requestFocusInWindow();
    }

    private void spawnFood() {
        Cell potentialCell;
        do {
            int row = random.nextInt(GRID_COUNT);
            int col = random.nextInt(GRID_COUNT);
            potentialCell = new Cell(row, col);
        } while (snake.occupies(potentialCell));
        food = potentialCell;
    }

    private void updateGame() {
        Cell nextHead = snake.getNextHead();

        // Wall Collision test
        boolean hitWall = nextHead.getRow() < 0 || nextHead.getRow() >= GRID_COUNT
                || nextHead.getCol() < 0 || nextHead.getCol() >= GRID_COUNT;

        if (hitWall || snake.occupies(nextHead)) {
            timer.stop();
            app.showGameOverScreen(score);
            return;
        }

        boolean ateFood = nextHead.equals(food);
        snake.move(nextHead, ateFood);

        if (ateFood) {
            score++;
            spawnFood();
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        g.setColor(new Color(30, 34, 40));
        for (int i = 0; i <= GRID_COUNT; i++) {
            int pos = i * CELL_SIZE;
            g.drawLine(pos, 0, pos, BOARD_SIZE);
            g.drawLine(0, pos, BOARD_SIZE, pos);
        }

        if (food != null) {
            g.setColor(new Color(235, 75, 75));
            g.fillOval(food.getCol() * CELL_SIZE + 2, food.getRow() * CELL_SIZE + 2,
                    CELL_SIZE - 4, CELL_SIZE - 4);
        }

        boolean isHead = true;
        for (Cell cell : snake.getBody()) {
            g.setColor(isHead ? new Color(110, 245, 130) : new Color(65, 195, 90));
            g.fillRoundRect(cell.getCol() * CELL_SIZE + 1, cell.getRow() * CELL_SIZE + 1,
                    CELL_SIZE - 2, CELL_SIZE - 2, 6, 6);
            isHead = false;
        }

        g.setColor(Color.WHITE);
        g.setFont(new Font("SansSerif", Font.BOLD, 18));
        g.drawString("Score: " + score, 14, 24);
    }


    private void setupKeyBindings() {
        InputMap im = getInputMap(WHEN_IN_FOCUSED_WINDOW);
        ActionMap am = getActionMap();

        bindKey(im, am, "UP", () -> snake.setDirection(Snake.Direction.UP));
        bindKey(im, am, "DOWN", () -> snake.setDirection(Snake.Direction.DOWN));
        bindKey(im, am, "LEFT", () -> snake.setDirection(Snake.Direction.LEFT));
        bindKey(im, am, "RIGHT", () -> snake.setDirection(Snake.Direction.RIGHT));

        bindKey(im, am, "W", () -> snake.setDirection(Snake.Direction.UP));
        bindKey(im, am, "S", () -> snake.setDirection(Snake.Direction.DOWN));
        bindKey(im, am, "A", () -> snake.setDirection(Snake.Direction.LEFT));
        bindKey(im, am, "D", () -> snake.setDirection(Snake.Direction.RIGHT));
    }

    private void bindKey(InputMap im, ActionMap am, String key, Runnable action) {
        im.put(KeyStroke.getKeyStroke(key), key);
        am.put(key, new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                action.run();
            }
        });
    }

}
