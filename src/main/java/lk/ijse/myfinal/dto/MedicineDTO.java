package lk.ijse.myfinal.dto;



public class MedicineDTO {
    private int medicineId;
    private String name;
    private String dosage;
    private double price;

    public MedicineDTO(int medicineId, String name, String dosage, double price) {
        this.medicineId = medicineId;
        this.name = name;
        this.dosage = dosage;
        this.price = price;
    }

    public MedicineDTO() {
    }

    public int getMedicineId() {
        return medicineId;
    }

    public void setMedicineId(int medicineId) {
        this.medicineId = medicineId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDosage() {
        return dosage;
    }

    public void setDosage(String dosage) {
        this.dosage = dosage;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }
}