package persons;

public class Nurse extends Person {

    private String nurseId;
    private String assignedWard;
    private String shift;

    public Nurse(String id, String name, int age, String gender, String phone,
                 String assignedWard, String shift) {
        super(id, name, age, gender, phone);
        this.nurseId      = id;
        this.assignedWard = assignedWard;
        this.shift        = shift;
    }

    public String getNurseId() {
        return nurseId;
    }

    public String getAssignedWard() {
        return assignedWard;
    }

    public void setAssignedWard(String assignedWard) {
        this.assignedWard = assignedWard;
    }

    public String getShift() {
        return shift;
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
        System.out.println("-----------------------------");
        System.out.println("Role         : " + getRole());
        System.out.println("ID           : " + getId());
        System.out.println("Name         : " + getName());
        System.out.println("Age          : " + getAge());
        System.out.println("Gender       : " + getGender());
        System.out.println("Phone        : " + getPhone());
        System.out.println("Assigned Ward: " + (assignedWard.isEmpty() ? "Not Assigned" : assignedWard));
        System.out.println("Shift        : " + shift);
        System.out.println("-----------------------------");
    }
}
