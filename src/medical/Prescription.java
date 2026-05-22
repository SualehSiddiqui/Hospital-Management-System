package medical;

public class Prescription {

    private String prescriptionId;
    private String patientId;
    private String doctorId;
    private String medicineName;
    private String dosage;
    private String date;

    public Prescription(String prescriptionId, String patientId, String doctorId,
                        String medicineName, String dosage, String date) {
        this.prescriptionId = prescriptionId;
        this.patientId = patientId;
        this.doctorId = doctorId;
        this.medicineName = medicineName;
        this.dosage = dosage;
        this.date = date;
    }

    public String getPrescriptionId() {
        return prescriptionId;
    }

    public String getPatientId() {
        return patientId;
    }

    public String getDoctorId() {
        return doctorId;
    }

    public String getMedicineName() {
        return medicineName;
    }

    public String getDosage() {
        return dosage;
    }

    public String getDate() {
        return date;
    }

    public void displayInfo() {
        System.out.println("Prescription ID : " + prescriptionId);
        System.out.println("Patient ID      : " + patientId);
        System.out.println("Doctor ID       : " + doctorId);
        System.out.println("Medicine        : " + medicineName);
        System.out.println("Dosage          : " + dosage);
        System.out.println("Date            : " + date);
    }
}