package lk.ijse.myfinal.controller;

import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.MouseEvent;
import lk.ijse.myfinal.bo.BOFactory;
import lk.ijse.myfinal.bo.custom.impl.SessionBOImpl;
import lk.ijse.myfinal.dao.DAOFactory;
import lk.ijse.myfinal.dao.custom.impl.SessionDAOImpl;
import lk.ijse.myfinal.dto.SessionDTO;
import lk.ijse.myfinal.dto.tm.SessionTM;


import java.net.URL;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.Optional;
import java.util.ResourceBundle;

public class SessionpageController implements Initializable {
    public Button btndlt;
    public Button btnupdt;
    public Button btnclr;
    public Button btnsave;
    public TableView sessionTble;
    public TableColumn colSessionId;
    public TableColumn colDate;
    public TableColumn colTime;
    public TableColumn colEmployeeId;
    public TableColumn colPetId;
    public TableColumn colAppointmentId;

    public TextField txtTime;

    public TextField txtEmployeeId;
    public TextField txtPetId;
    public TextField txtAppointmentId;
    public TextField txtSessionID;

//    private SessionDAOImpl sessionDAOImpl =(SessionDAOImpl) DAOFactory.getInstance().getDAO(DAOFactory.DAOTypes.SESSION);

    private SessionBOImpl sessionBOImpl = (SessionBOImpl) BOFactory.getInstance().getBO(BOFactory.BOType.SESSION);
    public DatePicker txtDate;

    public void initialize(URL url, ResourceBundle resourceBundle) {
        colSessionId.setCellValueFactory(new PropertyValueFactory<>("sessionId"));
        colDate.setCellValueFactory(new PropertyValueFactory<>("date"));
        colTime.setCellValueFactory(new PropertyValueFactory<>("time"));
        colEmployeeId.setCellValueFactory(new PropertyValueFactory<>("employeeId"));
        colPetId.setCellValueFactory(new PropertyValueFactory<>("petId"));
        colAppointmentId.setCellValueFactory(new PropertyValueFactory<>("appointmentId"));



        try {
            resetPage();
        } catch (Exception e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Something went wrong!").show();
        }
    }

    public void loadTableData() throws SQLException, ClassNotFoundException {
        sessionTble.setItems(FXCollections.observableArrayList(
                sessionBOImpl.getAll()
                        .stream()
                        .map(sessionDTO -> new SessionTM(
                                sessionDTO.getSessionId(),
                                sessionDTO.getDate(),
                                sessionDTO.getTime(),
                                sessionDTO.getEmployeeId(),
                                sessionDTO.getPetId(),
                                sessionDTO.getAppointmentId()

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
        int sessionId = Integer.parseInt(txtSessionID.getText());
        String date = String.valueOf(txtDate.getValue());
        String time = String.valueOf(txtTime.getText());
        int employeeId = Integer.parseInt(txtEmployeeId.getText());
        int petId = Integer.parseInt(txtPetId.getText());
        int appointmentId = Integer.parseInt(txtAppointmentId.getText());



        SessionDTO sessionDTO = new SessionDTO(
                sessionId,
                date,
                time,
                employeeId,
                petId,
                appointmentId

        );
        try {
            boolean isSaved = sessionBOImpl.save(sessionDTO);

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
        int sessionId = Integer.parseInt(txtSessionID.getText());
        String date = String.valueOf(txtDate.getValue());
        String time = String.valueOf(txtTime.getText());
        int employeeId = Integer.parseInt(txtEmployeeId.getText());
        int petId = Integer.parseInt(txtPetId.getText());
        int appointmentId = Integer.parseInt(txtAppointmentId.getText());

        SessionDTO sessionDTO = new SessionDTO(
                sessionId,
                date,
                time,
                employeeId,
                petId,
                appointmentId

        );
        try {
            boolean isUpdated = sessionBOImpl.update(sessionDTO);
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
            String sessionId = txtSessionID.getText();
            try {
                boolean isDeleted = sessionBOImpl.delete(sessionId);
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
        SessionTM selectedItem = (SessionTM) sessionTble.getSelectionModel().getSelectedItem();
        System.out.println(selectedItem);

        if (selectedItem != null) {
            txtSessionID.setText(String.valueOf(selectedItem.getSessionId()));
            txtDate.setValue(LocalDate.parse(selectedItem.getDate()));


            txtTime.setText(selectedItem.getTime());
            txtEmployeeId.setText(String.valueOf(selectedItem.getEmployeeId()));
            txtPetId.setText(String.valueOf(selectedItem.getPetId()));
            txtAppointmentId.setText(String.valueOf(selectedItem.getAppointmentId()));


            btnsave.setDisable(true);
            btnupdt.setDisable(false);
            btndlt.setDisable(false);
        }


    }
}
