package pack;

import java.awt.*;
import java.awt.event.*;
//Used to create the circular thumb shape
import java.awt.geom.*;
import javax.swing.*;
//Used as the base class we extend to create our custom slider UI
import javax.swing.plaf.basic.BasicSliderUI;


public class ProgressBar extends JSlider {
    
    // Custom slider constructor
    public ProgressBar() {
        setUI(new CustomSliderUI(this)); // Use our custom UI
        setOpaque(false);                // Make transparent
    }

    // Inner class that handles all the custom drawing
    private static class CustomSliderUI extends BasicSliderUI {
        // Constants for sizing
        private static final int TRACK_HEIGHT = 6;  // Height of the progress track
        private static final int THUMB_SIZE = 16;  // Diameter of the thumb circle
        private final ProgressBar slider;  // Reference to parent slider
        private boolean isHovered = false;         // Track thumb hover state

        public CustomSliderUI(ProgressBar slider) {
            super(slider);
            this.slider = slider;
        }

        // Set the size of the thumb (circular knob)
        @Override
        protected Dimension getThumbSize() {
            return new Dimension(THUMB_SIZE, THUMB_SIZE);
        }

        // Paint the circular thumb (progress indicator)
        @Override
        public void paintThumb(Graphics g) {
            Graphics2D g2d = (Graphics2D) g;
            g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, 
                               RenderingHints.VALUE_ANTIALIAS_ON);
            
            // Create gradient for thumb (blue tones)
            GradientPaint gp;
            if (isHovered) {
                // Lighter colors when hovered
                gp = new GradientPaint(
                    0, 0, new Color(120, 170, 255), 
                    thumbRect.width, thumbRect.height, new Color(70, 120, 220));
            } else {
                // Normal state colors
                gp = new GradientPaint(
                    0, 0, new Color(100, 150, 255), 
                    thumbRect.width, thumbRect.height, new Color(50, 100, 200));
            }
            
            g2d.setPaint(gp);
            g2d.fillOval(thumbRect.x, thumbRect.y, thumbRect.width, thumbRect.height);
            
            // Add subtle border to thumb
            g2d.setColor(new Color(200, 200, 255, 100));
            g2d.drawOval(thumbRect.x, thumbRect.y, thumbRect.width, thumbRect.height);
        }

        // Paint the track (background and progress)
        @Override
        public void paintTrack(Graphics g) {
            Graphics2D g2d = (Graphics2D) g;
            g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, 
                               RenderingHints.VALUE_ANTIALIAS_ON);
            
            int trackWidth = slider.getWidth();
            int trackHeight = TRACK_HEIGHT;
            int trackY = (slider.getHeight() - trackHeight) / 2; // Center vertically
            
            // 1. Paint background track (the full length)
            g2d.setColor(new Color(50, 50, 70)); // Dark gray
            g2d.fillRoundRect(0, trackY, trackWidth, trackHeight, 
                            trackHeight, trackHeight);
            
            // 2. Paint progress track (only the filled portion)
            int progressWidth = thumbRect.x + (thumbRect.width / 2);
            if (progressWidth > 0) {
                // Gradient from light blue to darker blue
                GradientPaint gp = new GradientPaint(
                    0, 0, new Color(100, 150, 255), 
                    progressWidth, 0, new Color(50, 100, 200));
                
                g2d.setPaint(gp);
                g2d.fillRoundRect(0, trackY, progressWidth, 
                                trackHeight, trackHeight, trackHeight);
            }
        }

        // Center the thumb vertically
        @Override
        protected void calculateThumbLocation() {
            super.calculateThumbLocation();
            thumbRect.y = (slider.getHeight() - thumbRect.height) / 2;
        }

        // Define the thumb shape for hit detection
        public Shape getThumbShape() {
            return new Ellipse2D.Double(thumbRect.x, thumbRect.y, 
                                      thumbRect.width, thumbRect.height);
        }

        // Add mouse listener for hover effect
        @Override
        protected void installListeners(JSlider slider) {
            super.installListeners(slider);
            slider.addMouseMotionListener(new MouseAdapter() {
                @Override
                public void mouseMoved(MouseEvent e) {
                    // Check if mouse is over the thumb
                    isHovered = thumbRect.contains(e.getPoint());
                    slider.repaint(); // Redraw if hover state changed
                }
            });
        }
    }
}