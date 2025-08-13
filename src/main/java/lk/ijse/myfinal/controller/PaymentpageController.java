package lk.ijse.myfinal.controller;

import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.MouseEvent;
import lk.ijse.myfinal.bo.BOFactory;
import lk.ijse.myfinal.bo.custom.impl.PaymentBOImpl;
import lk.ijse.myfinal.dao.DAOFactory;
import lk.ijse.myfinal.dao.custom.impl.PaymentDAOImpl;
import lk.ijse.myfinal.dbConnection.DBConnection;
import lk.ijse.myfinal.dto.PaymentDTO;
import lk.ijse.myfinal.dto.tm.PaymentTM;


import java.net.URL;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.Optional;
import java.util.ResourceBundle;

public class PaymentpageController implements Initializable {
    public Button btndlt;
    public Button btnupdt;
    public Button btnclr;
    public Button btnsave;
    public TableView paymentTble;
    public TableColumn colPaymentId;
    public TableColumn colDate;
    public TableColumn colAmount;
    public TableColumn colPaymentMethod;
    public TableColumn colPaymentStatus;
    public TableColumn colCustomerId;
    public TableColumn colCashierId;
        public Label txtAmount;
    public Label txtPaymentMethod;
    public Label txtPaymentStatus;
    public Label txtCustomerId;
    public Label txtCashierId;
    public TextField txtDate;
    public TextField txtPaymentID;

//    private PaymentDAOImpl paymentDAOImpl = (PaymentDAOImpl) DAOFactory.getInstance().getDAO(DAOFactory.DAOTypes.PAYMENT);

    private PaymentBOImpl paymentBOImpl = (PaymentBOImpl) BOFactory.getInstance().getBO(BOFactory.BOType.PAYMENT);

    public Button btnGenarateReport;
    public TextField paymentField;
    public TextField methodfield;
    public TextField CustomerIDfield;
    public TextField statusfield;
    public TextField CashierIDfield;

    public void initialize(URL url, ResourceBundle resourceBundle) {
        colPaymentId.setCellValueFactory(new PropertyValueFactory<>("paymentId"));
        colDate.setCellValueFactory(new PropertyValueFactory<>("date"));
        colAmount.setCellValueFactory(new PropertyValueFactory<>("amount"));
        colPaymentMethod.setCellValueFactory(new PropertyValueFactory<>("paymentMethod"));
        colPaymentStatus.setCellValueFactory(new PropertyValueFactory<>("paymentStatus"));
        colCustomerId.setCellValueFactory(new PropertyValueFactory<>("customerId"));
        colCashierId.setCellValueFactory(new PropertyValueFactory<>("cashierId"));



        try {
            resetPage();
        } catch (Exception e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Something went wrong!").show();
        }
    }

    public void loadTableData() throws SQLException, ClassNotFoundException {
        paymentTble.setItems(FXCollections.observableArrayList(
                paymentBOImpl.getAll()
                        .stream()
                        .map(paymentDTO -> new PaymentTM(
                                paymentDTO.getPaymentId(),
                                paymentDTO.getDate(),
                                paymentDTO.getAmount(),
                                paymentDTO.getPaymentMethod(),
                                paymentDTO.getPaymentStatus(),
                                paymentDTO.getCustomerId(),
                                paymentDTO.getCashierId()

                        )).toList()
        ));
    }

    private void resetPage() {
        try {
            loadTableData();




        } catch (Exception e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Something went wrong!").show();
        }
    }

    public void btnsaveOnAction(ActionEvent actionEvent) {
        int paymentId = Integer.parseInt(txtPaymentID.getText());
        String date = txtDate.getText();
        Double amount = Double.valueOf(txtAmount.getText());
        String paymentMethod = String.valueOf(txtPaymentMethod.getText());
        String paymentStatus = String.valueOf(txtPaymentStatus.getText());
        int customerId = Integer.parseInt(txtCustomerId.getText());
        int cashierId = Integer.parseInt(txtCashierId.getText());



        PaymentDTO paymentDTO = new PaymentDTO(
                paymentId,
                date,
                amount,
                paymentMethod,
                paymentStatus,
                customerId,
                cashierId

        );
        try {
            boolean isSaved = paymentBOImpl.save(paymentDTO);

            if (isSaved) {
                resetPage();
                new Alert(Alert.AlertType.INFORMATION, "Saved").show();
            } else {
                new Alert(Alert.AlertType.ERROR, "Fail").show();
            }
        } catch (Exception e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Something went wrong").show();
        }
    }

    public void btnupdtOnAction(ActionEvent actionEvent) {
        int paymentId = Integer.parseInt(txtPaymentID.getText());
        String date = txtDate.getText();
        Double amount = Double.valueOf(txtAmount.getText());
        String paymentMethod = String.valueOf(txtPaymentMethod.getText());
        String paymentStatus = String.valueOf(txtPaymentStatus.getText());
        int customerId = Integer.parseInt(txtCustomerId.getText());
        int cashierId = Integer.parseInt(txtCashierId.getText());



        PaymentDTO paymentDTO = new PaymentDTO(
                paymentId,
                date,
                amount,
                paymentMethod,
                paymentStatus,
                customerId,
                cashierId

        );
        try {
            boolean isUpdated = paymentBOImpl.update(paymentDTO);
            if(isUpdated){
                resetPage();
                new Alert(Alert.AlertType.INFORMATION,"Updated").show();
            }else {
                new Alert(Alert.AlertType.ERROR,"Fail").show();
            }
        }catch (Exception e){
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR,"Something went wrong").show();
        }
    }

    public void btndltOnAction(ActionEvent actionEvent) {
        Alert alert = new Alert(
                Alert.AlertType.CONFIRMATION,
                "Are You Sure ? ",
                ButtonType.YES,
                ButtonType.NO
        );
        Optional<ButtonType> response = alert.showAndWait();

        if(response.isPresent() && response.get() == ButtonType.YES){
            String paymentID = txtPaymentID.getText();
            try {
                boolean isDeleted = paymentBOImpl.delete(paymentID);
                if(isDeleted){
                    resetPage();
                    new Alert(Alert.AlertType.INFORMATION,"Deleted").show();
                }else {
                    new Alert(Alert.AlertType.ERROR,"Fail").show();
                }
            }catch (Exception e){
                e.printStackTrace();
                new Alert(Alert.AlertType.ERROR,"Something went wrong").show();
            }
        }
    }


    public void btnclrOnAction(ActionEvent actionEvent) {
        resetPage();
    }

    public void getData(MouseEvent mouseEvent) {
        PaymentTM selectedItem = (PaymentTM) paymentTble.getSelectionModel().getSelectedItem();
        System.out.println(selectedItem);

        if (selectedItem != null) {
            txtPaymentID.setText(String.valueOf(selectedItem.getPaymentId()));
            txtDate.setText(selectedItem.getDate());
            paymentField.setText(String.valueOf(Double.valueOf(selectedItem.getAmount())));
            methodfield.setText(String.valueOf(selectedItem.getPaymentMethod()));
            statusfield.setText(String.valueOf(selectedItem.getPaymentStatus()));
            CustomerIDfield.setText(String.valueOf(selectedItem.getCustomerId()));
            CashierIDfield.setText(String.valueOf(selectedItem.getCashierId()));


            btnsave.setDisable(true);
            btnupdt.setDisable(false);
            btndlt.setDisable(false);
        }


    }

    public void btnGenarateReport(ActionEvent actionEvent) {
        try {
            Connection conn = DBConnection.getInstance().getConnection();
//            new Reportgenerator().generatePrescriptionItemReport(conn);
        } catch (Exception e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Failed to generate report!").show();
}
    }
}

