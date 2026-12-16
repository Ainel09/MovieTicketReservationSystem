public class Viewer {

    // Attributes
    private String name;
    private int age;
    private String email;

    // Constructor
    public Viewer(String name, int age, String email) {
        setName(name);
        setAge(age);
        setEmail(email);
    }

    // Getters
    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getEmail() {
        return email;
    }

    // Setters with validation
    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be empty");
        }
        this.name = name;
    }

    public void setAge(int age) {
        if (age < 0 || age > 120) {
            throw new IllegalArgumentException("Invalid age");
        }
        this.age = age;
    }

    public void setEmail(String email) {
        if (email == null || !email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {
            throw new IllegalArgumentException("Invalid email address");
        }
        this.email = email;
    }

    // Methods
    public void displayInfo() {
        System.out.println("Viewer: " + name);
        System.out.println("Age: " + age);
        System.out.println("Email: " + email);
    }

    public boolean isAdult() {
        return age >= 18;
    }
}
