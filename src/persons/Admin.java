package persons;

public class Admin extends Person {

    public Admin(String id, String name, int age, String gender, String phone) {
        super(id, name, age, gender, phone);
    }

    @Override
    public String getRole() {
        return "Admin";
    }

    @Override
    public void displayInfo() {
        System.out.println("ID          : " + getId());
        System.out.println("Name        : " + getName());
        System.out.println("Age         : " + getAge());
        System.out.println("Gender      : " + getGender());
        System.out.println("Phone       : " + getPhone());
    }
}