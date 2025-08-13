package lk.ijse.myfinal.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Alert;
import javafx.scene.layout.AnchorPane;

import java.io.IOException;

public class HomePageController {
    public AnchorPane ancMainContainer;

    public void btncustomer(ActionEvent actionEvent) {
        navigateTo("/view/CustomerPage.fxml");
    }

    public void btnappoinment(ActionEvent actionEvent) throws IOException {
//        navigateTo("view/AppoinmentPage.fxml");
        /*ancMainContainer.getChildren().clear();
        AnchorPane load = FXMLLoader.load(getClass().getResource("/view/AppoinmentPage.fxml"));
        ancMainContainer.getChildren().add(load);*/
        navigateTo("/view/AppoinmentPage.fxml");
    }

    public void btncashier(ActionEvent actionEvent) {
        navigateTo("/view/CashierPage.fxml");
    }

    public void btndoctor(ActionEvent actionEvent) {
        navigateTo("/view/DoctorPage.fxml");
    }

    public void btnemployee(ActionEvent actionEvent) {
        navigateTo("/view/employeePage.fxml");
    }

    public void btnpayment(ActionEvent actionEvent) {
        navigateTo("/view/PaymentPage.fxml");
    }

    public void btnmedicine(ActionEvent actionEvent) {
        navigateTo("/view/MedicinePage.fxml");
    }

    public void btnpet(ActionEvent actionEvent) {
        navigateTo("/view/PetPage.fxml");
    }

    public void btnpredcription(ActionEvent actionEvent) {
        navigateTo("/view/PedcriptionPage.fxml");
    }

    public void btnsession(ActionEvent actionEvent) {
        navigateTo("/view/SessionPage.fxml");
    }


    private void navigateTo(String path) {
        try {
            ancMainContainer.getChildren().clear();

            AnchorPane anchorPane = FXMLLoader.load(getClass().getResource(path));

            // Set all anchors to 0 to make it fill the parent container
           anchorPane.prefWidthProperty().bind(ancMainContainer.widthProperty());
           anchorPane.prefHeightProperty().bind(ancMainContainer.widthProperty());

            ancMainContainer.getChildren().add(anchorPane);
        } catch (Exception e) {
            new Alert(Alert.AlertType.ERROR, "Page not found..!").show();
            e.printStackTrace();
        }
    }


}
