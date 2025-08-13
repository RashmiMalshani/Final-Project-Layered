package lk.ijse.myfinal.controller;

import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.MouseEvent;
import lk.ijse.myfinal.bo.BOFactory;
import lk.ijse.myfinal.bo.custom.impl.EmployeeBOImpl;
import lk.ijse.myfinal.dao.custom.impl.EmployeeDAOImpl;
import lk.ijse.myfinal.dto.EmployeeDTO;
import lk.ijse.myfinal.dto.tm.EmployeeTM;


import java.net.URL;
import java.sql.SQLException;
import java.util.Optional;
import java.util.ResourceBundle;

public class EmployeepageController implements Initializable {
    public Button btndlt;
    public Button btnupdt;
    public Button btnclr;
    public Button btnsave;
    public TableView employeeTble;
    public TableColumn colEmployeeId;
    public TableColumn colName;
    public TableColumn colAddress;
    public TableColumn colContact;
    public TextField txtName;
    public TextField txtAddress;
    public TextField txtContact;
    public TextField txtEmployeeID;

//    private EmployeeDAOImpl employeeDAOImpl = new EmployeeDAOImpl();

    private EmployeeBOImpl employeeBOImpl = (EmployeeBOImpl) BOFactory.getInstance().getBO(BOFactory.BOType.EMPLOYEE);

    public void initialize(URL url, ResourceBundle resourceBundle) {
        colEmployeeId.setCellValueFactory(new PropertyValueFactory<>("employeeId"));
        colName.setCellValueFactory(new PropertyValueFactory<>("name"));
        colAddress.setCellValueFactory(new PropertyValueFactory<>("address"));
        colContact.setCellValueFactory(new PropertyValueFactory<>("contact"));


        try {
            resetPage();
        } catch (Exception e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Something went wrong!").show();
        }
    }

    public void loadTableData() throws SQLException, ClassNotFoundException {
        employeeTble.setItems(FXCollections.observableArrayList(
                employeeBOImpl.getAll()
                        .stream()
                        .map(employeeDTO -> new EmployeeTM(
                                employeeDTO.getEmployeeId(),
                                employeeDTO.getName(),
                                employeeDTO.getAddress(),
                                employeeDTO.getContact()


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
        int employeeId = Integer.parseInt(txtEmployeeID.getText());
        String name = txtName.getText();
        String address = String.valueOf(txtAddress.getText());
        String contact = String.valueOf(txtContact.getText());



        EmployeeDTO employeeDTO = new EmployeeDTO(
                employeeId,
                name,
                address,
                contact


        );
        try {
            boolean isSaved = employeeBOImpl.save(employeeDTO);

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
        int employeeId = Integer.parseInt(txtEmployeeID.getText());
        String name = txtName.getText();
        String address = String.valueOf(txtAddress.getText());
        String contact = String.valueOf(txtContact.getText());



        EmployeeDTO employeeDTO = new EmployeeDTO(
                employeeId,
                name,
                address,
                contact

        );
        try {
            boolean isUpdated = employeeBOImpl.update(employeeDTO);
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
            String employeeID = txtEmployeeID.getText();
            try {
                boolean isDeleted = employeeBOImpl.delete(employeeID);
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
        EmployeeTM selectedItem = (EmployeeTM) employeeTble.getSelectionModel().getSelectedItem();
        System.out.println(selectedItem);

        if (selectedItem != null) {
            txtEmployeeID.setText(String.valueOf(selectedItem.getEmployeeId()));
            txtName.setText(selectedItem.getName());
            txtAddress.setText(selectedItem.getAddress());
            txtContact.setText(selectedItem.getContact());


            btnsave.setDisable(true);
            btnupdt.setDisable(false);
            btndlt.setDisable(false);
        }


    }
}


