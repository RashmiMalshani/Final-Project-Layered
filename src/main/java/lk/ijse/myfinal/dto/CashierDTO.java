package lk.ijse.myfinal.dto;

public class CashierDTO {
    private int cashierId;
    private String name;
    private String contact;

    public CashierDTO(int cashierId, String name, String contact) {
        this.cashierId = cashierId;
        this.name = name;
        this.contact = contact;
    }

    public int getCashierId() {
        return cashierId;
    }

    public void setCashierId(int cashierId) {
        this.cashierId = cashierId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getContact() {
        return contact;
    }

    public void setContact(String contact) {
        this.contact = contact;
    }
}