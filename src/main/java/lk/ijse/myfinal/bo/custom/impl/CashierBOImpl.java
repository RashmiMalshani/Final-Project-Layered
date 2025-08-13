package lk.ijse.myfinal.bo.custom.impl;

import lk.ijse.myfinal.Util.CrudUtil;
import lk.ijse.myfinal.bo.custom.CashierBO;
import lk.ijse.myfinal.dao.DAOFactory;
import lk.ijse.myfinal.dao.custom.impl.CashierDAOImpl;
import lk.ijse.myfinal.dto.CashierDTO;
import lk.ijse.myfinal.entity.Cashier;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class CashierBOImpl implements CashierBO {

    private CashierDAOImpl cashierDAO = (CashierDAOImpl) DAOFactory.getInstance().getDAO(DAOFactory.DAOTypes.CASHIER);

    public boolean save(CashierDTO cashierDTO) throws SQLException, ClassNotFoundException {
        Cashier cashier = new Cashier(cashierDTO.getCashierId(), cashierDTO.getName(), cashierDTO.getContact());
        return cashierDAO.save(cashier);
    }

    public boolean update(CashierDTO cashierDTO) throws SQLException, ClassNotFoundException {
        Cashier cashier = new Cashier(cashierDTO.getCashierId(), cashierDTO.getName(), cashierDTO.getContact());
       return cashierDAO.update(cashier);
    }

    public boolean delete(String cashierId) throws SQLException, ClassNotFoundException {
        return cashierDAO.delete(cashierId);
    }

    public ArrayList<CashierDTO> getAll() throws SQLException, ClassNotFoundException {
        ArrayList<Cashier> cashierList = cashierDAO.getAll();
        ArrayList<CashierDTO> cashierDTOList = new ArrayList<>();
        for (Cashier cashier : cashierList) {
            cashierDTOList.add(new CashierDTO(cashier.getCashierId(), cashier.getName(), cashier.getContact()));
        }
        return cashierDTOList;
    }

}
