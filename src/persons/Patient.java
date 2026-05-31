package persons;

public class Patient extends Person {

    private String bloodGroup;
    private String address;
    private boolean isAdmitted;
    private String wardId;

    public Patient(String id, String name, int age, String gender, String phone, String bloodGroup, String address) {
        super(id, name, age, gender, phone);
        this.bloodGroup = bloodGroup;
        this.address = address;
        this.isAdmitted = false;
        this.wardId = "";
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

    public String getWardId() {
        return wardId;
    }

    public void setAdmitted(boolean b) {
        this.isAdmitted = b;
    }

    public void setWardId(String wardId) {
        this.wardId = wardId;
    }

    @Override
    public String getRole() {
        return "Patient";
    }

    @Override
    public void displayInfo() {
        System.out.println("ID         : " + getId());
        System.out.println("Name       : " + getName());
        System.out.println("Age        : " + getAge());
        System.out.println("Gender     : " + getGender());
        System.out.println("Phone      : " + getPhone());
        System.out.println("Blood Group: " + bloodGroup);
        System.out.println("Address    : " + address);
        System.out.println("Admitted   : " + (isAdmitted ? "Yes" : "No"));
        System.out.println("Ward       : " + (wardId.isEmpty() ? "N/A" : wardId));
    }
}
