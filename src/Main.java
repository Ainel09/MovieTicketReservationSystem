import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        System.out.println("Welcome to Movie Ticket Reservation System!");

        // Create films
        Film film1 = new Film("Harry Potter and the Prisoner of Azkaban", "Fantasy", 142, 7.9);
        Film film2 = new Film("The Devil Wears Prada", "Comedy Drama", 109, 6.9);
        Film film3 = new Film("Titanic", "Romance", 195, 7.9);
        Film film4 = new Film("Inception", "Sci-Fi", 148, 8.8);

        // Create viewers
        Viewer viewer1 = new Viewer("Ainel", 17, "ainel22@gmail.com");
        Viewer viewer2 = new Viewer("Aigerim", 20, "aigerim18@gmail.com");

        // Create cinema
        Cinema cinema = new Cinema("Chaplin Cinema", "Astana", 100);

        // Film Data Pool
        System.out.println("\n--- Film Data Pool ---");

        FilmManager manager = new FilmManager();

        manager.addFilm(film1);
        manager.addFilm(film2);
        manager.addFilm(film3);
        manager.addFilm(film4);

        System.out.println("Total films: " + manager.getFilmCount());

        // Display all films
        manager.displayAllFilms();

        // Search
        System.out.println("\n--- Search Film ---");
        Film foundFilm = manager.searchFilm("Titanic");

        if (foundFilm != null) {
            foundFilm.displayInfo();
        } else {
            System.out.println("Film not found.");
        }

        // Filter
        System.out.println("\n--- Filter by Genre ---");
        ArrayList<Film> filteredFilms = manager.filterByGenre("Fantasy");

        for (Film film : filteredFilms) {
            film.displayInfo();
        }

        // Sort
        System.out.println("\n--- Sort by Rating ---");
        manager.sortByRating();
        manager.displayAllFilms();

        // Viewer Object Methods
        System.out.println("\n--- Viewer Object Methods ---");

        System.out.println(viewer1);

        Viewer viewer3 = new Viewer("Ainel", 17, "ainel22@gmail.com");

        System.out.println("Viewers equal? " + viewer1.equals(viewer3));
        System.out.println("Viewer hashCode: " + viewer1.hashCode());
        System.out.println("Viewer3 hashCode: " + viewer3.hashCode());

        // Film Object Methods
        System.out.println("\n--- Film Object Methods ---");

        System.out.println(film1);

        Film film5 = new Film("Harry Potter and the Prisoner of Azkaban", "Fantasy", 142, 7.9);

        System.out.println("Films equal? " + film1.equals(film5));
        System.out.println("Film hashCode: " + film1.hashCode());
        System.out.println("Film5 hashCode: " + film5.hashCode());

        // Cinema Object Methods
        System.out.println("\n--- Cinema Object Methods ---");

        System.out.println(cinema);

        Cinema cinema2 = new Cinema("Chaplin Cinema", "Astana", 100);

        System.out.println("Cinemas equal? " + cinema.equals(cinema2));
        System.out.println("Cinema hashCode: " + cinema.hashCode());
        System.out.println("Cinema2 hashCode: " + cinema2.hashCode());

        // Polymorphism
        System.out.println("\n--- Polymorphism Test ---");

        Person person1 = viewer1;
        Person person2 = viewer2;

        person1.displayInfo();
        person2.displayInfo();

        // Cinema information
        System.out.println("\n--- Cinema ---");
        System.out.println("Cinema: " + cinema.getName());
        System.out.println("Address: " + cinema.getAddress());
        System.out.println("Available seats: " + cinema.getAvailableSeats());

        // Ticket Reservation
        System.out.println("\n--- Ticket Reservation ---");

        cinema.reserveTicket(viewer1, film1);
        cinema.reserveTicket(viewer2, film2);
    }
}
