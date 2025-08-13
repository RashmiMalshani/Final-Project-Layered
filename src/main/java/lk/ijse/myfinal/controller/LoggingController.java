package lk.ijse.myfinal.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;

import java.io.IOException;

public class LoggingController {

    public TextField fxusername;
    public TextField fxpassword;
    public AnchorPane dashboardAnchorID;

    public void onactionlogin(ActionEvent actionEvent) throws IOException {

        String username = "Rashmi";
        String password = "1234";

        String txtUserName = fxusername.getText();
        String txtPassword = fxpassword.getText();


        if (username.equals(txtUserName) && password.equals(txtPassword)) {
            new Alert(Alert.AlertType.INFORMATION, "Logging Succesfully").show();
            loader("/view/homePage.fxml");

        } else {
            new Alert(Alert.AlertType.INFORMATION, "Logging Unsuccesfully").show();
        }
    }

    public void loader(String path){
        try{
            dashboardAnchorID.getChildren().clear();
            AnchorPane pane  = FXMLLoader.load(getClass().getResource(path));

            pane.prefWidthProperty().bind(dashboardAnchorID.widthProperty());
            pane.prefHeightProperty().bind(dashboardAnchorID.heightProperty());

            dashboardAnchorID.getChildren().add(pane);
        } catch (Exception e){
            new  Alert(Alert.AlertType.ERROR , "Error");
        }
    }
}
