package lk.ijse.myfinal.bo.custom.impl;

import lk.ijse.myfinal.Util.CrudUtil;
import lk.ijse.myfinal.bo.custom.DoctorBO;
import lk.ijse.myfinal.dao.DAOFactory;
import lk.ijse.myfinal.dao.custom.DoctorDAO;
import lk.ijse.myfinal.dto.DoctorDTO;
import lk.ijse.myfinal.entity.Doctor;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class DoctorBOImpl implements DoctorBO {

    private DoctorDAO doctorDAO = (DoctorDAO) DAOFactory.getInstance().getDAO(DAOFactory.DAOTypes.DOCTOR);

    public boolean save(DoctorDTO doctorDTO) throws SQLException, ClassNotFoundException {
        Doctor doctor = new Doctor(doctorDTO.getDoctorId(),doctorDTO.getName(),doctorDTO.getSpecialization(),doctorDTO.getContact());
      return doctorDAO.save(doctor);
    }

    public boolean update(DoctorDTO doctorDTO) throws SQLException, ClassNotFoundException {
        Doctor doctor = new Doctor(doctorDTO.getDoctorId(),doctorDTO.getName(),doctorDTO.getSpecialization(),doctorDTO.getContact());
       return doctorDAO.update(doctor);
    }

    public boolean delete(String doctor_id) throws SQLException, ClassNotFoundException {
        return doctorDAO.delete(doctor_id);
    }

    public ArrayList<DoctorDTO> getAll() throws SQLException, ClassNotFoundException {
        ArrayList<Doctor> doctors = doctorDAO.getAll();
        ArrayList<DoctorDTO> doctorDTOS = new ArrayList<>();

        for (Doctor doctor : doctors) {
            doctorDTOS.add(new DoctorDTO(doctor.getDoctorId(),doctor.getName(),doctor.getSpecialization(),doctor.getContact()));
        }
        return doctorDTOS;
    }

}
