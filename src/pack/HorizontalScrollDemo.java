package pack;
import javax.swing.*;
import java.awt.*;

public class HorizontalScrollDemo {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Ecommerce Style Scroll UI");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(1000, 700);
            frame.setLocationRelativeTo(null);

            // Main vertical layout
            JPanel mainPanel = new JPanel();
            mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
            mainPanel.setBackground(Color.WHITE);

            // Add multiple scroll rows
            for (int row = 0; row < 3; row++) {
                mainPanel.add(createHorizontalScrollRow());
                mainPanel.add(Box.createRigidArea(new Dimension(0, 20))); // gap between rows
            }

            frame.setContentPane(new JScrollPane(mainPanel));
            frame.setVisible(true);
        });
    }

    private static JPanel createHorizontalScrollRow() {
        // Card container with horizontal BoxLayout
        JPanel cardPanel = new JPanel();
        cardPanel.setLayout(new BoxLayout(cardPanel, BoxLayout.X_AXIS));
        cardPanel.setBackground(Color.WHITE);

        // Add cards with gap
        for (int i = 0; i < 10; i++) {
            CardComponent card = new CardComponent("Item " + (i + 1), "", "path_to_image.jpg");
            card.setMaximumSize(new Dimension(150, 180));
            card.setPreferredSize(new Dimension(150, 180));
            cardPanel.add(card);
            cardPanel.add(Box.createRigidArea(new Dimension(10, 0))); // gap between cards
        }

        // Scroll pane with scrollbar hidden
        JScrollPane scrollPane = new JScrollPane(cardPanel);
        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_NEVER);
        scrollPane.setBorder(null);
        scrollPane.getViewport().setOpaque(false);
        scrollPane.setOpaque(false);

        // Left/right buttons
        JButton leftBtn = createCircleButton("<");
        JButton rightBtn = createCircleButton(">");

        int scrollAmount = 150;

        leftBtn.addActionListener(e -> {
            JScrollBar hBar = scrollPane.getHorizontalScrollBar();
            hBar.setValue(hBar.getValue() - scrollAmount);
        });

        rightBtn.addActionListener(e -> {
            JScrollBar hBar = scrollPane.getHorizontalScrollBar();
            hBar.setValue(hBar.getValue() + scrollAmount);
        });

        // Row panel with buttons + scroll pane in center
        JPanel rowPanel = new JPanel(new BorderLayout());
        rowPanel.setOpaque(false);
        rowPanel.setMaximumSize(new Dimension(1000, 200)); // row height
        rowPanel.add(leftBtn, BorderLayout.WEST);
        rowPanel.add(scrollPane, BorderLayout.CENTER);
        rowPanel.add(rightBtn, BorderLayout.EAST);

        return rowPanel;
    }

    private static JButton createCircleButton(String text) {
        JButton btn = new JButton(text);
        btn.setPreferredSize(new Dimension(40, 40));
        btn.setMaximumSize(new Dimension(40, 40));
        btn.setFocusPainted(false);
        btn.setContentAreaFilled(true);
        btn.setBackground(Color.LIGHT_GRAY);
        btn.setForeground(Color.BLACK);
        btn.setBorder(BorderFactory.createLineBorder(Color.GRAY, 1));
        btn.setFont(new Font("Arial", Font.BOLD, 14));
        btn.setMargin(new Insets(0, 0, 0, 0));
        btn.setBorderPainted(false);
        btn.setOpaque(true);
        btn.setUI(new javax.swing.plaf.basic.BasicButtonUI()); // Flat style

        // Make it round
        btn.setBorder(new RoundBorder(20));
        return btn;
    }

    // Round border class
    static class RoundBorder extends javax.swing.border.AbstractBorder {
        private int radius;
        public RoundBorder(int radius) {
            this.radius = radius;
        }
        @Override
        public void paintBorder(Component c, Graphics g, int x, int y, int width, int height) {
            g.setColor(Color.GRAY);
            g.drawRoundRect(x, y, width - 1, height - 1, radius, radius);
        }
    }
}
