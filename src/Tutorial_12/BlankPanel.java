package Tutorial_12;

import javax.swing.*;
import java.awt.*;

public class BlankPanel extends JPanel {
    public BlankPanel() {
        setPreferredSize(new Dimension(480,360));
        setBackground(Color.PINK);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
    }
}
