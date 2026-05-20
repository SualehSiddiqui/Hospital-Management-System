package persons;

public class Doctor extends Person {

    private String specialization;
    private String qualification;
    private double consultationFee;

    public Doctor(String id, String name, int age, String gender, String phone,
                  String specialization, String qualification, double consultationFee) {
        super(id, name, age, gender, phone);
        this.specialization  = specialization;
        this.qualification   = qualification;
        this.consultationFee = consultationFee;
    }


    public String getSpecialization() {
        return specialization;
    }

    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }

    public String getQualification() {
        return qualification;
    }

    public double getConsultationFee() {
        return consultationFee;
    }

    public void setConsultationFee(double fee) {
        this.consultationFee = fee;
    }

    @Override
    public String getRole() {
        return "Doctor";
    }

    @Override
    public void displayInfo() {
        System.out.println("-----------------------------");
        System.out.println("Role            : " + getRole());
        System.out.println("ID              : " + getId());
        System.out.println("Name            : " + getName());
        System.out.println("Age             : " + getAge());
        System.out.println("Gender          : " + getGender());
        System.out.println("Phone           : " + getPhone());
        System.out.println("Specialization  : " + specialization);
        System.out.println("Qualification   : " + qualification);
        System.out.println("Consultation Fee: Rs " + consultationFee);
        System.out.println("-----------------------------");
    }
}
