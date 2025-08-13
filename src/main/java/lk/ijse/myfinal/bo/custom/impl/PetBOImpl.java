package lk.ijse.myfinal.bo.custom.impl;

import lk.ijse.myfinal.Util.CrudUtil;
import lk.ijse.myfinal.bo.custom.PetBO;
import lk.ijse.myfinal.dao.DAOFactory;
import lk.ijse.myfinal.dao.custom.impl.PetDAOImpl;
import lk.ijse.myfinal.dto.PetDTO;
import lk.ijse.myfinal.entity.Pet;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class PetBOImpl implements PetBO {

    private PetDAOImpl petDAO = (PetDAOImpl) DAOFactory.getInstance().getDAO(DAOFactory.DAOTypes.PET);

    public boolean save(PetDTO petDTO) throws SQLException, ClassNotFoundException {
        Pet pet = new Pet(
                petDTO.getPetId(),
                petDTO.getName(),
                petDTO.getType(),
                petDTO.getBreed(),
                petDTO.getGender(),
                petDTO.getDob(),
                petDTO.getCustomerId());
       return petDAO.save(pet);
    }

    public boolean update(PetDTO petDTO) throws SQLException, ClassNotFoundException {
        Pet pet = new Pet(
                petDTO.getPetId(),
                petDTO.getName(),
                petDTO.getType(),
                petDTO.getBreed(),
                petDTO.getGender(),
                petDTO.getDob(),
                petDTO.getCustomerId());
       return petDAO.update(pet);
    }

    public boolean delete(String pet_id) throws SQLException, ClassNotFoundException {
        return petDAO.delete(pet_id);
    }

    public ArrayList<PetDTO> getAll() throws SQLException, ClassNotFoundException {
        ArrayList<PetDTO> petDTOS = new ArrayList<>();
        ArrayList<Pet> pets = petDAO.getAll();

        for (Pet pet : pets) {
            petDTOS.add(new PetDTO(
                    pet.getPetId(),
                    pet.getName(),
                    pet.getType(),
                    pet.getBreed(),
                    pet.getGender(),
                    pet.getDob(),
                    pet.getCustomerId()
            ));
        }
        return petDTOS;
    }
}
