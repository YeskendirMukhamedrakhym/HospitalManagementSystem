public class Person {
    protected int id;
    private String name;
    private int age;
    private static int idGenerator = 1;
    Person() {
        this.id = idGenerator++;
        this.name = "Unknown";
        this.age = 0;
    }
    Person(String name, int age) {
        this.id = idGenerator++;
        if (name != null && !name.isBlank()) {
            this.name = name;
        }
        else {
            this.name = "Unknown";
        }
        if (age >= 0 && age <= 120) {
            this.age = age;
        }
        else {
            this.age = 0;
        }
    }
    public int getId() {
        return id;
    }
    public String getName() {
        return name;
    }
    public int getAge() {
        return age;
    }
    public void setName(String name) {
        if (name != null && !name.isBlank()) {
            this.name = name;
        }
    }
    public void setAge(int age) {
        if (age >= 0 && age <= 120) {
            this.age = age;
        }
    }
    String getBasicLabel() {
        return "[ID=" + id + "] " + name;
    }
    public void displayInfo() {
        System.out.println(this.toString());
    }
    @Override
    public String toString() {
        return "ID: " + id + ", Name: " + name + ", Age: " + age;
    }
}
