package Tutorial_12;

import javax.swing.*;
import java.awt.*;

public class RedCrossPanel extends JPanel {
    public RedCrossPanel(){
        setPreferredSize(new Dimension(450, 450));
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        //Ve nen mau do
        g.setColor(Color.RED);
        g.fillOval(0,0,450,450);

        //Doc
        g.setColor(Color.WHITE);
        int panelSize = 450;
        int verticalWidth = 110;
        int verticalHeight = 300;
        int verticalX = (panelSize-verticalWidth)/2;
        int verticalY = (panelSize-verticalHeight)/2;
        g.fillRect(verticalX,verticalY,verticalWidth,verticalHeight);

        //Ngang
        int horizontalHeight = verticalWidth;
        int horizontalWidth = verticalHeight;
        int horizontalX = (panelSize-horizontalWidth)/2;
        int horizontalY = (panelSize-horizontalHeight)/2;
        g.fillRect(horizontalX,horizontalY,horizontalWidth,horizontalHeight);
    }
}
