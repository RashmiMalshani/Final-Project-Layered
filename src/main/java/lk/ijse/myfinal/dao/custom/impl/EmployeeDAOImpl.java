package lk.ijse.myfinal.dao.custom.impl;

import lk.ijse.myfinal.Util.CrudUtil;
import lk.ijse.myfinal.dao.custom.EmployeeDAO;
import lk.ijse.myfinal.dto.EmployeeDTO;
import lk.ijse.myfinal.entity.Employee;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class EmployeeDAOImpl implements EmployeeDAO {
    public boolean save(Employee employee) throws SQLException, ClassNotFoundException {
        return CrudUtil.execute("INSERT INTO Employee ( employee_id ,name,address,contact ) VALUES (?, ?, ?, ?)",
                employee.getEmployeeId(),
                employee.getName(),
                employee.getAddress(),
                employee.getContact()
        );
    }

    public boolean update(Employee employee) throws SQLException, ClassNotFoundException {
        return CrudUtil.execute("UPDATE Employee SET name = ?, address = ?, contact = ? WHERE employee_id = ?",
                employee.getEmployeeId(),
                employee.getName(),
                employee.getAddress(),
                employee.getContact()
        );
    }

    public boolean delete(String employee_id) throws SQLException, ClassNotFoundException {
        return CrudUtil.execute("DELETE FROM Employee WHERE employee_id = ?", employee_id);
    }

    public ArrayList<Employee> getAll() throws SQLException, ClassNotFoundException {
        ResultSet resultSet = CrudUtil.execute("SELECT * FROM employee");
        ArrayList<Employee> employees = new ArrayList<>();

        while (resultSet.next()){
            Employee employee = new Employee(
                    resultSet.getInt(1),
                    resultSet.getString(2),
                    resultSet.getString(3),
                    resultSet.getString(4)


            );
            employees.add(employee);
        }
        return employees;
    }

}
