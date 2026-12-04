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

        //Closes the window
        Button source = (Button) actionEvent.getSource();
        Stage stage = (Stage) source.getScene().getWindow();
        stage.close();

        //Checks for all required information
        if (!txtSongTitle.getText().isEmpty() && !txtArtist.getText().isEmpty() && !txtCategory.getText().isEmpty() && !txtLength.getText().isEmpty() && !txtFilepath.getText().isEmpty()) {
            try {
                //Creates new song with all the entered text
                Song newSong = new Song(-1, txtSongTitle.getText(), txtArtist.getText(), txtCategory.getText(), Integer.parseInt(txtLength.getText()), txtFilepath.getText());
                songModel.addSong(newSong);

            } catch (Exception e) {
                //Puts error if there is an exception
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setHeaderText(e.getMessage());
                alert.showAndWait();
            }
        }
    }

    @FXML
    public void btnClickFindFile(ActionEvent actionEvent) {
        //Creates filechooser
        //Can only choose audio files
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Find file");
        fileChooser.getExtensionFilters().add(
                new FileChooser.ExtensionFilter("Audio files", "*.mp3"));

        //opens the explorer and identifies chosen file
        Stage window = (Stage) txtFilepath.getScene().getWindow();
        File chosenFile = fileChooser.showOpenDialog(window);

        //Checks if there is a chosen file
        //Adds file to the audio folder
        if (chosenFile != null) {
            try {
                Path audioFolder = Path.of(AUDIO_FOLDER);
                Files.createDirectories(audioFolder);

                Path newLocation = audioFolder.resolve(chosenFile.getName());

                boolean alreadyInAudioFolder = chosenFile.toPath().toAbsolutePath().equals(newLocation.toAbsolutePath());
                //Makes copy if there is already a file the chosen file
                if (!alreadyInAudioFolder) {
                    Files.copy(chosenFile.toPath(), newLocation, StandardCopyOption.REPLACE_EXISTING);
                }
                //Gets name of the file
                txtFilepath.setText(chosenFile.getName());

                loadFileInfo(chosenFile);

            } catch (IOException e) {
                //Error message if there is an exception
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setHeaderText("Could not copy file: " + e.getMessage());
                alert.showAndWait();
            }
        }
    }

    private void loadFileInfo(File file) {
        //Creates media and a media player
        Media media = new Media(file.toURI().toString());
        MediaPlayer player = new MediaPlayer(media);
        //Lambda expression that gets the metadata from the file
        player.setOnReady(() -> {
            String title = (String) media.getMetadata().get("title");
            String artist = (String) media.getMetadata().get("artist");
            String category = (String) media.getMetadata().get("category");
            //Sets the title, artist, category, and length if it is not null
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
            //disposes the player
            player.dispose();
        });
    }
}