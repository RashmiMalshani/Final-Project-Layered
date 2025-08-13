package lk.ijse.myfinal.dao.custom.impl;

import lk.ijse.myfinal.Util.CrudUtil;
import lk.ijse.myfinal.dao.custom.AppointmentDAO;
import lk.ijse.myfinal.dto.AppointmentDTO;
import lk.ijse.myfinal.entity.Appointment;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class AppointmentDAOImpl implements AppointmentDAO {
    public boolean save(Appointment appointment) throws SQLException, ClassNotFoundException {
        return CrudUtil.execute("INSERT INTO Appointment ( appointment_id ,date,time,pet_id,doctor_id,owner_id ) VALUES (?, ?, ?, ?,?, ?)",
                appointment.getAppointmentId(),
                appointment.getDate(),
                appointment.getTime(),
                appointment.getPetId(),
                appointment.getDoctorId(),
                appointment.getOwnerId()
        );
    }

    public boolean update(Appointment appointment) throws SQLException, ClassNotFoundException {
        return CrudUtil.execute("UPDATE Appointment SET date = ?, time = ?, pet_id = ?, owner_id = ?, doctor_id = ? WHERE appointment_id = ?",
                appointment.getAppointmentId(),
                appointment.getDate(),
                appointment.getTime(),
                appointment.getPetId(),
                appointment.getDoctorId(),
                appointment.getOwnerId()
        );
    }

    public boolean delete(String appointment_id) throws SQLException, ClassNotFoundException {
        return CrudUtil.execute("DELETE FROM Appointment WHERE appointment_id = ?", appointment_id);
    }

    public ArrayList<Appointment> getAll() throws SQLException, ClassNotFoundException {
        ResultSet resultSet = CrudUtil.execute("SELECT * FROM appointment");
        ArrayList<Appointment> appointments = new ArrayList<>();

        while (resultSet.next()){
            Appointment appointment = new Appointment(
                    resultSet.getInt(1),
                    resultSet.getString(2),
                    resultSet.getString(3),
                    resultSet.getInt(4),
                    resultSet.getInt(5),
                    resultSet.getInt(5)

            );
            appointments.add(appointment);
        }
        return appointments;
    }

}
