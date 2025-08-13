package lk.ijse.myfinal.dao.custom.impl;

import lk.ijse.myfinal.Util.CrudUtil;
import lk.ijse.myfinal.dao.custom.SessionDAO;
import lk.ijse.myfinal.dto.SessionDTO;
import lk.ijse.myfinal.entity.Session;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class SessionDAOImpl implements SessionDAO {
    public boolean save(Session session) throws SQLException, ClassNotFoundException {
        return CrudUtil.execute("INSERT INTO Session ( session_id ,date,time,employee_id,pet_id,appointment_id ) VALUES (?, ?, ?, ?,?, ?)",
                session.getSessionId(),
                session.getDate(),
                session.getTime(),
                session.getEmployeeId(),
                session.getPetId(),
                session.getAppointmentId()
        );
    }

    public boolean update(Session session) throws SQLException, ClassNotFoundException {
        return CrudUtil.execute("UPDATE Appointment SET date = ?, time = ?, employee_id = ?, pet_id = ?, appointment_id = ? WHERE session_id = ?",
                session.getDate(),
                session.getTime(),
                session.getEmployeeId(),
                session.getPetId(),
                session.getAppointmentId()
        );

    }

    public boolean delete(String session_id) throws SQLException, ClassNotFoundException {
        return CrudUtil.execute("DELETE FROM Session WHERE session_id = ?", session_id);
    }

    public ArrayList<Session> getAll() throws SQLException, ClassNotFoundException {
        ResultSet resultSet = CrudUtil.execute("SELECT * FROM session");
        ArrayList<Session> sessions = new ArrayList<>();

        while (resultSet.next()){
            Session session = new Session(
                    resultSet.getInt(1),
                    resultSet.getString(2),
                    resultSet.getString(3),
                    resultSet.getInt(4),
                    resultSet.getInt(5),
                    resultSet.getInt(6)

            );
            sessions.add(session);
        }
        return sessions;
    }

}
