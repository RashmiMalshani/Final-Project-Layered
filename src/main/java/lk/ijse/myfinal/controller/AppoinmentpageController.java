package lk.ijse.myfinal.controller;

import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.MouseEvent;
import lk.ijse.myfinal.bo.BOFactory;
import lk.ijse.myfinal.bo.custom.impl.AppointmentBOImpl;
import lk.ijse.myfinal.dao.DAOFactory;
import lk.ijse.myfinal.dao.custom.impl.AppointmentDAOImpl;
import lk.ijse.myfinal.dto.AppointmentDTO;
import lk.ijse.myfinal.dto.tm.AppointmentTM;


import java.net.URL;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;
import java.util.Optional;
import java.util.ResourceBundle;

public class AppoinmentpageController implements Initializable {
    public TableView<AppointmentTM> AppointmentTble;
    public TableColumn<AppointmentTM , String> colAppointmentId;
    public TableColumn<AppointmentTM, LocalDate> ColDate;
    public TableColumn<AppointmentTM, Integer> colPetId;
    public TableColumn<AppointmentTM, String> ColTime;
    public TableColumn<AppointmentTM, Integer> coclDoctorId;
    public TableColumn<AppointmentTM, Integer> colOwnerId;

    public TextField txtTime;
    public TextField txtPetid;
    public TextField txtDoctoerid;
    public TextField txtOwnerid;
    public TextField txtAppointmentId;
    public DatePicker pickerdate;


    public Button btnSave;
    public Button btnDelete;
    public Button btnUpdate;
    public Button btnClear;

//   private AppointmentDAOImpl appointmentDAOimpl = (AppointmentDAOImpl) DAOFactory.getInstance().getDAO(DAOFactory.DAOTypes.APPOINTMENT);

private AppointmentBOImpl appointmentBOimpl = (AppointmentBOImpl) BOFactory.getInstance().getBO(BOFactory.BOType.APPOINTMENT);
    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        colAppointmentId.setCellValueFactory(new PropertyValueFactory<>("appointmentId"));
        ColDate.setCellValueFactory(new PropertyValueFactory<>("date"));
        ColTime.setCellValueFactory(new PropertyValueFactory<>("time"));
        colPetId.setCellValueFactory(new PropertyValueFactory<>("petId"));
        colOwnerId.setCellValueFactory(new PropertyValueFactory<>("ownerId"));
        coclDoctorId.setCellValueFactory(new PropertyValueFactory<>("doctorId"));

        try {
            resetPage();
        } catch (Exception e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Something went wrong!").show();
        }
    }

    public void loadTableData() throws SQLException, ClassNotFoundException {
        AppointmentTble.setItems(FXCollections.observableArrayList(
                appointmentBOimpl.getAll()
                        .stream()
                        .map(dto -> new AppointmentTM(
                                dto.getAppointmentId(),
                                Date.from(LocalDate.parse(dto.getDate()).atStartOfDay(ZoneId.systemDefault()).toInstant()),
                                dto.getTime(),
                                dto.getPetId(),
                                dto.getDoctorId(),
                                dto.getOwnerId()
                        ))
                        .toList()
        ));
    }

    private void resetPage() {
        try {
            loadTableData();
            txtAppointmentId.clear();
            txtTime.clear();
            txtPetid.clear();
            txtDoctoerid.clear();
            txtOwnerid.clear();
            pickerdate.setValue(null);

            btnSave.setDisable(false);
            btnUpdate.setDisable(true);
            btnUpdate.setDisable(true);
        } catch (Exception e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Something went wrong!").show();
        }
    }

    public void btnsaveappOnAction(ActionEvent actionEvent) throws SQLException, ClassNotFoundException {
            int appointmentId = Integer.parseInt(txtAppointmentId.getText());
            LocalDate localDate = pickerdate.getValue();
            String time = txtTime.getText();
            int petID = Integer.parseInt(txtPetid.getText());
            int doctorID = Integer.parseInt(txtDoctoerid.getText());
            int ownerID = Integer.parseInt(txtOwnerid.getText());

            AppointmentDTO appointmentDTO = new AppointmentDTO(
                    appointmentId,
                    String.valueOf(localDate),
                    time,
                    petID,
                    doctorID,
                    ownerID
            );

           try {
                boolean isSaved = appointmentBOimpl.save(appointmentDTO);
                if (isSaved){
                    loadTableData();
                    new Alert(Alert.AlertType.ERROR , "Appointment save successfully ");
                }else {
                    new Alert(Alert.AlertType.ERROR , "Failed to save Appointment");
                }
           } catch (Exception e) {
               e.printStackTrace();
               new Alert(Alert.AlertType.ERROR , "Fail to save Appointment");
           }

    }

    public void btnupdtappOnAction(ActionEvent actionEvent) {
            int appointmentId = Integer.parseInt(txtAppointmentId.getText());
            LocalDate localDate = pickerdate.getValue();
            String time = txtTime.getText();
            int petID = Integer.parseInt(txtPetid.getText());
            int doctorID = Integer.parseInt(txtDoctoerid.getText());
            int ownerID = Integer.parseInt(txtOwnerid.getText());

            AppointmentDTO appointmentDTO = new AppointmentDTO(
                    appointmentId,
                    String.valueOf(localDate),
                    time,
                    petID,
                    doctorID,
                    ownerID
            );
             try {
                 boolean isUpdated = appointmentBOimpl.update(appointmentDTO);
                 if (isUpdated){
                     loadTableData();
                     new Alert(Alert.AlertType.ERROR , "Appointment update successfully");
                 }else {
                     new Alert(Alert.AlertType.ERROR , "Fail to update appointment");
                 }
             } catch (Exception e) {
                 e.printStackTrace();
                 new Alert(Alert.AlertType.ERROR , "Fail to update Appointment");
             }
    }

    public void btndltappOnAction(ActionEvent actionEvent) {
        Alert alert = new Alert(
                Alert.AlertType.CONFIRMATION,
                "Are You Sure?",
                ButtonType.YES,
                ButtonType.NO
        );
        Optional<ButtonType> response = alert.showAndWait();

        if (response.isPresent() && response.get() == ButtonType.YES) {
            String appointmentId = txtAppointmentId.getText();
            try {
                boolean isDeleted = appointmentBOimpl.delete(appointmentId);
                if (isDeleted) {
                    resetPage();
                    new Alert(Alert.AlertType.INFORMATION, "Deleted").show();
                } else {
                    new Alert(Alert.AlertType.ERROR, "Delete Failed").show();
                }
            } catch (Exception e) {
                e.printStackTrace();
                new Alert(Alert.AlertType.ERROR, "Something went wrong").show();
            }
        }
    }

    public void btnclrappOnActioon(ActionEvent actionEvent) {
        resetPage();
    }

    public void getData(MouseEvent mouseEvent) {
        AppointmentTM selectedItem = AppointmentTble.getSelectionModel().getSelectedItem();

        if (selectedItem != null) {
            txtAppointmentId.setText(String.valueOf(selectedItem.getAppointmentId()));
            txtTime.setText(selectedItem.getTime());
            txtPetid.setText(String.valueOf(selectedItem.getPetId()));
            txtDoctoerid.setText(String.valueOf(selectedItem.getDoctorId()));
            txtOwnerid.setText(String.valueOf(selectedItem.getOwnerId()));
            pickerdate.setValue(selectedItem.getDate().toInstant().atZone(ZoneId.systemDefault()).toLocalDate());

            btnSave.setDisable(true);
            btnUpdate.setDisable(false);
            btnDelete.setDisable(false);
        }
    }
}
