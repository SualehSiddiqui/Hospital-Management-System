package hospital;

public class Bed {

    private String bedId;
    private String wardId;
    private boolean isAvailable;
    private String assignedPatientId;

    public Bed(String bedId, String wardId) {
        this.bedId = bedId;
        this.wardId = wardId;
        this.isAvailable = true;
        this.assignedPatientId = "";
    }

    public String getBedId() {
        return bedId;
    }

    public String getWardId() {
        return wardId;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void setAvailable(boolean b) {
        this.isAvailable = b;
    }

    public String getAssignedPatientId() {
        return assignedPatientId;
    }

    public void setAssignedPatientId(String id) {
        this.assignedPatientId = id;
    }

    public void displayInfo() {
        System.out.println("Bed ID     : " + bedId);
        System.out.println("Ward ID    : " + wardId);
        System.out.println("Status     : " + (isAvailable ? "Available" : "Occupied"));
        System.out.println("Patient ID : " + (assignedPatientId.isEmpty() ? "None" : assignedPatientId));
    }
}