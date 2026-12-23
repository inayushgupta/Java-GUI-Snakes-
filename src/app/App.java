package app;

import screens.GameOverScreen;
import screens.GameScreen;
import screens.MenuScreen;

import javax.smartcardio.Card;
import javax.swing.*;
import java.awt.*;

public class App {

    public JPanel mainContainer;
    public CardLayout mainLayout;

    // Screen Objects with "app" passed to manage state
    public MenuScreen menuScreen = new MenuScreen(this);
    public GameScreen gameScreen = new GameScreen(this);
    public GameOverScreen gameOverScreen = new GameOverScreen(this);

    public void start() {
        System.out.println("Hello, World");

        // Setting up screen
        mainLayout = new CardLayout();
        mainContainer = new JPanel(mainLayout);

        // Screens
        mainContainer.add("MENU", menuScreen);
        mainContainer.add("GAME", gameScreen);
        mainContainer.add("OVER", gameOverScreen);

        JFrame mainFrame = new JFrame("Snake Game By Ayush Gupta");
        mainFrame.add(mainContainer);
        mainFrame.setResizable(false);
        mainFrame.setSize(new Dimension(600, 600));
        mainFrame.setLocationRelativeTo(null);
        mainFrame.setVisible(true);
    }

}
