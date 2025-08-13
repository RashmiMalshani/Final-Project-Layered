package lk.ijse.myfinal.controller;


import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.MouseEvent;
import lk.ijse.myfinal.bo.BOFactory;
import lk.ijse.myfinal.bo.custom.impl.CashierBOImpl;
import lk.ijse.myfinal.dao.DAOFactory;
import lk.ijse.myfinal.dao.custom.impl.CashierDAOImpl;
import lk.ijse.myfinal.dto.CashierDTO;
import lk.ijse.myfinal.dto.tm.CashierTM;


import java.net.URL;
import java.sql.SQLException;
import java.util.Optional;
import java.util.ResourceBundle;

public class CashierpageController implements Initializable {
    public Button btnsave;
    public Button btnupdt;
    public Button bundle;
    public Button btnclr;

    public TableView<CashierTM> cashierTble;
    public TableColumn<CashierTM,Integer> colCashierId;
    public TableColumn<CashierTM,String> colName;
    public TableColumn<CashierTM,String> colContact;
    public TextField txtCashierID;
    public TextField txtName;
    public TextField txtContact;


//    private CashierDAOImpl cashierDAOImpl = (CashierDAOImpl) DAOFactory.getInstance().getDAO(DAOFactory.DAOTypes.CASHIER);

    private CashierBOImpl cashierBOImpl =(CashierBOImpl) BOFactory.getInstance().getBO(BOFactory.BOType.CASHIER);


    public void initialize(URL url, ResourceBundle resourceBundle) {
        colCashierId.setCellValueFactory(new PropertyValueFactory<>("cashierId"));
        colName.setCellValueFactory(new PropertyValueFactory<>("name"));
        colContact.setCellValueFactory(new PropertyValueFactory<>("contact"));



        try {
            resetPage();
        } catch (Exception e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Something went wrong!").show();
        }
    }

    public void loadTableData() throws SQLException, ClassNotFoundException {
        cashierTble.setItems(FXCollections.observableArrayList(
                cashierBOImpl.getAll()
                        .stream()
                        .map(cashierDTO -> new CashierTM(
                                cashierDTO.getCashierId(),
                                cashierDTO.getName(),
                                cashierDTO.getContact()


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
        int cashierId = Integer.parseInt(txtCashierID.getText());
        String name =String.valueOf(txtName.getText());
        String contact = String.valueOf(txtContact.getText());



        CashierDTO cashierDTO = new CashierDTO(
               cashierId,
                name,
                contact

        );
        try {
            boolean isSaved = cashierBOImpl.save(cashierDTO);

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
        int cashierId = Integer.parseInt(txtCashierID.getText());
        String name =String.valueOf(txtName.getText());
        String contact = String.valueOf(txtContact.getText());



        CashierDTO cashierDTO = new CashierDTO(
                cashierId,
                name,
                contact

        );
        try {
            boolean isUpdated = cashierBOImpl.update(cashierDTO);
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
            String cashierID = txtCashierID.getText();
            try {
                boolean isDeleted = cashierBOImpl.delete(cashierID);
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
        CashierTM selectedItem = (CashierTM) cashierTble.getSelectionModel().getSelectedItem();
        System.out.println(selectedItem);

        if (selectedItem != null) {
            txtCashierID.setText(String.valueOf(selectedItem.getCashierId()));
            txtName.setText(selectedItem.getName());
            txtContact.setText(selectedItem.getContact());


            btnsave.setDisable(true);
            btnupdt.setDisable(false);
            bundle.setDisable(false);
        }


    }
}


