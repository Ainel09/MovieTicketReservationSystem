public class Viewer extends Person {

    // Attribute
    private String email;

    // Constructor
    public Viewer(String name, int age, String email) {
        super(name, age);
        setEmail(email);
    }

    // Getter
    public String getEmail() {
        return email;
    }

    // Setter with validation
    public void setEmail(String email) {
        if (email == null || !email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {
            throw new IllegalArgumentException("Invalid email address");
        }
        this.email = email;
    }

    // Overridden method
    @Override
    public void displayInfo() {
        System.out.println("Viewer: " + getName());
        System.out.println("Age: " + getAge());
        System.out.println("Email: " + email);
    }

    // Converts Viewer object into a readable String
    @Override
    public String toString() {
        return "Viewer{" +
                "name='" + getName() + '\'' +
                ", age=" + getAge() +
                ", email='" + email + '\'' +
                '}';
    }

    // Compares two Viewer objects
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;

        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }

        Viewer viewer = (Viewer) obj;

        return getName().equals(viewer.getName())
                && getAge() == viewer.getAge()
                && email.equals(viewer.email);
    }

    // Generates hash code
    @Override
    public int hashCode() {
        return java.util.Objects.hash(getName(), getAge(), email);
    }

}
