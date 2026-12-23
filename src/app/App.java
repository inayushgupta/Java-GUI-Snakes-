package app;

import screens.GameOverScreen;
import screens.GameScreen;
import screens.MenuScreen;

import javax.smartcardio.Card;
import javax.swing.*;
import java.awt.*;

public class App {


    // Main Frame where screens will show
    private JFrame mainFrame = new JFrame();

    // Screen Objects with "app" passed to manage state
    public MenuScreen menuScreen;
    public GameScreen gameScreen;
    public GameOverScreen gameOverScreen;

    public App() {
        mainFrame.setName("Snake Game By Ayush");
        mainFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        mainFrame.setResizable(false);

        menuScreen = new MenuScreen(this);
        gameScreen = new GameScreen(this);
        gameOverScreen = new GameOverScreen(this);

        // Adding the starting screen
        mainFrame.add(menuScreen);
        mainFrame.pack();
        mainFrame.setLocationRelativeTo(null);
        mainFrame.setVisible(true);
    }

    private void setScreen(JPanel screen) {
        mainFrame.getContentPane().removeAll();
        mainFrame.add(screen);
        mainFrame.revalidate();
        mainFrame.repaint();
    }

    public void showGameScreen(int delayMs) {
        setScreen(gameScreen);
        gameScreen.start(delayMs);
    }
    public void showMenuScreen() {
        setScreen(menuScreen);
    }
    public void showGameOverScreen(int finalScore) {
        gameOverScreen.setScoreLabel(finalScore);
        setScreen(gameOverScreen);
    }

}
