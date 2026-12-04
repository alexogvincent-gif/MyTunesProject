package dk.sea.mytunes.GUI.Controller;


import javafx.event.ActionEvent;
import javafx.scene.control.Button;
import javafx.stage.Stage;

public class DeleteController {
private boolean confirmed;

    //2 methods that depend on whether confirmed is true or false, used in MyTunesController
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

    //getter
    public boolean isConfirmed() {
        return confirmed;
    }

}



