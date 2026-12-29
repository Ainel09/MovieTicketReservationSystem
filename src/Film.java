import java.util.Objects;

public class Film {

    private String title;
    private String genre;
    private int duration;
    private double rating;

    public Film(String title, String genre, int duration, double rating) {
        setTitle(title);
        setGenre(genre);
        setDuration(duration);
        setRating(rating);
    }

    public String getTitle() {
        return title;
    }

    public String getGenre() {
        return genre;
    }

    public int getDuration() {
        return duration;
    }

    public double getRating() {
        return rating;
    }

    public void setTitle(String title) {
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Title cannot be empty");
        }
        this.title = title;
    }

    public void setGenre(String genre) {
        if (genre == null || genre.trim().isEmpty()) {
            throw new IllegalArgumentException("Genre cannot be empty");
        }
        this.genre = genre;
    }

    public void setDuration(int duration) {
        if (duration <= 0) {
            throw new IllegalArgumentException("Duration must be positive");
        }
        this.duration = duration;
    }

    public void setRating(double rating) {
        if (rating < 0 || rating > 10) {
            throw new IllegalArgumentException("Rating must be between 0 and 10");
        }
        this.rating = rating;
    }

    public void displayInfo() {
        System.out.println("Film: " + title);
        System.out.println("Genre: " + genre);
        System.out.println("Duration: " + duration + " minutes");
        System.out.println("Rating: " + rating);
    }

    public boolean isLongMovie() {
        return duration > 120;
    }

    @Override
    public String toString() {
        return "Film{" +
                "title='" + title + '\'' +
                ", genre='" + genre + '\'' +
                ", duration=" + duration +
                ", rating=" + rating +
                '}';
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;

        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }

        Film film = (Film) obj;

        return duration == film.duration
                && Double.compare(rating, film.rating) == 0
                && title.equals(film.title)
                && genre.equals(film.genre);
    }

    @Override
    public int hashCode() {
        return Objects.hash(title, genre, duration, rating);
    }
}
