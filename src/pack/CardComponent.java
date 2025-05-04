package pack;



import java.awt.Color;
import java.awt.Dimension;
import java.awt.Image;
import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class CardComponent extends JPanel {

    public CardComponent(String name, String link, String imgPath) {
        setPreferredSize(new Dimension(300, 300));
        
        setBackground(new Color(24, 24, 32)); // Set background to white or as desired
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS)); // vertical layout

        // Load and resize image
        ImageIcon icon = new ImageIcon(imgPath);
        Image image = icon.getImage().getScaledInstance(300, 200, Image.SCALE_SMOOTH);
        ImageIcon resizedIcon = new ImageIcon(image);

        // Create JLabel for image
        JLabel imageLabel = new JLabel(resizedIcon);
        imageLabel.setAlignmentX(CENTER_ALIGNMENT);

        // Create JLabel for name
        JLabel nameLabel = new JLabel(name);
        nameLabel.setAlignmentX(CENTER_ALIGNMENT);

        // Add components to panel
        add(imageLabel);
        add(nameLabel);
    }
}
