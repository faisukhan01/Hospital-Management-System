public class Appointment {
    private String id;
    private String patientId;
    private String doctorId;
    private String date;
    private String status;

    public Appointment(String id, String patientId, String doctorId, String date, String status) {
        this.id = id;
        this.patientId = patientId;
        this.doctorId = doctorId;
        this.date = date;
        this.status = status;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getPatientId() { return patientId; }
    public void setPatientId(String patientId) { this.patientId = patientId; }

    public String getDoctorId() { return doctorId; }
    public void setDoctorId(String doctorId) { this.doctorId = doctorId; }

    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    @Override
    public String toString() {
        return "Appointment [ID: " + id + ", PatientID: " + patientId +
                ", DoctorID: " + doctorId + ", Date: " + date + ", Status: " + status + "]";
    }

    public String toFileString() {
        return id + "," + patientId + "," + doctorId + "," + date + "," + status;
    }
}