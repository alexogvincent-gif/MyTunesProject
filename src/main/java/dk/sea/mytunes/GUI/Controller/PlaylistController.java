package dk.sea.mytunes.GUI.Controller;

import dk.sea.mytunes.BLL.PlaylistManager;
import dk.sea.mytunes.GUI.Model.PlaylistModel;
import dk.sea.mytunes.GUI.Model.SongModel;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.stage.Modality;
import javafx.stage.Stage;

public class PlaylistController {
    private PlaylistModel playlistModel;
    public Button btnAddPlaylist;


    public void setPlaylistModel(PlaylistModel playlistModel) {
        this.playlistModel = playlistModel;
    }


    public void btnClickAddPlaylist(ActionEvent actionEvent) {

    }


    private void displayError(Throwable t) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Error");
        alert.setHeaderText(t.getMessage());
        alert.showAndWait();
    }
}
