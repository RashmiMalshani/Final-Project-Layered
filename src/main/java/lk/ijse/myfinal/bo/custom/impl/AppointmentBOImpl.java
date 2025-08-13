package lk.ijse.myfinal.bo.custom.impl;

import lk.ijse.myfinal.Util.CrudUtil;
import lk.ijse.myfinal.bo.custom.AppointmentBO;
import lk.ijse.myfinal.dao.DAOFactory;
import lk.ijse.myfinal.dao.custom.AppointmentDAO;
import lk.ijse.myfinal.dto.AppointmentDTO;
import lk.ijse.myfinal.entity.Appointment;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class AppointmentBOImpl implements AppointmentBO {
    private AppointmentDAO appointmentDAO = (AppointmentDAO) DAOFactory.getInstance().getDAO(DAOFactory.DAOTypes.APPOINTMENT);

    public boolean save(AppointmentDTO appointmentDTO) throws SQLException, ClassNotFoundException {
        Appointment appointment = new Appointment(appointmentDTO.getAppointmentId(), appointmentDTO.getDate(), appointmentDTO.getTime(), appointmentDTO.getPetId(), appointmentDTO.getDoctorId(), appointmentDTO.getOwnerId());
       return appointmentDAO.save(appointment);
    }

    public boolean update(AppointmentDTO appointmentDTO) throws SQLException, ClassNotFoundException {
        Appointment appointment =new Appointment(appointmentDTO.getAppointmentId(), appointmentDTO.getDate(), appointmentDTO.getTime(), appointmentDTO.getPetId(), appointmentDTO.getDoctorId(), appointmentDTO.getOwnerId());
        return appointmentDAO.update(appointment);
    }

    public boolean delete(String appointment_id) throws SQLException, ClassNotFoundException {
       return appointmentDAO.delete(appointment_id);
    }

    public ArrayList<AppointmentDTO> getAll() throws SQLException, ClassNotFoundException {
        ArrayList<Appointment> appointments =  appointmentDAO.getAll();
        ArrayList<AppointmentDTO> appointmentDTOs = new ArrayList<>();

        for (Appointment appointment : appointments) {
            appointmentDTOs.add(new AppointmentDTO(appointment.getAppointmentId(), appointment.getDate(), appointment.getTime(), appointment.getPetId(), appointment.getDoctorId(), appointment.getOwnerId()));
        }

        return appointmentDTOs;
    }

}
