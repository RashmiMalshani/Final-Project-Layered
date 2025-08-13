package lk.ijse.myfinal.dao.custom.impl;

import lk.ijse.myfinal.Util.CrudUtil;
import lk.ijse.myfinal.dao.custom.PetDAO;
import lk.ijse.myfinal.dto.PetDTO;
import lk.ijse.myfinal.entity.Pet;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class PetDAOImpl implements PetDAO {
    public boolean save(Pet pet) throws SQLException, ClassNotFoundException {
        return CrudUtil.execute("INSERT INTO Pet ( pet_id ,name,type,breed,gender,dob, ) VALUES (?, ?, ?, ?,?,?, ?)",
                pet.getPetId(),
                pet.getName(),
                pet.getType(),
                pet.getBreed(),
                pet.getGender(),
                pet.getDob(),
                pet.getCustomerId()
        );
    }

    public boolean update(Pet pet) throws SQLException, ClassNotFoundException {
        return CrudUtil.execute("UPDATE Pet SET name = ?, type = ?, breed = ?, gender = ?, dob = ?,customer_id = ? WHERE pet_id = ?",
                pet.getPetId(),
                pet.getName(),
                pet.getType(),
                pet.getBreed(),
                pet.getGender(),
                pet.getDob(),
                pet.getCustomerId()
        );
    }

    public boolean delete(String pet_id) throws SQLException, ClassNotFoundException {
        return CrudUtil.execute("DELETE FROM Pet WHERE pet_id = ?", pet_id);
    }

    public ArrayList<Pet> getAll() throws SQLException, ClassNotFoundException {
        ResultSet resultSet = CrudUtil.execute("SELECT * FROM pet");
        ArrayList<Pet> pets = new ArrayList<>();

        while (resultSet.next()){
            Pet pet = new Pet(
                    resultSet.getInt(1),
                    resultSet.getString(2),
                    resultSet.getString(3),
                    resultSet.getString(4),
                    resultSet.getString(5),
                    resultSet.getString(6),
                    resultSet.getInt(7)

            );
            pets.add(pet);
        }
        return pets;
    }
}
