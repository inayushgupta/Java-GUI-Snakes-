package screens;

import app.App;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;


public class MenuScreen {


    private App app;

    public MenuScreen(App app) {
        this.app = app;
    }

    public JPanel create() {
        JPanel menuScreen = new JPanel();

        // Settings
        menuScreen.setLayout(new BoxLayout(menuScreen, BoxLayout.Y_AXIS));
        menuScreen.setSize(new Dimension(600, 600));


        // Sub-Components
        JLabel title = new JLabel("Welcome to Snakes!");
        JLabel subTitle = new JLabel("Select Difficulty");

        // Action Buttons
        JButton easyButton = this.createButton("EASY");
        JButton mediumButton = this.createButton("MEDIUM");
        JButton hardButton = this.createButton("HARD");

        // Button Event Listeners
        easyButton.addActionListener(new ButtonListner());
        mediumButton.addActionListener(new ButtonListner());
        hardButton.addActionListener(new ButtonListner());

        // Menu Creation
        menuScreen.add(title);
        menuScreen.add(subTitle);
        menuScreen.add(easyButton);
        menuScreen.add(mediumButton);
        menuScreen.add(hardButton);

        return menuScreen;
    }

    private JButton createButton(String text) {
        JButton newButton = new JButton(text);
        newButton.setActionCommand(text);
        return newButton;
    }

    private class ButtonListner implements ActionListener {

        @Override
        public void actionPerformed(ActionEvent e) {
            String command = e.getActionCommand();

            // RESET THE GAME STATE HERE
            switch (command) {
                case "EASY" -> {
                    // TODO:
                }
                case "MEDIUM" -> {
                    // TODO:
                }
                case "HARD" -> {
                    // TODO:
                }
            }

            app.mainLayout.show(app.mainContainer, "GAME");
        }
    }
}
