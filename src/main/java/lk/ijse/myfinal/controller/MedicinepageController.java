package lk.ijse.myfinal.controller;

import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.MouseEvent;
import lk.ijse.myfinal.bo.BOFactory;
import lk.ijse.myfinal.bo.custom.impl.MedicineBOImpl;
import lk.ijse.myfinal.dao.DAOFactory;
import lk.ijse.myfinal.dao.custom.impl.MedicineDAOImpl;
import lk.ijse.myfinal.dto.MedicineDTO;
import lk.ijse.myfinal.dto.tm.MedicineTM;


import java.net.URL;
import java.sql.SQLException;
import java.util.Optional;
import java.util.ResourceBundle;

public class MedicinepageController implements Initializable {
    public Button btnsave;
    public Button btndlt;
    public Button btnupdt;
    public Button btnclr;

    public TableView medicineTble;
    public TableColumn colMedicineId;
    public TableColumn colName;
    public TableColumn colPrice;
    public TableColumn colDosage;;
    public TextField txtName;
    public TextField txtDosage;
    public TextField txtPrice;
    public TextField txtMedicineID;

//    private MedicineDAOImpl medicineDAOImpl = (MedicineDAOImpl) DAOFactory.getInstance().getDAO(DAOFactory.DAOTypes.MEDICINE);

    private MedicineBOImpl medicineBOImpl = (MedicineBOImpl) BOFactory.getInstance().getBO(BOFactory.BOType.MEDICINE);

    public void initialize(URL url, ResourceBundle resourceBundle) {
        colMedicineId.setCellValueFactory(new PropertyValueFactory<>("medicineId"));
        colName.setCellValueFactory(new PropertyValueFactory<>("name"));
        colDosage.setCellValueFactory(new PropertyValueFactory<>("dosage"));
        colPrice.setCellValueFactory(new PropertyValueFactory<>("price"));



        try {
            resetPage();
        } catch (Exception e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Something went wrong!").show();
        }
    }

    public void loadTableData() throws SQLException, ClassNotFoundException {
        medicineTble.setItems(FXCollections.observableArrayList(
                medicineBOImpl.getAll()
                        .stream()
                        .map(medicineDTO -> new MedicineDTO(
                                medicineDTO.getMedicineId(),
                                medicineDTO.getName(),
                                medicineDTO.getDosage(),
                                medicineDTO.getPrice()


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
        int medicineID = Integer.parseInt(txtMedicineID.getText());
        String name = txtName.getText();
        String dosage = String.valueOf(txtDosage.getText());
        Double price = Double.valueOf(txtPrice.getText());




            MedicineDTO medicineDTO = new MedicineDTO(
                medicineID,
                name,
                dosage,
                price


        );
        try {
            boolean isSaved = medicineBOImpl.save(medicineDTO);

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
        int medicineID = Integer.parseInt(txtMedicineID.getText());
        String name = txtName.getText();
        String dosage = String.valueOf(txtDosage.getText());
        Double price = Double.valueOf(txtPrice.getText());




        MedicineDTO medicineDTO = new MedicineDTO(
                medicineID,
                name,
                dosage,
                price


        );
        try {
            boolean isUpdated = medicineBOImpl.update(medicineDTO);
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
            String medicineID = txtMedicineID.getText();
            try {
                boolean isDeleted = medicineBOImpl.delete(medicineID);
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
        MedicineTM selectedItem = (MedicineTM) medicineTble.getSelectionModel().getSelectedItem();
        System.out.println(selectedItem);

        if (selectedItem != null) {
            txtMedicineID.setText(String.valueOf(selectedItem.getMedicineId()));
            txtName.setText(selectedItem.getName());
            txtDosage.setText(selectedItem.getDosage());
            txtPrice.setText(String.valueOf(Double.valueOf(selectedItem.getPrice())));




            btnsave.setDisable(true);
            btnupdt.setDisable(false);
            btndlt.setDisable(false);
        }


    }
}

