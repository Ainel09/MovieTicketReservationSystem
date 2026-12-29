import java.util.Objects;

public class Cinema {

    // Attributes
    private String name;
    private String address;
    private int availableSeats;

    // Constructor
    public Cinema(String name, String address, int availableSeats) {
        setName(name);
        setAddress(address);
        setAvailableSeats(availableSeats);
    }

    // Setters with validation
    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Cinema name cannot be empty");
        }
        this.name = name;
    }

    public void setAddress(String address) {
        if (address == null || address.trim().isEmpty()) {
            throw new IllegalArgumentException("Address cannot be empty");
        }
        this.address = address;
    }

    public void setAvailableSeats(int availableSeats) {
        if (availableSeats < 0) {
            throw new IllegalArgumentException("Available seats cannot be negative");
        }
        this.availableSeats = availableSeats;
    }

    // Getters
    public String getName() {
        return name;
    }

    public String getAddress() {
        return address;
    }

    public int getAvailableSeats() {
        return availableSeats;
    }

    // Reserve ticket
    public void reserveTicket(Viewer viewer, Film film) {
        if (availableSeats > 0) {
            availableSeats--;

            System.out.println("Ticket successfully reserved!");
            System.out.println("Viewer: " + viewer.getName());
            System.out.println("Film: " + film.getTitle());
            System.out.println("Remaining seats: " + availableSeats);
        } else {
            System.out.println("Sorry, no available seats!");
        }
    }

    // toString()
    @Override
    public String toString() {
        return "Cinema{" +
                "name='" + name + '\'' +
                ", address='" + address + '\'' +
                ", availableSeats=" + availableSeats +
                '}';
    }

    // equals()
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;

        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }

        Cinema cinema = (Cinema) obj;

        return availableSeats == cinema.availableSeats
                && name.equals(cinema.name)
                && address.equals(cinema.address);
    }

    // hashCode()
    @Override
    public int hashCode() {
        return Objects.hash(name, address, availableSeats);
    }
}
