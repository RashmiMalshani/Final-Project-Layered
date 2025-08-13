package lk.ijse.myfinal.bo.custom.impl;

import lk.ijse.myfinal.Util.CrudUtil;
import lk.ijse.myfinal.bo.custom.PaymentBO;
import lk.ijse.myfinal.dao.DAOFactory;
import lk.ijse.myfinal.dao.custom.PaymentDAO;
import lk.ijse.myfinal.dto.PaymentDTO;
import lk.ijse.myfinal.entity.Payment;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class PaymentBOImpl implements PaymentBO {

    private PaymentDAO paymentDAO = (PaymentDAO) DAOFactory.getInstance().getDAO(DAOFactory.DAOTypes.PAYMENT);
    public boolean save(PaymentDTO paymentDTO) throws SQLException, ClassNotFoundException {
        Payment payment = new Payment(
                paymentDTO.getPaymentId(),
                paymentDTO.getDate(),
                paymentDTO.getAmount(),
                paymentDTO.getPaymentMethod(),
                paymentDTO.getPaymentStatus(),
                paymentDTO.getCustomerId(),
                paymentDTO.getCashierId()
        );
      return paymentDAO.save(payment);
    }

    public boolean update(PaymentDTO paymentDTO) throws SQLException, ClassNotFoundException {
        Payment payment = new Payment(
                paymentDTO.getPaymentId(),
                paymentDTO.getDate(),
                paymentDTO.getAmount(),
                paymentDTO.getPaymentMethod(),
                paymentDTO.getPaymentStatus(),
                paymentDTO.getCustomerId(),
                paymentDTO.getCashierId()
        );
       return paymentDAO.update(payment);
    }

    public boolean delete(String payment_id) throws SQLException, ClassNotFoundException {
       return paymentDAO.delete(payment_id);
    }

    public ArrayList<PaymentDTO> getAll() throws SQLException, ClassNotFoundException {
        ArrayList<Payment> payments = paymentDAO.getAll();
        ArrayList<PaymentDTO> paymentDTOS = new ArrayList<>();
        for (Payment payment : payments) {
            paymentDTOS.add(new PaymentDTO(
                    payment.getPaymentId(),
                    payment.getDate(),
                    payment.getAmount(),
                    payment.getPaymentMethod(),
                    payment.getPaymentStatus(),
                    payment.getCustomerId(),
                    payment.getCashierId()
            ));
        }
        return paymentDTOS;
    }
}
