package lk.ijse.myfinal.dao.custom.impl;

import lk.ijse.myfinal.Util.CrudUtil;
import lk.ijse.myfinal.dao.custom.CustomerDAO;
import lk.ijse.myfinal.dto.CustomerDTO;
import lk.ijse.myfinal.entity.Customer;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class CustomerDAOImpl implements CustomerDAO {
    public boolean save(Customer customer) throws SQLException, ClassNotFoundException {
        return CrudUtil.execute("INSERT INTO Customer (customer_id,name,address,email,contact ) VALUES (?, ?, ?, ?, ?)",
                customer.getCustomer_id(),
                customer.getName(),
                customer.getEmail(),
                customer.getAddress(),
                customer.getContact()
        );
    }

    public boolean update(Customer customer) throws SQLException, ClassNotFoundException {
        return CrudUtil.execute("UPDATE Employee SET name = ?, address = ?, email = ?, contact = ? WHERE customer_id = ?",
                customer.getCustomer_id(),
                customer.getName(),
                customer.getEmail(),
                customer.getAddress(),
                customer.getContact()
        );
    }

    public boolean delete(String customer_id) throws SQLException, ClassNotFoundException {
        return CrudUtil.execute("DELETE FROM Customer WHERE customer_id = ?", customer_id);
    }

    public ArrayList<Customer> getAll() throws SQLException, ClassNotFoundException {
        ResultSet resultSet = CrudUtil.execute("SELECT * FROM customer");
        ArrayList<Customer> customers = new ArrayList<>();
        while (resultSet.next()){
            Customer customer = new Customer(
                    resultSet.getInt(1),
                    resultSet.getString(2),
                    resultSet.getString(3),
                    resultSet.getString(4),
                    resultSet.getString(5)

            );
            customers.add(customer);
        }
        return customers;
    }
}
