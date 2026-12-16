public class Main {

    public static void main(String[] args) {

        System.out.println("Welcome to Movie Ticket Reservation System!");

        // Create films
        Film film1 = new Film("Harry Potter and the Prisoner of Azkaban", "Fantasy", 142, 7.9);
        Film film2 = new Film("The Devil Wears Prada", "Comedy Drama", 109, 6.9);

        // Create viewers
        Viewer viewer1 = new Viewer("Ainel", 17, "ainel22@gmail.com");
        Viewer viewer2 = new Viewer("Aigerim", 20, "aigerim18@gmail.com");

        // Create cinema
        Cinema cinema = new Cinema("Chaplin Cinema", "Astana", 100);

        // Display film information
        System.out.println("\n--- Films ---");
        film1.displayInfo();
        System.out.println();
        film2.displayInfo();

        // Display viewer information
        System.out.println("\n--- Viewers ---");
        viewer1.displayInfo();
        System.out.println();
        viewer2.displayInfo();

        // Display cinema information
        System.out.println("\n--- Cinema ---");
        System.out.println("Cinema: " + cinema.getName());
        System.out.println("Address: " + cinema.getAddress());
        System.out.println("Available seats: " + cinema.getAvailableSeats());
        // Compare films
        System.out.println("\n--- Film Comparison ---");

        if (film1.getDuration() > film2.getDuration()) {
            System.out.println(film1.getTitle() + " is longer.");
        } else {
            System.out.println(film2.getTitle() + " is longer.");
        }

        // Compare viewers
        System.out.println("\n--- Viewer Comparison ---");

        if (viewer1.getAge() > viewer2.getAge()) {
            System.out.println(viewer1.getName() + " is older.");
        } else if (viewer1.getAge() < viewer2.getAge()) {
            System.out.println(viewer2.getName() + " is older.");
        } else {
            System.out.println("Both viewers are the same age.");
        }
// Reserve tickets
        System.out.println("\n--- Ticket Reservation ---");

        cinema.reserveTicket(viewer1, film1);
        cinema.reserveTicket(viewer2, film2);
    }
}