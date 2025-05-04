package pack;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

// JavaFX imports
import javafx.embed.swing.JFXPanel; // Needed to initialize JavaFX
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;

// File reading
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;

public class MusicPlayer extends JFrame implements ActionListener {

    // Panel with background image
    JPanel panel = new JPanel() {
        private Image backgroundImage;

        // Constructor to load the image
        {
            try {
                // Load image
                backgroundImage = ImageIO.read(new File("src/images/kahoNaPyarHai.jpeg")); // Correct file path
            } catch (IOException e) {
                e.printStackTrace(); // Handle error if image not found
            }
        }

        // Override paintComponent to draw the image as background
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            if (backgroundImage != null) {
                // Draw the image as background
                g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
            }
        }
    };

    // Other components like buttons and progress bar
    NavBarPanel navbar = new NavBarPanel();
    RoundButton nextBtn = new RoundButton(">");
    RoundButton prevBtn = new RoundButton("<");
    RoundButton playBtn = new RoundButton("|>");

    ProgressBar progressBar = new ProgressBar();
    JLabel currentTimeLabel = new JLabel("0:00");
    JLabel totalTimeLabel = new JLabel("3:45");

    private boolean isPlaying = false;
    private MediaPlayer mediaPlayer;

    public MusicPlayer() {
        // Initialize JavaFX runtime (only once per app)
        new JFXPanel(); // This is needed to bootstrap JavaFX

        // Load music file
        String musicPath = "src/music/KahoNaPyarHai.mp3"; // Update your file path
        Media media = new Media(new File(musicPath).toURI().toString());
        mediaPlayer = new MediaPlayer(media);

        // Basic Swing UI setup
        this.setTitle("Mood Tunes - Be always in the Mood");
        this.setSize(800, 600);
        this.setLocationRelativeTo(null);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLayout(null);
        this.getContentPane().setBackground(new Color(24, 24, 32));

        // Set panel bounds and properties
        panel.setBounds(250, 100, 300, 300);
        panel.setBackground(Color.CYAN); // Default color (in case image fails)

        Font buttonFont = new Font("Arial", Font.BOLD, 18);
        nextBtn.setFont(buttonFont);
        prevBtn.setFont(buttonFont);
        playBtn.setFont(buttonFont);
        playBtn.addActionListener(this);

        playBtn.setBounds(375, 480, 50, 50);
        prevBtn.setBounds(250, 480, 50, 50);
        nextBtn.setBounds(500, 480, 50, 50);

        progressBar.setBounds(150, 420, 500, 20);
        progressBar.setMinimum(0);
        progressBar.setMaximum(100);
        progressBar.setValue(30);

        currentTimeLabel.setForeground(Color.WHITE);
        totalTimeLabel.setForeground(Color.WHITE);
        currentTimeLabel.setBounds(100, 450, 50, 20);
        totalTimeLabel.setBounds(650, 450, 50, 20);

        this.add(playBtn);
        this.add(nextBtn);
        this.add(prevBtn);
        this.add(progressBar);
        this.add(currentTimeLabel);
        this.add(totalTimeLabel);
        this.add(panel);
        this.add(navbar);

        this.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == playBtn) {
            if (isPlaying) {
                pauseMusic();
                playBtn.setText("||");
            } else {
                playMusic();
                playBtn.setText("|>");
            }
        }
    }

    // Play the music
    private void playMusic() {
        mediaPlayer.play();
        isPlaying = true;
    }

    // Pause the music
    private void pauseMusic() {
        mediaPlayer.pause();
        isPlaying = false;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MusicPlayer());
    }
}
