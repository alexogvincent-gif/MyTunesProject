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

    private Song selectSong;

    private SongModel songModel;

    private PlaylistModel playlistModel;

    private Playlist selectPlaylist;

    private MediaPlayer currentPlayer;

    private Song playingSong;

    @FXML
    public Button btnMoveSongUp;

    @FXML
    public Button btnMoveSongDown;

    @FXML
    private ProgressBar progBar;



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

    // Vi laver en Alert, som vi kalder hvor vi fortæller hvilken type det skal være
    private void displayError(Throwable t) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Error");
        alert.setHeaderText(t.getMessage());
        alert.showAndWait();
    }

    public void btnClickAddSong(ActionEvent actionEvent) {
        //We load a new FXML window, as this is where we enter/add information about the song.
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/dk/sea/mytunes/newSong.fxml"));
            Parent root = fxmlLoader.load();
            /**
             * We call NewSongController and instruct it to set the controller for the song model. We invoke the method
             * down to the DAL layer, where the method is implemented.
             */
            NewSongController controller = fxmlLoader.getController();
            controller.setSongModel(songModel);

            /**
             * When loading the new window, we set up a Stage window that must be closed before the rest of the application can be used.
             * We assign it a title and specify which scene to load; in this example, it is `root`, which is defined further down in the method on line 165.
             * Finally, the window is displayed; if this is not possible, the program throws an error.
             */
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
        /**
         * First, we locate the Song, which resides in the Business Entity Layer, and then we specify our selection, referencing `tblViewSong` to identify the chosen item.
         * Next, we check if the selected song is not null (i.e., an item has indeed been selected); if so, a window is loaded.
         * For this, we utilize our `DeleteController`, which contains methods to handle the user's confirmation—whether to proceed with deleting the song or not.
         *
         */
        Song selectedSong = tblViewSong.getSelectionModel().getSelectedItem();
        if (selectedSong != null) {
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/dk/sea/mytunes/DeleteAccept.fxml"));
            Parent root = fxmlLoader.load();
            DeleteController controller = fxmlLoader.getController();

            Stage stage = new Stage();
            stage.setTitle("Confirmation");
            stage.setScene(new Scene(root));
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.showAndWait();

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

        /**
         * Here, we use the same type of method as in the other two cases: if a given item is true, we open a new window and utilize the controller that contains the relevant code.
         */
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
        // We tell the program where to find the file to be played, which it then returns.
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

                // When the song finishes, the progress bar resets and the next song in the playlist plays
            currentPlayer.setOnEndOfMedia(() -> {
                progBar.setProgress(0);
                playNext(); // Here, a method is called that selects the next song in the playlist table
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
     * Here, the next song in the playlist plays once the current song ends.
     * It locates the song that just finished playing, identified as 'selectSong' in the playlist table, and starts the next one.
     * Once there are no more songs left in the playlist, it stops playing.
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
        //If a song is playing at the given time, we use pause, which is a method available under
        //MediaPlayer
        if (currentPlayer != null && currentPlayer.getStatus() == MediaPlayer.Status.PLAYING) {
            currentPlayer.pause();
        }
    }

    @FXML
    public void btnClickAddSongToPlaylist(ActionEvent actionEvent) {
        /**
         * We select two items: a song and a playlist. We check that they are not null; otherwise, an error is thrown stating that both a song and a playlist must be selected.
         */
        Song song = tblViewSong.getSelectionModel().getSelectedItem();
        Playlist playlist = tblViewPlaylist.getSelectionModel().getSelectedItem();
        if (song == null || playlist == null) {
            displayError(new Exception("Select a song and a playlist first"));
            return;
        }
        try {
            /**
             * We retrieve the addSongToPlaylist method from playlistModel, which requires 2 inputs: playlist and song.
             */
            playlistModel.addSongToPlaylist(playlist, song);
        } catch (Exception e) {
            displayError(e);
        }
    }

    public void btnClickRemoveSongFromPlaylist(ActionEvent actionEvent) {
        /**
         * Just like the previous method, a song and a playlist are selected, after which it is checked whether they are valid.
         * If they are, `removeSongFromPlaylist` is called from `playlistModel`.
         * It receives the parameters `selectedPlaylist` and `selectedSong`.
         */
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
        /**
         * A new window is loaded, specifying which controller it should use;
         * it connects to the relevant controller and in this case, it's PlaylistController.
         * It also retrieves the necessary methods, which is why playlistModel is called.
         */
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
    public void btnClickDeletePlaylist(ActionEvent actionEvent) throws IOException {
        /**
         * Just like in DeleteSong, we check that the selected playlist != null,
         * after which we load a new FXML window where the action must be confirmed or declined.
         */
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

    @FXML
    //Helper method for MoveSelectedSong
    public void btnClickMoveSongUp(ActionEvent actionEvent) {
        moveSelectedSong(-1);

    }

    @FXML
    //Helper method for MoveSelectedSong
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



}


