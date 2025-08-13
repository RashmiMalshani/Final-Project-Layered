package lk.ijse.myfinal.dto;

public class CustomerDTO {
    private int customer_id;
    private String name ;
    private String address;
    private String  email;
    private String contact ;

    public CustomerDTO(int customer_id, String name, String address, String email, String contact) {
        this.customer_id = customer_id;
        this.name = name;
        this.address = address;
        this.email = email;
        this.contact = contact;
    }

    public CustomerDTO() {
    }

    public CustomerDTO(String name, String address, String email, String contact) {
        this.name = name;
        this.address = address;
        this.email = email;
        this.contact = contact;
    }

    public int getCustomer_id() {
        return customer_id;
    }

    public void setCustomer_id(int customer_id) {
        this.customer_id = customer_id;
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

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getContact() {
        return contact;
    }

    public void setContact(String contact) {
        this.contact = contact;
    }
}


