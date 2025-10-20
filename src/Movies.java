import java.util.HashMap;
import java.util.Map;

public class Movies {
    final private HashMap<String, Movie> movies = new HashMap<>();

    public boolean movieExists(String name) {
        return movies.containsKey(name);
    }

    public boolean increase_views(String name) {
        Movie movie = movies.get(name);
        if (movie == null) return false;
        movie.increaseViews();
        return true;
    }

    public boolean addMovie(String name, String ageRating) {
        String key = name.toLowerCase();
        if (movies.containsKey(key)) {
            return false;
        }
        movies.put(key, new Movie(name,ageRating));
        return true;
    }

    public boolean rateMovie(String name, float rating) {
        if (rating > 5 || rating < 0) {
            return false;
        }
        Movie movie = movies.get(name.toLowerCase());
        if (movie == null) return false;
        return movie.rate(rating);

    }

    public void showMovies() {
        System.out.println("Displaying the full collection:");
        for (Map.Entry<String, Movie> entry: movies.entrySet()) {
            entry.getValue().displayMovieInformation();
        }
    }
}
