package Tutorial_12;

import javax.swing.*;

public class BlankWindow {
    public static void main (String [] args) {
        JFrame frame = new JFrame("Blank Window");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        BlankPanel panel = new BlankPanel();
        frame.setContentPane(panel);

        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
