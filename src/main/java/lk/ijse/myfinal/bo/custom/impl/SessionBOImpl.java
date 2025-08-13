package lk.ijse.myfinal.bo.custom.impl;

import lk.ijse.myfinal.Util.CrudUtil;
import lk.ijse.myfinal.bo.custom.SessionBO;
import lk.ijse.myfinal.dao.DAOFactory;
import lk.ijse.myfinal.dao.custom.impl.SessionDAOImpl;
import lk.ijse.myfinal.dto.SessionDTO;
import lk.ijse.myfinal.entity.Session;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class SessionBOImpl implements SessionBO {

    private SessionDAOImpl sessionDAO = (SessionDAOImpl) DAOFactory.getInstance().getDAO(DAOFactory.DAOTypes.SESSION);

    public boolean save(SessionDTO sessionDTO) throws SQLException, ClassNotFoundException {

        Session session = new Session(
                sessionDTO.getSessionId(),
                sessionDTO.getDate(),
                sessionDTO.getTime(),
                sessionDTO.getEmployeeId(),
                sessionDTO.getPetId(),
                sessionDTO.getAppointmentId()
        );
     return sessionDAO.save(session);
    }

    public boolean update(SessionDTO sessionDTO) throws SQLException, ClassNotFoundException {
        Session session = new Session(
                sessionDTO.getSessionId(),
                sessionDTO.getDate(),
                sessionDTO.getTime(),
                sessionDTO.getEmployeeId(),
                sessionDTO.getPetId(),
                sessionDTO.getAppointmentId()
        );
       return sessionDAO.update(session);

    }

    public boolean delete(String session_id) throws SQLException, ClassNotFoundException {
        return sessionDAO.delete(session_id);
    }

    public ArrayList<SessionDTO> getAll() throws SQLException, ClassNotFoundException {
        ArrayList<Session> sessions = sessionDAO.getAll();
        ArrayList<SessionDTO> sessionDTOS = new ArrayList<>();
        for (Session session : sessions) {
            sessionDTOS.add(new SessionDTO(
                    session.getSessionId(),
                    session.getDate(),
                    session.getTime(),
                    session.getEmployeeId(),
                    session.getPetId(),
                    session.getAppointmentId()
            ));
        }
        return sessionDTOS;
//      return sessionDAO.getAll();
    }
}
