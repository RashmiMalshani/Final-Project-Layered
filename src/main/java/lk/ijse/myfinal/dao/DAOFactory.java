package lk.ijse.myfinal.dao;

import lk.ijse.myfinal.dao.custom.impl.*;

public class DAOFactory {
    private static DAOFactory daoFactory;

    private DAOFactory(){}

    public static DAOFactory getInstance(){
        if (daoFactory==null){
            daoFactory=new DAOFactory();
        }
        return daoFactory;
    }

    public enum DAOTypes{
        APPOINTMENT, CASHIER,SESSION,CUSTOMER,DOCTOR,MEDICINE,PAYMENT,PET,PREDCRIPTION,EMPLOYEE
    }

    public SuperDAO getDAO(DAOTypes types){
        switch (types){
            case APPOINTMENT:
                return new AppointmentDAOImpl();
            case CASHIER:
                return new CashierDAOImpl();
            case SESSION:
                return new SessionDAOImpl();
               case CUSTOMER:
                   return new CustomerDAOImpl();
                   case DOCTOR:
                       return new DoctorDAOImpl();
                       case MEDICINE:
                           return new MedicineDAOImpl();
                           case PAYMENT:
                               return new PaymentDAOImpl();
                               case  PET:
                                   return new PetDAOImpl();
                                   case PREDCRIPTION:
                                       return new PredcriptionDAOImpl();
                                       case EMPLOYEE:
                                           return new EmployeeDAOImpl();
            default:
                return null;
        }
    }

}
