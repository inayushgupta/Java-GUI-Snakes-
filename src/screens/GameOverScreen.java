package screens;

import app.App;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class GameOverScreen extends JPanel implements ActionListener {

    private App app;
    private final JLabel scoreLabel = new JLabel("Final Score : " + 0);

    public GameOverScreen(App app) {

        this.app = app;

        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setPreferredSize(new Dimension(600, 600));

        // Sub-Components
        JLabel title = new JLabel("Solid Play!");
        // Action Buttons
        JButton menuButton = this.createButton("MENU");

        add(title);
        add(scoreLabel);
        add(menuButton);

    }

    private JButton createButton(String text) {
        JButton newButton = new JButton(text);
        newButton.setActionCommand(text);
        newButton.addActionListener(this);
        return newButton;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String actionCommand = e.getActionCommand();
        if (actionCommand.equals("MENU")) {
            app.showMenuScreen();
            System.out.println("Action Button Pressed! Going Menu");
        }
    }

    public void setScoreLabel(int score) {
        scoreLabel.setText("Final Score : " + score);
    }
}

