package persons;

public class Nurse extends Person {

    private String assignedWard;
    private String shift;

    public Nurse(String id, String name, int age, String gender, String phone, String assignedWard, String shift) {
        super(id, name, age, gender, phone);
        this.assignedWard = assignedWard;
        this.shift = shift;
    }

    public String getAssignedWard() {
        return assignedWard;
    }

    public String getShift() {
        return shift;
    }

    public void setAssignedWard(String ward) {
        this.assignedWard = ward;
    }

    public void setShift(String shift) {
        this.shift = shift;
    }

    @Override
    public String getRole() {
        return "Nurse";
    }

    @Override
    public void displayInfo() {
        System.out.println("ID           : " + getId());
        System.out.println("Name         : " + getName());
        System.out.println("Age          : " + getAge());
        System.out.println("Gender       : " + getGender());
        System.out.println("Phone        : " + getPhone());
        System.out.println("Assigned Ward: " + (assignedWard.isEmpty() ? "N/A" : assignedWard));
        System.out.println("Shift        : " + shift);
    }
}
