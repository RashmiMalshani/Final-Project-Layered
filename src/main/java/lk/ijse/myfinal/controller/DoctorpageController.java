package lk.ijse.myfinal.controller;

import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.MouseEvent;
import lk.ijse.myfinal.bo.BOFactory;
import lk.ijse.myfinal.bo.custom.impl.DoctorBOImpl;
import lk.ijse.myfinal.dao.DAOFactory;
import lk.ijse.myfinal.dao.custom.impl.DoctorDAOImpl;
import lk.ijse.myfinal.dto.DoctorDTO;
import lk.ijse.myfinal.dto.tm.DoctorTM;


import java.net.URL;
import java.sql.SQLException;
import java.util.Optional;
import java.util.ResourceBundle;

public class DoctorpageController implements Initializable {
    public Button btnsave;
    public Button btndlt;
    public Button btnupdt;
    public Button btnclr;
    public TableView doctorTble;
    public TableColumn colDoctorId;
    public TableColumn colSpecialization;
    public TableColumn colName;
    public TableColumn colContact;
    public TextField txtName;
    public TextField txtContact;
    public TextField txtSpecializationid;
    public TextField txtDoctorId;

//    private DoctorDAOImpl doctorDAOImpl = (DoctorDAOImpl) DAOFactory.getInstance().getDAO(DAOFactory.DAOTypes.DOCTOR);

    private DoctorBOImpl doctorBOImpl = (DoctorBOImpl) BOFactory.getInstance().getBO(BOFactory.BOType.DOCTOR);

    public void initialize(URL url, ResourceBundle resourceBundle) {
        colDoctorId.setCellValueFactory(new PropertyValueFactory<>("doctorId"));
        colName.setCellValueFactory(new PropertyValueFactory<>("name"));
        colSpecialization.setCellValueFactory(new PropertyValueFactory<>("specialization"));
        colContact.setCellValueFactory(new PropertyValueFactory<>("contact"));



        try {
            resetPage();
        } catch (Exception e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Something went wrong!").show();
        }
    }

    public void loadTableData() throws SQLException, ClassNotFoundException {
        doctorTble.setItems(FXCollections.observableArrayList(
                doctorBOImpl.getAll()
                        .stream()
                        .map(doctorDTO -> new DoctorTM(
                                doctorDTO.getDoctorId(),
                                doctorDTO.getName(),
                                doctorDTO.getSpecialization(),
                                doctorDTO.getContact()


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
        int doctorId = Integer.parseInt(txtDoctorId.getText());
        String name =String.valueOf(txtName.getText());
        String specialization = String.valueOf(txtSpecializationid.getText());
        String contact = String.valueOf(txtContact.getText());



        DoctorDTO doctorDTO = new DoctorDTO(
                doctorId,
                name,
                specialization,
                contact

        );
        try {
            boolean isSaved = doctorBOImpl.save(doctorDTO);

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
        int doctorId = Integer.parseInt(txtDoctorId.getText());
        String name =String.valueOf(txtName.getText());
        String specialization = String.valueOf(txtSpecializationid.getText());
        String contact = String.valueOf(txtContact.getText());



        DoctorDTO doctorDTO = new DoctorDTO(
                doctorId,
                name,
                specialization,
                contact

        );
        try {
            boolean isUpdated = doctorBOImpl.update(doctorDTO);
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
            String doctorID = txtDoctorId.getText();
            try {
                boolean isDeleted = doctorBOImpl.delete(doctorID);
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
        DoctorTM selectedItem = (DoctorTM) doctorTble.getSelectionModel().getSelectedItem();
        System.out.println(selectedItem);

        if (selectedItem != null) {
            txtDoctorId.setText(String.valueOf(selectedItem.getDoctorId()));
            txtName.setText(selectedItem.getName());
            txtSpecializationid.setText(selectedItem.getName());
            txtContact.setText(selectedItem.getContact());


            btnsave.setDisable(true);
            btnupdt.setDisable(false);
            btndlt.setDisable(false);
        }


    }
}



