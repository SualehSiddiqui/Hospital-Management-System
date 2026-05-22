package medical;

public class Diagnosis {

    private String diagnosisId;
    private String patientId;
    private String doctorId;
    private String date;
    private String description;

    public Diagnosis(String diagnosisId, String patientId,
                     String doctorId, String date, String description) {
        this.diagnosisId = diagnosisId;
        this.patientId = patientId;
        this.doctorId = doctorId;
        this.date = date;
        this.description = description;
    }

    public String getDiagnosisId() {
        return diagnosisId;
    }

    public String getPatientId() {
        return patientId;
    }

    public String getDoctorId() {
        return doctorId;
    }

    public String getDate() {
        return date;
    }

    public String getDescription() {
        return description;
    }

    public void displayInfo() {
        System.out.println("Diagnosis ID : " + diagnosisId);
        System.out.println("Patient ID   : " + patientId);
        System.out.println("Doctor ID    : " + doctorId);
        System.out.println("Date         : " + date);
        System.out.println("Description  : " + description);
    }
}