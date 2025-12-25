package Tutorial_12;

import javax.swing.*;
import java.awt.*;

public class PokemonTrainerPanel extends JPanel {
    private Image trainerImage;

    public PokemonTrainerPanel() {
        trainerImage = new ImageIcon(getClass().getResource("/Tutorial_12/pokemon_trainer.png")).getImage();
        setPreferredSize(new Dimension(450,450));
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if(trainerImage != null){
            int imgW = trainerImage.getWidth(this);
            int imgH = trainerImage.getHeight(this);

            int x = (getWidth() - imgW)/2;
            int y = (getHeight() - imgH)/2;

            g.drawImage(trainerImage,x,y,this);
        }
    }
}
