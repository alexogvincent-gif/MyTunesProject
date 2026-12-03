package dk.sea.mytunes.GUI.Controller;

import dk.sea.mytunes.BE.Song;
import javafx.event.ActionEvent;
import javafx.scene.control.Button;
import javafx.stage.Stage;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class DeleteController {
private boolean confirmed;

    public void btnClickYes(ActionEvent actionEvent) {
        confirmed = true;

        Button source = (Button) actionEvent.getSource();
        Stage stage = (Stage) source.getScene().getWindow();
        stage.close();
    }

    public void btnClickNo(ActionEvent actionEvent) {
        confirmed = false;

        Button source = (Button) actionEvent.getSource();
        Stage stage = (Stage) source.getScene().getWindow();
        stage.close();

    }

    public boolean isConfirmed() {
        return confirmed;
    }

}



