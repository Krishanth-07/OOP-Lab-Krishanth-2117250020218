package exp14;

import javafx.application.Application;
import javafx.beans.binding.Bindings;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.scene.media.MediaView;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import javafx.util.Duration;
import java.io.File;

public class Exp14 extends Application {

    private MediaPlayer player;
    private final MediaView mediaView = new MediaView();
    private final Slider slider = new Slider();
    private final Label timeLabel = new Label("0:00");
    private final Label statusLabel = new Label("Status: No media loaded");

    @Override
    public void start(Stage stage) {
        Label header = new Label("Name: Krishanth R    Register Number: 2117250020218");

        TextField pathField = new TextField();
        pathField.setPromptText("Enter media file path");
        pathField.setPrefWidth(350);
        Button browseButton = new Button("Browse");
        Button loadButton = new Button("Load");

        Button playButton = new Button("Play");
        Button pauseButton = new Button("Pause");
        Button stopButton = new Button("Stop");

        // Load media (typed path or chosen file)
        loadButton.setOnAction(e -> loadMedia(pathField.getText().trim()));
        browseButton.setOnAction(e -> {
            File file = new FileChooser().showOpenDialog(stage);
            if (file != null) {
                pathField.setText(file.getAbsolutePath());
                loadMedia(file.getAbsolutePath());
            }
        });

        // Play / Pause / Stop (null check = no exception before loading)
        playButton.setOnAction(e -> {
            if (player != null) player.play();
        });
        pauseButton.setOnAction(e -> {
            if (player != null) player.pause();
        });
        stopButton.setOnAction(e -> {
            if (player != null) {
                player.stop();
                slider.setValue(0);
                timeLabel.setText("0:00");
            }
        });

        // Seek with the slider
        slider.setOnMousePressed(e -> seek());
        slider.setOnMouseDragged(e -> seek());

        mediaView.setFitWidth(600);
        mediaView.setPreserveRatio(true);

        HBox loadBox = new HBox(10, pathField, browseButton, loadButton);
        HBox controlBox = new HBox(10, playButton, pauseButton, stopButton, timeLabel);
        VBox root = new VBox(10, header, mediaView, slider, controlBox, loadBox, statusLabel);
        root.setStyle("-fx-padding: 15;");

        stage.setTitle("Name: Krishanth R    Register Number: 2117250020218");
        stage.setScene(new Scene(root, 640, 520));
        stage.show();
    }

    private void loadMedia(String path) {
        // Release any previous media
        if (player != null) {
            player.dispose();
            player = null;
        }
        statusLabel.textProperty().unbind();
        slider.setValue(0);
        timeLabel.setText("0:00");

        File file = new File(path);
        if (path.isEmpty() || !file.exists()) {
            statusLabel.setText("Error: Unable to load media file.");
            return;
        }

        try {
            player = new MediaPlayer(new Media(file.toURI().toString()));
        } catch (Exception ex) {
            statusLabel.setText("Error: Unsupported media format.");
            return;
        }

        mediaView.setMediaPlayer(player);

        // Status label always follows the player's state
        statusLabel.textProperty().bind(Bindings.concat("Status: ", player.statusProperty()));

        player.setOnReady(() -> slider.setMax(player.getTotalDuration().toSeconds()));

        player.currentTimeProperty().addListener((obs, oldTime, newTime) -> {
            if (!slider.isValueChanging()) slider.setValue(newTime.toSeconds());
            timeLabel.setText(format(newTime));
        });

        player.setOnError(() -> {
            statusLabel.textProperty().unbind();
            statusLabel.setText("Error: Unable to load media file.");
        });
    }

    private void seek() {
        if (player != null) player.seek(Duration.seconds(slider.getValue()));
    }

    private String format(Duration d) {
        int seconds = (int) d.toSeconds();
        return String.format("%d:%02d", seconds / 60, seconds % 60);
    }

    public static void main(String[] args) {
        launch(args);
    }
}