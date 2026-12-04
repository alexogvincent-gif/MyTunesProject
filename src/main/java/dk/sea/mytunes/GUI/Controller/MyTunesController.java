package dk.sea.mytunes.GUI.Controller;

import dk.sea.mytunes.BE.Playlist;
import dk.sea.mytunes.BE.Song;
import dk.sea.mytunes.GUI.Model.PlaylistModel;
import dk.sea.mytunes.GUI.Model.SongModel;
import dk.sea.mytunes.GUI.Styler;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

public class MyTunesController implements Initializable {
    @FXML
    public Button btnMoveSongUp;

    @FXML
    public Button btnMoveSongDown;

    @FXML
    private TableView<Song> tblViewSong;

    @FXML
    private TableColumn<Song, String> colTitle;

    @FXML
    private TableColumn<Song, String> colArtist;

    @FXML
    private TableColumn<Song, String> colCategory;

    @FXML
    private TableColumn<Song, Integer> colLength;

    @FXML
    private TextField txtSong, txtArtist;

    @FXML
    private SongModel songModel;

    @FXML
    private TableView<Playlist> tblViewPlaylist;

    @FXML
    private TableColumn<Playlist, String> colPlaylistTitle;

    @FXML
    private TableView<Song> tblViewPlaylistSong;

    @FXML
    private TableColumn<Song, String> colTitlePlaylist;

    @FXML
    private TableColumn<Song, String> colArtistPlaylist;

    @FXML
    private TableColumn<Song, String> colCategoryPlaylist;

    @FXML
    private TableColumn<Song, Integer> colLengthPlaylist;

    @FXML
    private ProgressBar progBar;

    private PlaylistModel playlistModel;

    private MediaPlayer currentPlayer;

    private Song selectSong;

    private Playlist selectPlaylist;

    private Song playingSong;



    public MyTunesController(){
        try {
        songModel = new SongModel();
        playlistModel = new PlaylistModel();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }


    @Override
    public void initialize(URL location, ResourceBundle resources) {
        colTitle.setCellValueFactory(new PropertyValueFactory<>("title"));
        colArtist.setCellValueFactory(new PropertyValueFactory<>("artist"));
        colCategory.setCellValueFactory(new PropertyValueFactory<>("category"));
        colLength.setCellValueFactory(new PropertyValueFactory<>("length"));

        colPlaylistTitle.setCellValueFactory(new PropertyValueFactory<>("name"));
        colTitlePlaylist.setCellValueFactory(new PropertyValueFactory<>("title"));
        colArtistPlaylist.setCellValueFactory(new PropertyValueFactory<>("artist"));
        colCategoryPlaylist.setCellValueFactory(new PropertyValueFactory<>("category"));
        colLengthPlaylist.setCellValueFactory(new PropertyValueFactory<>("length"));

        colTitlePlaylist.setCellValueFactory(new PropertyValueFactory<>("title"));
        colArtistPlaylist.setCellValueFactory(new PropertyValueFactory<>("artist"));
        colCategoryPlaylist.setCellValueFactory(new PropertyValueFactory<>("category"));
        colLengthPlaylist.setCellValueFactory(new PropertyValueFactory<>("length"));



        tblViewSong.setItems(songModel.getObservableSongs());

        txtSong.textProperty().addListener((obs, oldVal, newVal) ->
                songModel.search(newVal, txtArtist.getText())
        );

        txtArtist.textProperty().addListener((obs, oldVal, newVal) ->
                songModel.search(txtSong.getText(), newVal)
        );

        tblViewPlaylistSong.getSelectionModel().selectedItemProperty().addListener((observable, oldValue, newValue) -> {
            selectSong = newValue;});

        tblViewSong.getSelectionModel().selectedItemProperty().addListener((observable, oldValue, newValue) -> {
            selectSong = newValue;});

        tblViewPlaylist.setItems(playlistModel.getPlaylistsToBeViewed());
        tblViewPlaylistSong.setItems(playlistModel.getPlaylistSongs());

        tblViewPlaylist.getSelectionModel().selectedItemProperty().addListener((observable, oldValue, newValue) -> {
            selectPlaylist = newValue;

            try {
                playlistModel.showSongsInPlaylist(selectPlaylist);
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        });
    }

    private void displayError(Throwable t) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Error");
        alert.setHeaderText(t.getMessage());
        alert.showAndWait();
    }

    public void btnClickAddSong(ActionEvent actionEvent) {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/dk/sea/mytunes/newSong.fxml"));
            Parent root = fxmlLoader.load();

            NewSongController controller = fxmlLoader.getController();
            controller.setSongModel(songModel);

            Stage stage = new Stage();
            stage.setTitle("New Song");
            stage.setScene(new Scene(root));
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.show();
        } catch (Exception e) {
            displayError(e);
        }
    }


    public void btnClickDeleteSong(ActionEvent actionEvent) throws IOException {
        Song selectedSong = tblViewSong.getSelectionModel().getSelectedItem();
        if (selectedSong != null) {
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/dk/sea/mytunes/DeleteAccept.fxml"));
            Parent root = fxmlLoader.load();

            Stage stage = new Stage();
            stage.setTitle("Confirmation");
            stage.setScene(new Scene(root));
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.showAndWait();
            DeleteController controller = fxmlLoader.getController();
           if(controller.isConfirmed()){
               try {
                   songModel.deleteSong(selectedSong);
               } catch (Exception e) {
                   displayError(e);
           }
           }
        }
    }


    public void btnClickUpdateSong(ActionEvent actionEvent) {
        Song  selectedSong = tblViewSong.getSelectionModel().getSelectedItem();

        try {
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/dk/sea/mytunes/UpdateSong.fxml"));
            Parent root = fxmlLoader.load();

            UpdateSongController controller = fxmlLoader.getController();
            controller.setSongModel(songModel);
            controller.setSong(selectedSong);

            Stage stage = new Stage();
            stage.setTitle("Update Song");
            stage.setScene(Styler.createScene(root));
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.show();

            tblViewPlaylist.getSelectionModel().clearSelection();

        } catch (Exception e) {
            displayError(e);
        }
    }


    @FXML
    public void btnClickPlay(ActionEvent actionEvent) {
        playingSong = selectSong;

        // Displays a message if no song is selected
        if (selectSong == null) {
            displayError(new Exception("Please select a song first"));
            return;
        }

        // Stop any currently playing song
        if (currentPlayer != null) {
            currentPlayer.stop();
            currentPlayer.dispose();
            currentPlayer = null;

        }

        try {
            File file = new File("audio/" + selectSong.getFilePath());
            if (!file.exists()) {
                displayError(new Exception("File not found: " + selectSong.getFilePath()));
                return;
            }

            Media media = new Media(file.toURI().toString());
            currentPlayer = new MediaPlayer(media);
            currentPlayer.currentTimeProperty().addListener((obs, oldTime, newTime) -> {
                Duration total = currentPlayer.getTotalDuration();
                if (total != null && total.greaterThan(Duration.ZERO)) {
                    progBar.setProgress(newTime.toMillis() / total.toMillis());
                }
            });

            // Når sangen er færdig nulstilles progress bar og spiller næste sang i playlisten
            currentPlayer.setOnEndOfMedia(() -> {
                progBar.setProgress(0);
                playNext(); // Her bliver der kaldt en metode som så vælger den næste sang i playlist tabellen
            });

            currentPlayer.setOnError(() -> {
                displayError(currentPlayer.getError());
            });

            currentPlayer.play();

        } catch (Exception e) {
            displayError(e);
        }
    }

    /**
     * Her spiller den næste sang i playlisten når en sang er slut.
     * Den finder sangen der lige har spillet 'selectSong' i playlist tabellen og starter den næste.
     * Når der så ikke er flere sange i playlisten at finde så stopper den med at spille sange.
     */
    private void playNext() {
        int next = tblViewPlaylistSong.getItems().indexOf(playingSong) + 1;

        if (next > 0 && next < tblViewPlaylistSong.getItems().size()) {
            tblViewPlaylistSong.getSelectionModel().select(next);
            btnClickPlay(null);
        }
    }

    @FXML
    public void btnClickPause(ActionEvent actionEvent) {
        if (currentPlayer != null && currentPlayer.getStatus() == MediaPlayer.Status.PLAYING) {
            currentPlayer.pause();
        }
    }

    @FXML
    public void btnClickAddSongToPlaylist(ActionEvent actionEvent) {
        Song song = tblViewSong.getSelectionModel().getSelectedItem();
        Playlist playlist = tblViewPlaylist.getSelectionModel().getSelectedItem();
        if (song == null || playlist == null) {
            displayError(new Exception("Select a song and a playlist first"));
            return;
        }
        try {
            playlistModel.addSongToPlaylist(playlist, song);
        } catch (Exception e) {
            displayError(e);
        }
    }

    public void btnClickRemoveSongFromPlaylist(ActionEvent actionEvent) {
     Song selectedSong = tblViewPlaylistSong.getSelectionModel().getSelectedItem();
     Playlist selectedPlaylist = tblViewPlaylist.getSelectionModel().getSelectedItem();

        if (selectedSong !=null && selectedPlaylist != null ) {
            try {
                playlistModel.removeSongFromPlaylist(selectedPlaylist, selectedSong);
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }
    }

    public void btnClickCreatePlaylist(ActionEvent actionEvent) {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/dk/sea/mytunes/newPlaylist.fxml"));
            Parent root = fxmlLoader.load();

            PlaylistController controller = fxmlLoader.getController();
            controller.setPlaylistModel(playlistModel);

            Stage stage = new Stage();
            stage.setTitle("New Playlist");
            stage.setScene(new Scene(root));
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.show();
        } catch (Exception e) {
            displayError(e);
        }
    }

    @FXML
    public void btnClickMoveSongUp(ActionEvent actionEvent) {
        moveSelectedSong(-1);
    }

    @FXML
    public void btnClickMoveSongDown(ActionEvent actionEvent) {
        moveSelectedSong(1);
    }

    private void moveSelectedSong(int direction) {
        Playlist playlist = tblViewPlaylist.getSelectionModel().getSelectedItem();
        int index = tblViewPlaylistSong.getSelectionModel().getSelectedIndex();

        if (playlist == null || index < 0) {
            displayError(new Exception("Select a playlist and a song in it first"));
            return;
        }

        try {
            int newIndex = playlistModel.moveSong(playlist, index, direction);
            tblViewPlaylist.getSelectionModel().select(playlist);
            tblViewPlaylistSong.getSelectionModel().select(newIndex);
        } catch (Exception e) {
            displayError(e);
        }
    }

    @FXML
    public void btnClickDeletePlaylist(ActionEvent actionEvent) throws IOException {

        if (selectPlaylist == null) {
            displayError(new Exception("Select a playlist first"));
        }
        else {
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/dk/sea/mytunes/DeleteAccept.fxml"));
            Parent root = fxmlLoader.load();

            Stage stage = new Stage();
            stage.setTitle("Confirmation");
            stage.setScene(new Scene(root));
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.showAndWait();
            DeleteController controller = fxmlLoader.getController();

            if (controller.isConfirmed()) {
                try {
                    playlistModel.deletePlaylist(selectPlaylist);
                    tblViewPlaylist.getSelectionModel().clearSelection();

                } catch (Exception e) {
                    displayError(e);
                }

            }
        }
    }
}


