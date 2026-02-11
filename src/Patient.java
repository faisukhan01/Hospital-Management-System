public class Patient extends Person {
    private String disease;
    private String contact;

    public Patient(String id, String name, String disease, String contact) {
        super(id, name);
        this.disease = disease;
        this.contact = contact;
    }

    public String getDisease() {
        return disease;
    }

    public void setDisease(String disease) {
        this.disease = disease;
    }

    public String getContact() {
        return contact;
    }

    public void setContact(String contact) {
        this.contact = contact;
    }

    @Override
    public String getDetails() {
        return "Patient [ID: " + getId() + ", Name: " + getName() +
                ", Disease: " + disease + ", Contact: " + contact + "]";
    }

    public String toFileString() {
        return getId() + "," + getName() + "," + disease + "," + contact;
    }
}