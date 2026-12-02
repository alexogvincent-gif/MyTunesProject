package dk.sea.mytunes.GUI.Controller;

import dk.sea.mytunes.GUI.Model.SongModel;
import dk.sea.mytunes.BE.Song;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.function.Consumer;


public class NewSongController {

    private static final String AUDIO_FOLDER = "audio";

    private SongModel songModel;

    @FXML
    private TextField txtSongTitle, txtArtist, txtCategory, txtLength, txtFilepath;

    @FXML
    private TableView<Song> tblSongs;

    public void setSongModel(SongModel songModel) {
        this.songModel = songModel;
    }


    @FXML
    public void btnClickDone(ActionEvent actionEvent) {

        Button source = (Button) actionEvent.getSource();
        Stage stage = (Stage) source.getScene().getWindow();
        stage.close();

        if (!txtSongTitle.getText().isEmpty() && !txtArtist.getText().isEmpty() && !txtCategory.getText().isEmpty() && !txtLength.getText().isEmpty() && !txtFilepath.getText().isEmpty()) {
            try {
                Song newSong = new Song(-1, txtSongTitle.getText(), txtArtist.getText(), txtCategory.getText(), Integer.parseInt(txtLength.getText()), txtFilepath.getText());
                songModel.addSong(newSong);

            } catch (Exception e) {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setHeaderText(e.getMessage());
                alert.showAndWait();
            }
        }
    }

    @FXML
    public void btnClickFindFile(ActionEvent actionEvent) {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Find file");
        fileChooser.getExtensionFilters().add(
                new FileChooser.ExtensionFilter("Audio files", "*.mp3"));

        Stage window = (Stage) txtFilepath.getScene().getWindow();
        File chosenFile = fileChooser.showOpenDialog(window);

        if (chosenFile != null) {
            try {
                Path audioFolder = Path.of(AUDIO_FOLDER);
                Files.createDirectories(audioFolder);

                Path newLocation = audioFolder.resolve(chosenFile.getName());

                boolean alreadyInAudioFolder = chosenFile.toPath().toAbsolutePath().equals(newLocation.toAbsolutePath());

                if (!alreadyInAudioFolder) {
                    Files.copy(chosenFile.toPath(), newLocation, StandardCopyOption.REPLACE_EXISTING);
                }

                txtFilepath.setText(chosenFile.getName());

                loadFileInfo(chosenFile);

            } catch (IOException e) {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setHeaderText("Could not copy file: " + e.getMessage());
                alert.showAndWait();
            }
        }
    }

    /*private void getDurationInSeconds(File file, Consumer<Integer> onDurationReady) {
        Media media = new Media(file.toURI().toString());
        MediaPlayer tempPlayer = new MediaPlayer(media);

        tempPlayer.setOnReady(() -> {
            int seconds = (int) Math.round(media.getDuration().toSeconds());
            onDurationReady.accept(seconds);
            tempPlayer.dispose();
        });
    }*/

    private void loadFileInfo(File file) {
        Media media = new Media(file.toURI().toString());
        MediaPlayer player = new MediaPlayer(media);

        player.setOnReady(() -> {
            String title = (String) media.getMetadata().get("title");
            String artist = (String) media.getMetadata().get("artist");
            String category = (String) media.getMetadata().get("category");

            if (title != null) {
                txtSongTitle.setText(title);
            }
            else {
                txtSongTitle.setText(file.getName());
            }

            if (artist != null) {
                txtArtist.setText(artist);
            }

            if (category != null) {
                txtCategory.setText(category);
            }

            int seconds = (int) Math.round(media.getDuration().toSeconds());
            txtLength.setText(String.valueOf(seconds));

            player.dispose();
        });
    }
}