package lk.ijse.myfinal.dao.custom.impl;

import lk.ijse.myfinal.Util.CrudUtil;
import lk.ijse.myfinal.dao.custom.PredcriptionDAO;
import lk.ijse.myfinal.dto.PrescriptionDTO;
import lk.ijse.myfinal.entity.Prescription;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class PredcriptionDAOImpl implements PredcriptionDAO {

    public boolean save(Prescription prescription) throws SQLException, ClassNotFoundException {
        return CrudUtil.execute("INSERT INTO Prescription ( prescription_id ,prescription_date,pet_id,doctor_id,medicine_id,medicine_name,dosage,duration ) VALUES (?, ?, ?, ?,?,?,?, ?)",
                prescription.getPrescriptionId(),
                prescription.getPrescriptionDate(),
                prescription.getPetId(),
                prescription.getMedicineId(),
                prescription.getMedicineName(),
                prescription.getDosage(),
                prescription.getDuration()
        );
    }

    public boolean update(Prescription prescription) throws SQLException, ClassNotFoundException {
        return CrudUtil.execute("UPDATE Prescription SET prescription_date = ?,  pet_id = ?, doctor_id = ?, medicine_id = ?,medicine_name=?,dosage=?,duration=? WHERE prescription_id = ?",
                prescription.getPrescriptionId(),
                prescription.getPrescriptionDate(),
                prescription.getPetId(),
                prescription.getMedicineId(),
                prescription.getMedicineName(),
                prescription.getDosage(),
                prescription.getDuration()
        );
    }

    public boolean delete(String prescription_id) throws SQLException, ClassNotFoundException {
        return CrudUtil.execute("DELETE FROM Prescription WHERE prescription_id = ?", prescription_id);
    }

    public ArrayList<Prescription> getAll() throws SQLException, ClassNotFoundException {
        ResultSet resultSet = CrudUtil.execute("SELECT * FROM prescription");
        ArrayList<Prescription> prescriptions = new ArrayList<>();

        while (resultSet.next()){
            Prescription prescription = new Prescription(
                    resultSet.getInt(1),
                    resultSet.getString(2),
                    resultSet.getInt(3),
                    resultSet.getInt(4),
                    resultSet.getInt(5),
                    resultSet.getString(6),
                    resultSet.getString(7),
                    resultSet.getString(8)

            );
            prescriptions.add(prescription);
        }
        return prescriptions;
    }

}
