import javax.swing.*;
import app.App;

public class Main {

    static void main() {
        App app = new App();
        SwingUtilities.invokeLater(app::showMenuScreen);
    }
}
