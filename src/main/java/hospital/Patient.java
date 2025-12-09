package hospital;

public class Patient {
    private int id;
    private String fullName;
    private String diagnosis;

    // Конструкторы, геттеры, сеттеры
    public Patient(int id, String fullName, String diagnosis) {
        this.id = id;
        this.fullName = fullName;
        this.diagnosis = diagnosis;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }

    public String getDiagnosis() { return diagnosis; }
    public void setDiagnosis(String diagnosis) { this.diagnosis = diagnosis; }

    @Override
    public String toString() {
        return "Patient{id=" + id + ", name='" + fullName + "', diagnosis='" + diagnosis + "'}";
    }
}
