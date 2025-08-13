package lk.ijse.myfinal.bo;

import lk.ijse.myfinal.dto.AppointmentDTO;

import java.sql.SQLException;
import java.util.ArrayList;

public interface CrudBO<T> extends SuperBO {
    public boolean save(T dto) throws SQLException, ClassNotFoundException ;

    public boolean update(T dto) throws SQLException, ClassNotFoundException ;

    public boolean delete(String id) throws SQLException, ClassNotFoundException ;

    public ArrayList<T> getAll() throws SQLException, ClassNotFoundException ;

}
