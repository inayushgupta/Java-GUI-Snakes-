package screens;

import app.App;

import javax.swing.*;

public class GameScreen {

    private App app;

    // State Variables


    public GameScreen(App app) {
        this.app = app;
    }

    public JPanel create() {
        JPanel gameScreen = new JPanel();

        // Settings
        gameScreen.setSize(600, 600);

        // Sub-Components

        JButton testing = new JButton();
        testing.addActionListener((e) -> {
            app.mainLayout.show(app.mainContainer, "MENU");
        });

        gameScreen.add(testing);

        return gameScreen;
    }
}
