package lk.ijse.myfinal.controller;

import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.MouseEvent;
import lk.ijse.myfinal.bo.BOFactory;
import lk.ijse.myfinal.bo.custom.impl.PetBOImpl;
import lk.ijse.myfinal.dao.DAOFactory;
import lk.ijse.myfinal.dao.custom.impl.PetDAOImpl;
import lk.ijse.myfinal.dto.PetDTO;
import lk.ijse.myfinal.dto.tm.PetTM;


import java.net.URL;
import java.sql.SQLException;
import java.util.Optional;
import java.util.ResourceBundle;

public class PetpageController implements Initializable {
    public Button btnsave;
    public Button btnupdt;
    public Button btndlt;
    public Button btnclr;
    public TableView petTble;
    public TableColumn colPetId;
    public TableColumn colName;
    public TableColumn colBreed;
    public TableColumn colType;
    public TableColumn colGender;
    public TableColumn coldob;
    public TableColumn colCustomerId;

    public TextField txtName;
    public TextField txtType;
    public TextField txtBreed;
    public TextField txtGender;
    public TextField txtdob;
    public TextField txtCustomerId;
    public TextField txtPetID;

//    private PetDAOImpl petDAOImpl =(PetDAOImpl) DAOFactory.getInstance().getDAO(DAOFactory.DAOTypes.PET);

    private PetBOImpl petBOImpl = (PetBOImpl) BOFactory.getInstance().getBO(BOFactory.BOType.PET);

    public void initialize(URL url, ResourceBundle resourceBundle) {
        colPetId.setCellValueFactory(new PropertyValueFactory<>("petId"));
        colName.setCellValueFactory(new PropertyValueFactory<>("name"));
        colType.setCellValueFactory(new PropertyValueFactory<>("type"));
        colBreed.setCellValueFactory(new PropertyValueFactory<>("breed"));
        colGender.setCellValueFactory(new PropertyValueFactory<>("gender"));
        coldob.setCellValueFactory(new PropertyValueFactory<>("dob"));
        colCustomerId.setCellValueFactory(new PropertyValueFactory<>("customerId"));



        try {
            resetPage();
        } catch (Exception e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Something went wrong!").show();
        }
    }

    public void loadTableData() throws SQLException, ClassNotFoundException {
        petTble.setItems(FXCollections.observableArrayList(
                petBOImpl.getAll()
                        .stream()
                        .map(petDTO -> new PetTM(
                                petDTO.getPetId(),
                                petDTO.getName(),
                                petDTO.getType(),
                                petDTO.getBreed(),
                                petDTO.getGender(),
                                petDTO.getDob(),
                                petDTO.getCustomerId()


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
        int petId = Integer.parseInt(txtPetID.getText());
        String name = txtName.getText();
        String type = String.valueOf(txtType.getText());
        String breed = String.valueOf(txtBreed.getText());
        String gender = String.valueOf(txtGender.getText());
        String dob = String.valueOf(txtdob.getText());
        int customerId = Integer.parseInt(txtCustomerId.getText());



        PetDTO petDTO = new PetDTO(
                petId,
                name,
                type,
                breed,
                gender,
                dob,
                customerId

        );
        try {
            boolean isSaved = petBOImpl.save(petDTO);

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
        int petId = Integer.parseInt(txtPetID.getText());
        String name = txtName.getText();
        String type = String.valueOf(txtType.getText());
        String breed = String.valueOf(txtBreed.getText());
        String gender = String.valueOf(txtGender.getText());
        String dob = String.valueOf(txtdob.getText());
        int customerId = Integer.parseInt(txtCustomerId.getText());



        PetDTO petDTO = new PetDTO(
                petId,
                name,
                type,
                breed,
                gender,
                dob,
                customerId

        );
        try {
            boolean isUpdated = petBOImpl.update(petDTO);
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
            String petID = txtPetID.getText();
            try {
                boolean isDeleted = petBOImpl.delete(petID);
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
        PetTM selectedItem = (PetTM) petTble.getSelectionModel().getSelectedItem();
        System.out.println(selectedItem);

        if (selectedItem != null) {
            txtPetID.setText(String.valueOf(selectedItem.getPetId()));
            txtName.setText(selectedItem.getName());
            txtType.setText(selectedItem.getType());
            txtBreed.setText(selectedItem.getBreed());
            txtGender.setText(selectedItem.getGender());
            txtdob.setText(selectedItem.getDob());
            txtCustomerId.setText(String.valueOf(selectedItem.getCustomerId()));





            btnsave.setDisable(true);
            btnupdt.setDisable(false);
            btndlt.setDisable(false);


        }


    }
}
