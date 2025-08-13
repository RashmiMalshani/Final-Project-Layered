package lk.ijse.myfinal.bo.custom.impl;

import lk.ijse.myfinal.Util.CrudUtil;
import lk.ijse.myfinal.bo.custom.PredcriptionBO;
import lk.ijse.myfinal.dao.DAOFactory;
import lk.ijse.myfinal.dao.custom.PredcriptionDAO;
import lk.ijse.myfinal.dao.custom.impl.PredcriptionDAOImpl;
import lk.ijse.myfinal.dto.PrescriptionDTO;
import lk.ijse.myfinal.entity.Prescription;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class PredcriptionBOImpl implements PredcriptionBO {

    private PredcriptionDAOImpl predcriptionDAO = (PredcriptionDAOImpl) DAOFactory.getInstance().getDAO(DAOFactory.DAOTypes.PREDCRIPTION);

    public boolean save(PrescriptionDTO prescriptionDTO) throws SQLException, ClassNotFoundException {
        Prescription predcription = new Prescription(
                prescriptionDTO.getPrescriptionId(),
                prescriptionDTO.getPrescriptionDate(),
                prescriptionDTO.getPetId(),
                prescriptionDTO.getDoctorId(),
                prescriptionDTO.getMedicineId(),
                prescriptionDTO.getMedicineName(),
                prescriptionDTO.getDosage(),
                prescriptionDTO.getDuration());
        return predcriptionDAO.save(predcription);
    }

    public boolean update(PrescriptionDTO prescriptionDTO) throws SQLException, ClassNotFoundException {
        Prescription prescription = new Prescription(
                prescriptionDTO.getPrescriptionId(),
                prescriptionDTO.getPrescriptionDate(),
                prescriptionDTO.getPetId(),
                prescriptionDTO.getDoctorId(),
                prescriptionDTO.getMedicineId(),
                prescriptionDTO.getMedicineName(),
                prescriptionDTO.getDosage(),
                prescriptionDTO.getDuration());
       return predcriptionDAO.update(prescription);
    }

    public boolean delete(String prescription_id) throws SQLException, ClassNotFoundException {
       return predcriptionDAO.delete(prescription_id);
    }

    public ArrayList<PrescriptionDTO> getAll() throws SQLException, ClassNotFoundException {
        ArrayList<Prescription> prescriptions = predcriptionDAO.getAll();
        ArrayList<PrescriptionDTO> prescriptionDTOS = new ArrayList<>();
        for (Prescription prescription : prescriptions) {
            PrescriptionDTO prescriptionDTO = new PrescriptionDTO(
                    prescription.getPrescriptionId(),
                    prescription.getPrescriptionDate(),
                    prescription.getPetId(),
                    prescription.getDoctorId(),
                    prescription.getMedicineId(),
                    prescription.getMedicineName(),
                    prescription.getDosage(),
                    prescription.getDuration()
            );
            prescriptionDTOS.add(prescriptionDTO);
        }
        return prescriptionDTOS;
    }

}
