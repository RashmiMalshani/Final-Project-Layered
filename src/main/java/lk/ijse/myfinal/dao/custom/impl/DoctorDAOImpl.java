package lk.ijse.myfinal.dao.custom.impl;

import lk.ijse.myfinal.Util.CrudUtil;
import lk.ijse.myfinal.dao.custom.DoctorDAO;
import lk.ijse.myfinal.dto.DoctorDTO;
import lk.ijse.myfinal.entity.Doctor;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class DoctorDAOImpl implements DoctorDAO {

    public boolean save(Doctor doctor) throws SQLException, ClassNotFoundException {
        return CrudUtil.execute("INSERT INTO Doctor (doctor_id,name,specialization,contact ) VALUES (?, ?, ?, ?)",
                doctor.getDoctorId(),
                doctor.getName(),
                doctor.getSpecialization(),
                doctor.getContact()
        );
    }

    public boolean update(Doctor doctor) throws SQLException, ClassNotFoundException {
        return CrudUtil.execute("UPDATE Doctor SET name = ?, specialization = ?,  contact = ? WHERE doctor_id = ?",
                doctor.getDoctorId(),
                doctor.getName(),
                doctor.getSpecialization(),
                doctor.getContact()
        );
    }

    public boolean delete(String doctor_id) throws SQLException, ClassNotFoundException {
        return CrudUtil.execute("DELETE FROM Doctor WHERE doctor_id = ?", doctor_id);
    }

    public ArrayList<Doctor> getAll() throws SQLException, ClassNotFoundException {
        ResultSet resultSet = CrudUtil.execute("SELECT * FROM doctor");
        ArrayList<Doctor> doctors = new ArrayList<>();

        while (resultSet.next()) {
            Doctor doctor = new Doctor(
                    resultSet.getInt(1),
                    resultSet.getString(2),
                    resultSet.getString(3),
                    resultSet.getString(4)


            );
            doctors.add(doctor);
        }
        return doctors;
    }

}
