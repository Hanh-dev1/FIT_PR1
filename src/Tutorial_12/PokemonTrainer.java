package Tutorial_12;

import javax.swing.*;

public class PokemonTrainer {
    public static void main (String [] args) {
        JFrame frame = new JFrame("Pokemon");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        PokemonTrainerPanel panel = new PokemonTrainerPanel();
        frame.setContentPane(panel);

        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
