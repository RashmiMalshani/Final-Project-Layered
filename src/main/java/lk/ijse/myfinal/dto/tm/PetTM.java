package lk.ijse.myfinal.dto.tm;

public class PetTM {
    private int petId;
    private String name;
    private String type;
    private String breed;
    private String gender;
    private String dob;
    private int customerId;

    public PetTM(int petId, String name, String type, String breed, String gender, String dob, int customerId) {
        this.petId = petId;
        this.name = name;
        this.type = type;
        this.breed = breed;
        this.gender = gender;
        this.dob = dob;
        this.customerId = customerId;
    }


    public PetTM() {
    }

    public int getPetId() {
        return petId;
    }

    public void setPetId(int petId) {
        this.petId = petId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getBreed() {
        return breed;
    }

    public void setBreed(String breed) {
        this.breed = breed;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getDob() {
        return dob;
    }

    public void setDob(String dob) {
        this.dob = dob;
    }

    public int getCustomerId() {
        return customerId;
    }

    public void setCustomerId(int customerId) {
        this.customerId = customerId;
    }
}
