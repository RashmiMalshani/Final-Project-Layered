package lk.ijse.myfinal.entity;


public class Employee {
    private int employeeId;
    private String name;
    private String address;
    private String contact;

    public Employee(int employeeId, String name, String address, String contact) {
        this.employeeId = employeeId;
        this.name = name;
        this.address = address;
        this.contact = contact;
    }

    public Employee() {
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(int employeeId) {
        this.employeeId = employeeId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getContact() {
        return contact;
    }

    public void setContact(String contact) {
        this.contact = contact;
    }
}