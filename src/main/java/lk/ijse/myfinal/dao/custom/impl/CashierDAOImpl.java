package lk.ijse.myfinal.dao.custom.impl;

import lk.ijse.myfinal.Util.CrudUtil;
import lk.ijse.myfinal.dao.custom.CashierDAO;
import lk.ijse.myfinal.dto.CashierDTO;
import lk.ijse.myfinal.entity.Cashier;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class CashierDAOImpl implements CashierDAO {
    public boolean save(Cashier cashier) throws SQLException, ClassNotFoundException {
        return CrudUtil.execute(
                "INSERT INTO cashier (cashier_id, name, contact) VALUES (?, ?, ?)",
                cashier.getCashierId(),
                cashier.getName(),
                cashier.getContact()
        );
    }

    public boolean update(Cashier cashier) throws SQLException, ClassNotFoundException {
        return CrudUtil.execute(
                "UPDATE cashier SET name = ?, contact = ? WHERE cashier_id = ?",
                cashier.getName(),
                cashier.getContact(),
                cashier.getCashierId()
        );
    }

    public boolean delete(String cashierId) throws SQLException, ClassNotFoundException {
        return CrudUtil.execute("DELETE FROM cashier WHERE cashier_id = ?", cashierId);
    }

    public  ArrayList<Cashier> getAll() throws SQLException, ClassNotFoundException {
        ResultSet resultSet = CrudUtil.execute("SELECT * FROM cashier");
        ArrayList<Cashier> cashierList = new ArrayList<>();

        while (resultSet.next()) {
            Cashier cashier = new Cashier(
                    resultSet.getInt(1),
                    resultSet.getString(2),
                    resultSet.getString(3)
            );
            cashierList.add(cashier);
        }

        return cashierList;
    }

}
