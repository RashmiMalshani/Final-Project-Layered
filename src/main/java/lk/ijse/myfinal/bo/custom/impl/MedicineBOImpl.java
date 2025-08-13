package lk.ijse.myfinal.bo.custom.impl;

import lk.ijse.myfinal.Util.CrudUtil;
import lk.ijse.myfinal.bo.custom.MedicineBO;
import lk.ijse.myfinal.dao.DAOFactory;
import lk.ijse.myfinal.dao.custom.impl.MedicineDAOImpl;
import lk.ijse.myfinal.dto.MedicineDTO;
import lk.ijse.myfinal.entity.Medicine;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class MedicineBOImpl implements MedicineBO {

    private MedicineDAOImpl medicineDAO = (MedicineDAOImpl) DAOFactory.getInstance().getDAO(DAOFactory.DAOTypes.MEDICINE);

    public boolean save(MedicineDTO medicineDTO) throws SQLException, ClassNotFoundException {
        Medicine medicine = new Medicine(
                medicineDTO.getMedicineId(),
                medicineDTO.getName(),
                medicineDTO.getDosage(),
                medicineDTO.getPrice()
        );
       return medicineDAO.save(medicine);
    }

    public boolean update(MedicineDTO medicineDTO) throws SQLException, ClassNotFoundException {
        Medicine medicine = new Medicine(
                medicineDTO.getMedicineId(),
                medicineDTO.getName(),
                medicineDTO.getDosage(),
                medicineDTO.getPrice()
        );
      return medicineDAO.update(medicine);
    }

    public boolean delete(String medicine_id) throws SQLException, ClassNotFoundException {
        return medicineDAO.delete(medicine_id);
    }

    public ArrayList<MedicineDTO> getAll() throws SQLException, ClassNotFoundException {
        ArrayList<Medicine> medicines = medicineDAO.getAll();
        ArrayList<MedicineDTO> medicineDTOS = new ArrayList<>();
        for (Medicine medicine : medicines) {
            medicineDTOS.add(new MedicineDTO(
                    medicine.getMedicineId(),
                    medicine.getName(),
                    medicine.getDosage(),
                    medicine.getPrice()
            ));
        }
        return medicineDTOS;
    }


}
