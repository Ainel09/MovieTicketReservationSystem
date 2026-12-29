import java.util.ArrayList;
import java.util.Comparator;

public class FilmManager {

    // Data Pool
    private ArrayList<Film> films;

    // Constructor
    public FilmManager() {
        films = new ArrayList<>();
    }

    // Add film
    public void addFilm(Film film) {
        films.add(film);
    }

    // Display all films
    public void displayAllFilms() {
        for (Film film : films) {
            film.displayInfo();
            System.out.println();
        }
    }

    // Search film by title
    public Film searchFilm(String title) {
        for (Film film : films) {
            if (film.getTitle().equalsIgnoreCase(title)) {
                return film;
            }
        }
        return null;
    }

    // Filter films by genre
    public ArrayList<Film> filterByGenre(String genre) {
        ArrayList<Film> result = new ArrayList<>();

        for (Film film : films) {
            if (film.getGenre().equalsIgnoreCase(genre)) {
                result.add(film);
            }
        }

        return result;
    }

    // Sort films by rating
    public void sortByRating() {
        films.sort(Comparator.comparingDouble(Film::getRating).reversed());
    }

    // Get number of films
    public int getFilmCount() {
        return films.size();
    }
}
