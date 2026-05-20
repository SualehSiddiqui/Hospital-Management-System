package persons;

public abstract class Person {

    final private String id;
    private String name;
    private int age;
    final private String gender;
    private String phone;

    public Person(String id, String name, int age, String gender, String phone) {
        this.id     = id;
        this.name   = name;
        this.age    = age;
        this.gender = gender;
        this.phone  = phone;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getGender() {
        return gender;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public abstract String getRole();
    public abstract void displayInfo();
}
