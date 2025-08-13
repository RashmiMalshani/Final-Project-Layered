package lk.ijse.myfinal.dto;




public class PaymentDTO {
    private int paymentId;
    private String date;
    private double amount;
    private String paymentMethod;
    private String paymentStatus;
    private int customerId;
    private int cashierId;

    public PaymentDTO(int paymentId, String date, double amount, String paymentMethod, String paymentStatus, int customerId, int cashierId) {
        this.paymentId = paymentId;
        this.date = date;
        this.amount = amount;
        this.paymentMethod = paymentMethod;
        this.paymentStatus = paymentStatus;
        this.customerId = customerId;
        this.cashierId = cashierId;
    }


    public PaymentDTO() {
    }

    public int getPaymentId() {
        return paymentId;
    }

    public void setPaymentId(int paymentId) {
        this.paymentId = paymentId;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public String getPaymentStatus() {
        return paymentStatus;
    }

    public void setPaymentStatus(String paymentStatus) {
        this.paymentStatus = paymentStatus;
    }

    public int getCustomerId() {
        return customerId;
    }

    public void setCustomerId(int customerId) {
        this.customerId = customerId;
    }

    public int getCashierId() {
        return cashierId;
    }

    public void setCashierId(int cashierId) {
        this.cashierId = cashierId;
    }
}