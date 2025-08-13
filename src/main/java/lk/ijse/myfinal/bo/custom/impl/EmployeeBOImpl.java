package lk.ijse.myfinal.bo.custom.impl;

import lk.ijse.myfinal.Util.CrudUtil;
import lk.ijse.myfinal.bo.custom.EmployeeBO;
import lk.ijse.myfinal.dao.DAOFactory;
import lk.ijse.myfinal.dao.custom.impl.EmployeeDAOImpl;
import lk.ijse.myfinal.dto.EmployeeDTO;
import lk.ijse.myfinal.entity.Employee;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class EmployeeBOImpl implements EmployeeBO {
    private EmployeeDAOImpl employeeDAO = (EmployeeDAOImpl) DAOFactory.getInstance().getDAO(DAOFactory.DAOTypes.EMPLOYEE);

    public boolean save(EmployeeDTO employeeDTO) throws SQLException, ClassNotFoundException {
        Employee employee = new Employee(employeeDTO.getEmployeeId(), employeeDTO.getName(), employeeDTO.getAddress(), employeeDTO.getContact());
      return employeeDAO.save(employee);
    }

    public boolean update(EmployeeDTO employeeDTO) throws SQLException, ClassNotFoundException {
        Employee employee = new Employee(employeeDTO.getEmployeeId(), employeeDTO.getName(), employeeDTO.getAddress(), employeeDTO.getContact());
       return employeeDAO.update(employee);
    }

    public boolean delete(String employee_id) throws SQLException, ClassNotFoundException {
        return employeeDAO.delete(employee_id);
    }

    public ArrayList<EmployeeDTO> getAll() throws SQLException, ClassNotFoundException {
        ArrayList<Employee> employees = employeeDAO.getAll();
        ArrayList<EmployeeDTO> employeeDTOS = new ArrayList<>();
        for (Employee employee : employees) {
            employeeDTOS.add(new EmployeeDTO(employee.getEmployeeId(), employee.getName(), employee.getAddress(), employee.getContact()));
        }
       return employeeDTOS;
    }

}
