package persons;

public class Admin extends Person {

    private String adminLevel;

    public Admin(String id, String name, int age, String gender, String phone,
                 String adminLevel) {
        super(id, name, age, gender, phone);
        this.adminLevel = adminLevel;
    }

    public String getAdminLevel() {
        return adminLevel;
    }

    @Override
    public String getRole() {
        return "Admin";
    }

    @Override
    public void displayInfo() {
        System.out.println("-----------------------------");
        System.out.println("Role       : " + getRole());
        System.out.println("ID         : " + getId());
        System.out.println("Name       : " + getName());
        System.out.println("Age        : " + getAge());
        System.out.println("Gender     : " + getGender());
        System.out.println("Phone      : " + getPhone());
        System.out.println("Admin Level: " + adminLevel);
        System.out.println("-----------------------------");
    }
}
