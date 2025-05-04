package pack;
import java.awt.Color;
import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;

import javax.swing.JButton;


class ModernButton extends JButton {
    private boolean isHovering = false;

    ModernButton(String text,int height, int width) {
        this.setText(text);
        this.setSize(height, width);
        this.setContentAreaFilled(false);
        this.setBorderPainted(false);
        this.setFocusPainted(false);
        this.setOpaque(false);
        this.setForeground(Color.white);

        // Add hover listeners
        this.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                isHovering = true;
                repaint(); // Redraw the button on hover
            }

            @Override
            public void mouseExited(java.awt.event.MouseEvent evt) {
                isHovering = false;
                repaint(); // Redraw the button when hover ends
            }
        });
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2d = (Graphics2D) g.create();

        // Smoother edges
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        GradientPaint gp;

        if (isHovering) {
            // Brighter gradient on hover
            gp = new GradientPaint(
                    0, 0, new Color(255, 182, 193, 180),  // Light Pink
                    getWidth(), getHeight(), new Color(173, 216, 230, 180) // Light Sky Blue
            );
        } else {
            // Normal gradient
            gp = new GradientPaint(
                    0, 0, new Color(255, 105, 180, 100),  // Pink
                    getWidth(), getHeight(), new Color(135, 206, 235, 100)  // Sky Blue
            );
        }

        g2d.setPaint(gp);
        g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 30, 30);

        super.paintComponent(g2d);
        g2d.dispose();
    }
}
