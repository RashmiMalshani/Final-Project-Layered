package lk.ijse.myfinal.dto.tm;

import java.util.Date;

public class AppointmentTM {
    private int appointmentId;
    private Date date;
    private String time;
    private int petId;
    private int doctorId;
    private int ownerId;

    public AppointmentTM() {}

    public AppointmentTM(int appointmentId, Date date, String time, int petId, int doctorId, int ownerId) {
        this.appointmentId = appointmentId;
        this.date = date;
        this.time = time;
        this.petId = petId;
        this.doctorId = doctorId;
        this.ownerId = ownerId;
    }

    public int getAppointmentId() {
        return appointmentId;
    }

    public void setAppointmentId(int appointmentId) {
        this.appointmentId = appointmentId;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public String getTime() {
        return time;
    }

    public void setTime(String time) {
        this.time = time;
    }

    public int getPetId() {
        return petId;
    }

    public void setPetId(int petId) {
        this.petId = petId;
    }

    public int getDoctorId() {
        return doctorId;
    }

    public void setDoctorId(int doctorId) {
        this.doctorId = doctorId;
    }

    public int getOwnerId() {
        return ownerId;
    }

    public void setOwnerId(int ownerId) {
        this.ownerId = ownerId;
    }
}
