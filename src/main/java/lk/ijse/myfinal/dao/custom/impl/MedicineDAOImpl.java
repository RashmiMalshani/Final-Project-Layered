package lk.ijse.myfinal.dao.custom.impl;

import lk.ijse.myfinal.Util.CrudUtil;
import lk.ijse.myfinal.dao.custom.MedicineDAO;
import lk.ijse.myfinal.dto.MedicineDTO;
import lk.ijse.myfinal.entity.Medicine;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class MedicineDAOImpl implements MedicineDAO {

    public boolean save(Medicine medicine) throws SQLException, ClassNotFoundException {
        return CrudUtil.execute("INSERT INTO Medicine ( medicine_id ,name,dosage,price ) VALUES (?, ?, ?, ?)",
                medicine.getMedicineId(),
                medicine.getName(),
                medicine.getDosage(),
                medicine.getPrice()
        );
    }

    public boolean update(Medicine medicine) throws SQLException, ClassNotFoundException {
        return CrudUtil.execute("UPDATE Medicine SET name = ?, dosage = ?, price = ? WHERE medicine_id = ?",
                medicine.getMedicineId(),
                medicine.getName(),
                medicine.getDosage(),
                medicine.getPrice()
        );
    }

    public boolean delete(String medicine_id) throws SQLException, ClassNotFoundException {
        return CrudUtil.execute("DELETE FROM Medicine WHERE medicine_id = ?", medicine_id);
    }

    public ArrayList<Medicine> getAll() throws SQLException, ClassNotFoundException {
        ResultSet resultSet = CrudUtil.execute("SELECT * FROM medicine");
        ArrayList<Medicine> medicines = new ArrayList<>();

        while (resultSet.next()){
            Medicine medicine = new Medicine(
                    resultSet.getInt(1),
                    resultSet.getString(2),
                    resultSet.getString(3),
                    resultSet.getDouble(4)


            );
            medicines.add(medicine);
        }
        return medicines;
    }


}
