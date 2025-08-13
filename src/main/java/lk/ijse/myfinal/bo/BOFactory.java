package lk.ijse.myfinal.bo;

import lk.ijse.myfinal.bo.custom.impl.*;

public class BOFactory {
    private static BOFactory boFactory;

    public static BOFactory getInstance() {
        if (boFactory == null) {
            boFactory = new BOFactory();
        }
        return boFactory;
    }

    public enum BOType {
        PET, MEDICINE, EMPLOYEE, CUSTOMER, DOCTOR, CASHIER, APPOINTMENT, PRESCRIPTION, PAYMENT, SESSION;
    }
    public SuperBO getBO(BOType type) {
        switch (type) {
            case PET:
                return new PetBOImpl();
            case   MEDICINE:
                return new MedicineBOImpl();
            case EMPLOYEE:
                return new EmployeeBOImpl();
            case CUSTOMER:
                return new CustomerBOImpl();
            case DOCTOR:
                return new DoctorBOImpl();
            case CASHIER:
                return new CashierBOImpl();
            case APPOINTMENT:
                return new AppointmentBOImpl();
            case PRESCRIPTION:
                return new PredcriptionBOImpl();
            case PAYMENT:
                return new PaymentBOImpl();
            case SESSION:
                return new SessionBOImpl();
            default:
                return null;
        }
    }
}
