package lk.ijse.myfinal.controller;

import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.MouseEvent;
import lk.ijse.myfinal.bo.BOFactory;
import lk.ijse.myfinal.bo.custom.impl.CustomerBOImpl;
import lk.ijse.myfinal.dao.DAOFactory;
import lk.ijse.myfinal.dao.custom.impl.CustomerDAOImpl;
import lk.ijse.myfinal.dto.CustomerDTO;
import lk.ijse.myfinal.dto.tm.CustomerTM;


import java.net.URL;
import java.sql.SQLException;
import java.util.Optional;
import java.util.ResourceBundle;

public class CustomerPagecontroller implements Initializable {
    public Button btnsave;
    public Button btndlt;
    public Button btnupdt;
    public Button btnclr;


    public TextField txtCustomerId;
    public TextField txtname;
    public TextField txtaddress;
    public TextField txtemail;
    public TextField txtcontact;

    public TableColumn<CustomerTM,Integer> colcustomerid;
    public TableColumn<CustomerTM,String> coladdress;
    public TableColumn<CustomerTM,String> colname;
    public TableColumn<CustomerTM,String> colemail;
    public TableColumn<CustomerTM,String> colcontacl;
    public TableView customerTble;

//  private CustomerDAOImpl customerDAOImpl =  (CustomerDAOImpl) DAOFactory.getInstance().getDAO(DAOFactory.DAOTypes.CUSTOMER);

    private CustomerBOImpl customerBOImpl = (CustomerBOImpl) BOFactory.getInstance().getBO(BOFactory.BOType.CUSTOMER);


    public void initialize(URL url, ResourceBundle resourceBundle) {
        colcustomerid.setCellValueFactory(new PropertyValueFactory<>("customerId"));
        coladdress.setCellValueFactory(new PropertyValueFactory<>("address"));
        colname.setCellValueFactory(new PropertyValueFactory<>("name"));
        coladdress.setCellValueFactory(new PropertyValueFactory<>("address"));
        colemail.setCellValueFactory(new PropertyValueFactory<>("email"));
        colcontacl.setCellValueFactory(new PropertyValueFactory<>("contact"));

        try {
            resetPage();
        } catch (Exception e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Something went wrong!").show();
        }
    }

    public void loadTableData() throws SQLException, ClassNotFoundException {
        customerTble.setItems(FXCollections.observableArrayList(
                customerBOImpl.getAll()
                        .stream()
                        .map(customerDTO -> new CustomerTM(
                                customerDTO.getCustomer_id(),
                                customerDTO.getAddress(),
                                customerDTO.getName(),
                                customerDTO.getEmail(),
                                customerDTO.getContact()

                        )).toList()
        ));
    }

    private void resetPage() {
        try {
            loadTableData();

//            btnsave.setDisable(false);
//            btndlt.setDisable(true);
//            btnupdt.setDisable(true);
//
//            txtname.setText(null);
//            txtaddress.setText(null);
//            txtemail.setText(null);
//            txtcontact.setText(null);


        } catch (Exception e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Something went wrong!").show();
        }
    }

    public void btnsaveOnAction(ActionEvent actionEvent) {
        System.out.println("Invoke save button");
        int customerID = Integer.parseInt(txtCustomerId.getText());
        String name = txtname.getText();
        String address = String.valueOf(txtaddress.getText());
        String email = String.valueOf(txtemail.getText());
        String contact = String.valueOf(txtcontact.getText());

        System.out.println("Customer name: " + name);
        System.out.println("Customer address: " + address);
        CustomerDTO customerDTO = new CustomerDTO(
                customerID,
                name,
                address,
                email,
                contact

        );

        System.out.println("Save Customer DTO:" + customerDTO);
        try {
            boolean isSaved = customerBOImpl.save(customerDTO);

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
        int customerID = Integer.parseInt(txtCustomerId.getText());
        String name = txtname.getText();
        String address = String.valueOf(txtaddress.getText());
        String email = String.valueOf(txtemail.getText());
        String contact = String.valueOf(txtcontact.getText());


        CustomerDTO customerDTO = new CustomerDTO(
                customerID,
                name,
                address,
                email,
                contact

        );
        try {
            boolean isUpdated = customerBOImpl.update(customerDTO);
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
            String cutomerID = txtCustomerId.getText();
            try {
                boolean isDeleted = customerBOImpl.delete(cutomerID);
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
        CustomerTM selectedItem = (CustomerTM) customerTble.getSelectionModel().getSelectedItem();
        System.out.println(selectedItem);

        if (selectedItem != null) {
            txtCustomerId.setText(String.valueOf(selectedItem.getCustomerId()));
            txtname.setText(selectedItem.getName());
            txtaddress.setText(selectedItem.getAddress());
            txtemail.setText(selectedItem.getEmail());
            txtcontact.setText(selectedItem.getContact());

            btnsave.setDisable(true);
            btnupdt.setDisable(false);
            btndlt.setDisable(false);
        }


    }
}
