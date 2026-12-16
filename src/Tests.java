
public class Tests {

    public static void main(String[] args) {

        // Test 1: Create a valid film
        Film film = new Film("Titanic", "Romance", 195, 7.9);

        if (film.getTitle().equals("Titanic")) {
            System.out.println("Test 1 passed: Film created successfully.");
        } else {
            System.out.println("Test 1 failed.");
        }

        // Test 2: Check film duration
        if (film.getDuration() == 195) {
            System.out.println("Test 2 passed: Film duration is correct.");
        } else {
            System.out.println("Test 2 failed.");
        }

        // Test 3: Create a valid viewer
        Viewer viewer = new Viewer("Ainel", 17, "ainel22@gmail.com");

        if (viewer.getName().equals("Ainel")) {
            System.out.println("Test 3 passed: Viewer created successfully.");
        } else {
            System.out.println("Test 3 failed.");
        }

        // Test 4: Check viewer age
        if (viewer.getAge() == 17) {
            System.out.println("Test 4 passed: Viewer age is correct.");
        } else {
            System.out.println("Test 4 failed.");
        }

        // Test 5: Check cinema reservation
        Cinema cinema = new Cinema("Chaplin Cinema", "Astana", 10);
        Film testFilm = new Film("Titanic", "Drama", 195, 7.9);

        cinema.reserveTicket(viewer, testFilm);

        if (cinema.getAvailableSeats() == 9) {
            System.out.println("Test 5 passed: Seat reservation works.");
        } else {
            System.out.println("Test 5 failed.");
        }

        // Test 6: Check invalid film duration
        try {
            Film invalidFilm = new Film("Test Film", "Drama", -10, 7.0);
            System.out.println("Test 6 failed.");
        } catch (IllegalArgumentException e) {
            System.out.println("Test 6 passed: Invalid film duration rejected.");
        }

        // Test 7: Check invalid viewer email
        try {
            Viewer invalidViewer = new Viewer("Alex", 20, "wrong-email");
            System.out.println("Test 7 failed.");
        } catch (IllegalArgumentException e) {
            System.out.println("Test 7 passed: Invalid email rejected.");
        }
    }
}
