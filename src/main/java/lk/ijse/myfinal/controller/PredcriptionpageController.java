package lk.ijse.myfinal.controller;

import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.MouseEvent;
import lk.ijse.myfinal.bo.BOFactory;
import lk.ijse.myfinal.bo.custom.impl.PredcriptionBOImpl;
import lk.ijse.myfinal.dao.DAOFactory;
import lk.ijse.myfinal.dao.custom.impl.PredcriptionDAOImpl;
import lk.ijse.myfinal.dto.PrescriptionDTO;
import lk.ijse.myfinal.dto.tm.PrescriptionTM;


import java.net.URL;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.Optional;
import java.util.ResourceBundle;

public class PredcriptionpageController implements Initializable {
    public Button btnsave;
    public Button btndlt;
    public Button btnupdt;
    public Button btnclr;

    public TableView prescriptionTble;
    public TableColumn colPrescriptionId;
    public TableColumn colDate;
    public TableColumn colPetId;
    public TableColumn colDoctorId;
    public TableColumn colMedicineId;
    public TableColumn colMedicineName;
    public TableColumn colDuration;
    public TableColumn colDosage;

    public TextField txtPetId;

    public TextField txtDoctorId;
    public TextField txtMedicineName;
    public TextField txtMedicineId;
    public TextField txtDosage;
    public TextField txtDuration;
    public TextField txtPrescriptionID;
    public DatePicker txtDate;

//   private PredcriptionDAOImpl predcriptionDAOImpl = (PredcriptionDAOImpl) DAOFactory.getInstance().getDAO(DAOFactory.DAOTypes.PREDCRIPTION);

     private PredcriptionBOImpl predcriptionBO = (PredcriptionBOImpl) BOFactory.getInstance().getBO(BOFactory.BOType.PRESCRIPTION);

    public void initialize(URL url, ResourceBundle resourceBundle) {
        colPrescriptionId.setCellValueFactory(new PropertyValueFactory<>("prescriptionId"));
        colDate.setCellValueFactory(new PropertyValueFactory<>("prescriptionDate"));
        colPetId.setCellValueFactory(new PropertyValueFactory<>("petId"));
        colDoctorId.setCellValueFactory(new PropertyValueFactory<>("doctorId"));
        colMedicineId.setCellValueFactory(new PropertyValueFactory<>("medicineId"));
        colMedicineName.setCellValueFactory(new PropertyValueFactory<>("medicineName"));
        colDosage.setCellValueFactory(new PropertyValueFactory<>("dosage"));
        colDuration.setCellValueFactory(new PropertyValueFactory<>("duration"));



        try {
            resetPage();
        } catch (Exception e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Something went wrong!").show();
        }
    }

    public void loadTableData() throws SQLException, ClassNotFoundException {
        prescriptionTble.setItems(FXCollections.observableArrayList(
                predcriptionBO.getAll()
                        .stream()
                        .map(prescriptionDTO -> new PrescriptionTM(
                                prescriptionDTO.getPrescriptionId(),
                                prescriptionDTO.getPrescriptionDate(),
                                prescriptionDTO.getPetId(),
                                prescriptionDTO.getDoctorId(),
                                prescriptionDTO.getMedicineId(),
                                prescriptionDTO.getMedicineName(),
                                prescriptionDTO.getDosage(),
                                prescriptionDTO.getDuration()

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

    public void btnsavepredOnAction(ActionEvent actionEvent) {
        int prescriptionId = Integer.parseInt(txtPrescriptionID.getText());
        String prescriptionDate = String.valueOf(txtDate.getValue());
        int petID = Integer.parseInt(txtPetId.getText());
        int doctorID = Integer.parseInt(txtDoctorId.getText());
        int medicineId = Integer.parseInt(txtMedicineId.getText());
        String medicineName =String.valueOf(txtMedicineName.getText());
        String dosage = String.valueOf(txtDosage.getText());
        String duration = String.valueOf(txtDuration.getText());



        PrescriptionDTO prescriptionDTO = new PrescriptionDTO(
                prescriptionId,
                prescriptionDate,
                petID,
                doctorID,
                medicineId,
                medicineName,
                dosage,
                duration

        );
        try {
            boolean isSaved = predcriptionBO.save(prescriptionDTO);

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

    public void btnupdtpred(ActionEvent actionEvent) {
        int prescriptionId = Integer.parseInt(txtPrescriptionID.getText());
        String prescriptionDate = String.valueOf(txtDate.getValue());
        int petID = Integer.parseInt(txtPetId.getText());
        int doctorID = Integer.parseInt(txtDoctorId.getText());
        int medicineId = Integer.parseInt(txtMedicineId.getText());
        String medicineName =String.valueOf(txtMedicineName.getText());
        String dosage = String.valueOf(txtDosage.getText());
        String duration = String.valueOf(txtDuration.getText());



        PrescriptionDTO prescriptionDTO = new PrescriptionDTO(
                prescriptionId,
                prescriptionDate,
                petID,
                doctorID,
                medicineId,
                medicineName,
                dosage,
                duration

        );
        try {
            boolean isUpdated = predcriptionBO.update(prescriptionDTO);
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

    public void btndltpred(ActionEvent actionEvent) {
        Alert alert = new Alert(
                Alert.AlertType.CONFIRMATION,
                "Are You Sure ? ",
                ButtonType.YES,
                ButtonType.NO
        );
        Optional<ButtonType> response = alert.showAndWait();

        if(response.isPresent() && response.get() == ButtonType.YES){
            String prescriptionID = txtPrescriptionID.getText();
            try {
                boolean isDeleted = predcriptionBO.delete(prescriptionID);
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


    public void btnclrpred(ActionEvent actionEvent) {
        resetPage();
    }

    public void getData(MouseEvent mouseEvent) {
        PrescriptionTM selectedItem = (PrescriptionTM) prescriptionTble.getSelectionModel().getSelectedItem();
        System.out.println(selectedItem);

        if (selectedItem != null) {
            txtPrescriptionID.setText(String.valueOf(selectedItem.getPrescriptionId()));
            txtDate.setValue(LocalDate.parse(selectedItem.getPrescriptionDate()));
            txtPetId.setText(String.valueOf(selectedItem.getPetId()));
            txtDoctorId.setText(String.valueOf(selectedItem.getDoctorId()));
            txtMedicineId.setText(String.valueOf(selectedItem.getMedicineId()));
            txtMedicineName.setText(String.valueOf(selectedItem.getMedicineName()));
            txtDosage.setText(String.valueOf(selectedItem.getDosage()));
            txtDuration.setText(String.valueOf(selectedItem.getDuration()));

            btnsave.setDisable(true);
            btnupdt.setDisable(false);
            btndlt.setDisable(false);
        }


    }
}

