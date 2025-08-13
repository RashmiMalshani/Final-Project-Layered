package lk.ijse.myfinal.dto;



public class SessionDTO {
    private int sessionId;
    private String date;
    private String time;
    private int employeeId;
    private int petId;
    private int appointmentId;

    public SessionDTO(int sessionId, String date, String time, int employeeId, int petId, int appointmentId) {
        this.sessionId = sessionId;
        this.date = date;
        this.time = time;
        this.employeeId = employeeId;
        this.petId = petId;
        this.appointmentId = appointmentId;
    }

    public SessionDTO() {
    }

    public int getSessionId() {
        return sessionId;
    }

    public void setSessionId(int sessionId) {
        this.sessionId = sessionId;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getTime() {
        return time;
    }

    public void setTime(String time) {
        this.time = time;
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(int employeeId) {
        this.employeeId = employeeId;
    }

    public int getPetId() {
        return petId;
    }

    public void setPetId(int petId) {
        this.petId = petId;
    }

    public int getAppointmentId() {
        return appointmentId;
    }

    public void setAppointmentId(int appointmentId) {
        this.appointmentId = appointmentId;
    }
}