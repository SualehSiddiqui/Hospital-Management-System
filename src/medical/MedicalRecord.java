package medical;

import java.util.ArrayList;
import java.util.List;

public class MedicalRecord {

    private String recordId;
    private String patientId;
    private List<Diagnosis> diagnoses;
    private List<Prescription> prescriptions;

    public MedicalRecord(String recordId, String patientId) {
        this.recordId = recordId;
        this.patientId = patientId;
        this.diagnoses = new ArrayList<>();
        this.prescriptions = new ArrayList<>();
    }

    public String getRecordId() {
        return recordId;
    }

    public String getPatientId() {
        return patientId;
    }

    public void addDiagnosis(Diagnosis d) {
        diagnoses.add(d);
    }

    public void addPrescription(Prescription p) {
        prescriptions.add(p);
    }

    public List<Diagnosis> getDiagnoses() {
        return diagnoses;
    }

    public List<Prescription> getPrescriptions() {
        return prescriptions;
    }

    public void displayInfo() {
        System.out.println("Record ID  : " + recordId);
        System.out.println("Patient ID : " + patientId);
        System.out.println("Diagnoses  : " + diagnoses.size());
        System.out.println("Prescriptions: " + prescriptions.size());
    }
}