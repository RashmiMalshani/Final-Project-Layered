package lk.ijse.myfinal.dao.custom.impl;

import lk.ijse.myfinal.Util.CrudUtil;
import lk.ijse.myfinal.dao.custom.PaymentDAO;
import lk.ijse.myfinal.dto.PaymentDTO;
import lk.ijse.myfinal.entity.Payment;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class PaymentDAOImpl implements PaymentDAO {

    public boolean save(Payment payment) throws SQLException, ClassNotFoundException {
        return CrudUtil.execute("INSERT INTO Payment ( payment_id ,date,amount,payment_method,payment_status,customer_id ,cashier_id) VALUES (?, ?, ?, ?,?,?, ?)",
                payment.getPaymentId(),
                payment.getDate(),
                payment.getAmount(),
                payment.getPaymentMethod(),
                payment.getPaymentStatus(),
                payment.getCustomerId(),
                payment.getCashierId()
        );
    }

    public boolean update(Payment payment) throws SQLException, ClassNotFoundException {
        return CrudUtil.execute("UPDATE Appointment SET date = ?, amount = ?, payment_method = ?, payment_status = ?, customer_id = ?,cashier_id=? WHERE payment_id = ?",
                payment.getPaymentId(),
                payment.getDate(),
                payment.getAmount(),
                payment.getPaymentMethod(),
                payment.getPaymentStatus(),
                payment.getCustomerId(),
                payment.getCashierId()
        );
    }

    public boolean delete(String payment_id) throws SQLException, ClassNotFoundException {
        return CrudUtil.execute("DELETE FROM Payment WHERE appointment_id = ?", payment_id);
    }

    public ArrayList<Payment> getAll() throws SQLException, ClassNotFoundException {
        ResultSet resultSet = CrudUtil.execute("SELECT * FROM payment");
        ArrayList<Payment> payments = new ArrayList<>();

        while (resultSet.next()) {
            Payment payment = new Payment(
                    resultSet.getInt("payment_id"),
                    resultSet.getString("date"),
                    resultSet.getDouble("amount"),
                    resultSet.getString("payment_method"),
                    resultSet.getString("payment_status"),
                    resultSet.getInt("customer_id"),
                    resultSet.getInt("cashier_id")
            );
            payments.add(payment);
        }
        return payments;
    }
}
