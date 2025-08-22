package components;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;

import javax.swing.JPanel;

public class RoundedPanel extends JPanel {
    private final int radius;

    public RoundedPanel(int radius) {
        this.radius = radius;
        setOpaque(false);
    }

    @Override
    protected void paintComponent(Graphics g) {
        int arc = radius * 2;
        int w = getWidth();
        int h = getHeight();

        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // subtle shadow
        g2.setColor(new Color(0, 0, 0, 25));
        g2.fillRoundRect(4, 6, w - 8, h - 8, arc, arc);

        // background
        g2.setColor(getBackground());
        g2.fillRoundRect(0, 0, w - 8, h - 8, arc, arc);

        g2.dispose();
        super.paintComponent(g);
    }
}