package lk.ijse.myfinal.bo.custom.impl;

import lk.ijse.myfinal.Util.CrudUtil;
import lk.ijse.myfinal.bo.custom.CustomerBO;
import lk.ijse.myfinal.dao.DAOFactory;
import lk.ijse.myfinal.dao.custom.CustomerDAO;
import lk.ijse.myfinal.dto.AppointmentDTO;
import lk.ijse.myfinal.dto.CustomerDTO;
import lk.ijse.myfinal.entity.Customer;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class CustomerBOImpl implements CustomerBO {

    private CustomerDAO customerDAO = (CustomerDAO) DAOFactory.getInstance().getDAO(DAOFactory.DAOTypes.CUSTOMER);

    public boolean save(CustomerDTO customerDTO) throws SQLException, ClassNotFoundException {
        Customer customer = new Customer(customerDTO.getCustomer_id(), customerDTO.getName(), customerDTO.getAddress(), customerDTO.getEmail(), customerDTO.getContact());
        return customerDAO.save(customer);
    }

    public boolean update(CustomerDTO customerDTO) throws SQLException, ClassNotFoundException {
        Customer customer = new Customer(customerDTO.getCustomer_id(), customerDTO.getName(), customerDTO.getAddress(), customerDTO.getEmail(), customerDTO.getContact());
        return customerDAO.update(customer);
    }

    public boolean delete(String customer_id) throws SQLException, ClassNotFoundException {
        return customerDAO.delete(customer_id);
    }

    public ArrayList<CustomerDTO> getAll() throws SQLException, ClassNotFoundException {
        ArrayList<Customer> customers = customerDAO.getAll();
        ArrayList<CustomerDTO> customerDTOS = new ArrayList<>();
        for (Customer customer : customers) {
            customerDTOS.add(new CustomerDTO(customer.getCustomer_id(), customer.getName(), customer.getAddress(), customer.getEmail(), customer.getContact()));
        }
        return customerDTOS;
    }
}
