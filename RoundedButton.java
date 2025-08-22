import java.awt.Color;
import java.awt.Cursor;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.JButton;
import javax.swing.border.EmptyBorder;

class RoundedButton extends JButton {
    private boolean hover = false;

    public RoundedButton(String text) {
        super(text);
        setFocusPainted(false);
        setContentAreaFilled(false);
        setBorder(new EmptyBorder(10, 16, 10, 16));
        setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        setForeground(new Color(255, 255, 255));
        setFont(getFont().deriveFont(Font.BOLD, 14f));

        addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) { hover = true; repaint(); }
            public void mouseExited(MouseEvent e)  { hover = false; repaint(); }
        });
    }

    @Override
    protected void paintComponent(Graphics g) {
        int radius = 18;
        int arc = radius * 2;
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        Color base = new Color(41, 129, 247);
        Color hoverCol = new Color(33, 114, 223);
        Color pressCol = new Color(24, 94, 197);

        Color bg = getModel().isArmed() ? pressCol : (hover ? hoverCol : base);

        // shadow
        g2.setColor(new Color(0, 0, 0, 35));
        g2.fillRoundRect(3, 4, getWidth() - 6, getHeight() - 6, arc, arc);

        // button
        g2.setColor(bg);
        g2.fillRoundRect(0, 0, getWidth() - 6, getHeight() - 6, arc, arc);

        g2.dispose();
        super.paintComponent(g);
    }
}