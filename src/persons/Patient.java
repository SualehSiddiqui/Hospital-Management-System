package persons;

public class Patient extends Person {

    private String bloodGroup;
    private String address;
    private boolean isAdmitted;
    private String wardId;
    private String admissionDate;
    private String dischargeDate;

    public Patient(String id, String name, int age, String gender, String phone,
                   String bloodGroup, String address) {
        super(id, name, age, gender, phone);
        this.bloodGroup    = bloodGroup;
        this.address       = address;
        this.isAdmitted    = false;
        this.wardId        = "";
        this.admissionDate = "";
        this.dischargeDate = "";
    }

    public String getBloodGroup() {
        return bloodGroup;
    }

    public String getAddress() {
        return address;
    }

    public boolean isAdmitted() {
        return isAdmitted;
    }

    public void setAdmitted(boolean admitted) {
        this.isAdmitted = admitted;
    }

    public String getWardId() {
        return wardId;
    }

    public void setWardId(String wardId) {
        this.wardId = wardId;
    }

    public String getAdmissionDate() {
        return admissionDate;
    }

    public void setAdmissionDate(String date) {
        this.admissionDate = date;
    }

    public String getDischargeDate() {
        return dischargeDate;
    }

    public void setDischargeDate(String date) {
        this.dischargeDate = date;
    }

    @Override
    public String getRole() {
        return "Patient";
    }

    @Override
    public void displayInfo() {
        System.out.println("-----------------------------");
        System.out.println("Role          : " + getRole());
        System.out.println("ID            : " + getId());
        System.out.println("Name          : " + getName());
        System.out.println("Age           : " + getAge());
        System.out.println("Gender        : " + getGender());
        System.out.println("Phone         : " + getPhone());
        System.out.println("Blood Group   : " + bloodGroup);
        System.out.println("Address       : " + address);
        System.out.println("Admitted      : " + (isAdmitted ? "Yes" : "No"));
        System.out.println("Ward ID       : " + (wardId.isEmpty() ? "Not Assigned" : wardId));
        System.out.println("Admission Date: " + (admissionDate.isEmpty() ? "N/A" : admissionDate));
        System.out.println("Discharge Date: " + (dischargeDate.isEmpty() ? "N/A" : dischargeDate));
        System.out.println("-----------------------------");
    }
}
