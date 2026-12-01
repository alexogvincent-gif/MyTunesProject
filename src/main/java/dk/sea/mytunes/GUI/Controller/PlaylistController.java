package dk.sea.mytunes.GUI.Controller;

import dk.sea.mytunes.BE.Playlist;
import dk.sea.mytunes.BLL.PlaylistManager;
import dk.sea.mytunes.GUI.Model.PlaylistModel;
import dk.sea.mytunes.GUI.Model.SongModel;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.util.List;

public class PlaylistController {
    private PlaylistModel playlistModel;
    public Button btnAddPlaylist;
    public TextField txtPlaylistTitle;


    public void setPlaylistModel(PlaylistModel playlistModel) {
        this.playlistModel = playlistModel;
    }


    public void btnClickAddPlaylist(ActionEvent actionEvent) {
        Button source = (Button) actionEvent.getSource();
        Stage stage = (Stage) source.getScene().getWindow();
        stage.close();


        if (!txtPlaylistTitle.getText().isEmpty()){
        try {
            Playlist newPlaylist = new Playlist(-1,txtPlaylistTitle.getText(), List.of());
            playlistModel.createPlaylist(newPlaylist.getName());

        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        }

    }

    private void displayError(Throwable t) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Error");
        alert.setHeaderText(t.getMessage());
        alert.showAndWait();
    }
}
