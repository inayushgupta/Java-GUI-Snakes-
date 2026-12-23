package screens;

import app.App;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;


public class MenuScreen extends JPanel implements ActionListener {

    private App app;

    public MenuScreen(App app) {
        this.app = app;

        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setPreferredSize(new Dimension(600, 600));

        // Sub-Components
        JLabel title = new JLabel("Welcome to Snakes!");
        JLabel subTitle = new JLabel("Select Difficulty");

        // Action Buttons
        JButton easyButton = this.createButton("EASY");
        JButton mediumButton = this.createButton("MEDIUM");
        JButton hardButton = this.createButton("HARD");

        add(title);
        add(subTitle);
        add(easyButton);
        add(mediumButton);
        add(hardButton);

    }


    private JButton createButton(String text) {
        JButton newButton = new JButton(text);
        newButton.setActionCommand(text);
        newButton.addActionListener(this);
        return newButton;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String command = e.getActionCommand();

        // RESET THE GAME STATE HERE
        switch (command) {
            case "EASY" -> {
                app.showGameScreen(100);
            }
            case "MEDIUM" -> {
                app.showGameScreen(70);
            }
            case "HARD" -> {
                app.showGameScreen(40);
            }
    }
    }
}
