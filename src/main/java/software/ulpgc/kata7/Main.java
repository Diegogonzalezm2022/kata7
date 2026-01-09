package software.ulpgc.kata7;

import javax.swing.*;
import java.awt.*;

public class Main extends JFrame {
    public Main() throws HeadlessException {
        this.setLocationRelativeTo(null);
        this.setTitle("Kata7");
        this.setResizable(false);
        this.setSize(800, 600);
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);
    }

    static void main() {
        new Main().setVisible(true);
    }
}
