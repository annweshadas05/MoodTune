package pack;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;

import java.io.File;

public class MusicPlayerApp extends Application {

    private MediaPlayer mediaPlayer;

    @Override
    public void start(Stage primaryStage) {
        // Load MP3 file (adjust path if needed)
        String musicFile = "src/music/KahoNaPyarHai.mp3"; // Place the file in your project root
        Media media = new Media(new File(musicFile).toURI().toString());
        mediaPlayer = new MediaPlayer(media);

        // Play button
        Button playBtn = new Button("Play");
        playBtn.setOnAction(e -> mediaPlayer.play());

        // Pause button
        Button pauseBtn = new Button("Pause");
        pauseBtn.setOnAction(e -> mediaPlayer.pause());

        // Layout
        HBox root = new HBox(10, playBtn, pauseBtn);
        Scene scene = new Scene(root, 300, 100);

        primaryStage.setTitle("Simple Music Player");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}

