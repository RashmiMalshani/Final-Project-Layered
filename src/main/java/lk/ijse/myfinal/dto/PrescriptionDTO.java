package lk.ijse.myfinal.dto;



public class PrescriptionDTO {
    private int prescriptionId;
    private String prescriptionDate;
    private int petId;
    private int doctorId;
    private int medicineId;
    private String medicineName;
    private String dosage;
    private String duration;


    public PrescriptionDTO(int prescriptionId, String prescriptionDate, int petId, int doctorId, int medicineId, String medicineName, String dosage, String duration) {
        this.prescriptionId = prescriptionId;
        this.prescriptionDate = prescriptionDate;
        this.petId = petId;
        this.doctorId = doctorId;
        this.medicineId = medicineId;
        this.medicineName = medicineName;
        this.dosage = dosage;
        this.duration = duration;
    }

    public PrescriptionDTO() {
    }

    public int getPrescriptionId() {
        return prescriptionId;
    }

    public void setPrescriptionId(int prescriptionId) {
        this.prescriptionId = prescriptionId;
    }

    public String getPrescriptionDate() {
        return prescriptionDate;
    }

    public void setPrescriptionDate(String prescriptionDate) {
        this.prescriptionDate = prescriptionDate;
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

    public int getMedicineId() {
        return medicineId;
    }

    public void setMedicineId(int medicineId) {
        this.medicineId = medicineId;
    }

    public String getMedicineName() {
        return medicineName;
    }

    public void setMedicineName(String medicineName) {
        this.medicineName = medicineName;
    }

    public String getDosage() {
        return dosage;
    }

    public void setDosage(String dosage) {
        this.dosage = dosage;
    }

    public String getDuration() {
        return duration;
    }

    public void setDuration(String duration) {
        this.duration = duration;
    }
}