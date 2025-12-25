package Tutorial_12;

import javax.swing.*;

public class RedCrossDemo {
    public static void main (String [] args) {
        JFrame frame = new JFrame("Red Cross");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        RedCrossPanel panel = new RedCrossPanel();
        frame.setContentPane(panel);

        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
