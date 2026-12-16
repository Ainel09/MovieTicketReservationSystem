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
    // Methods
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
}
