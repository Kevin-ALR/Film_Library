public class Main {
    static void incrementViews(Movies movies, String name) {
        if (movies.increase_views(name)) {
            System.out.println(name + " views increased");
        } else {
            System.out.println(name + " not found");
        }
    }

    static void addMovie(Movies movies, String name, String ageRating) {
        if (movies.addMovie(name, ageRating)) {
            System.out.println(name + " added!");
        } else {
            System.out.println(name + " already exists!");
        }
    }

    static void rateMovie(Movies movies, String name, float rating) {
        if (movies.rateMovie(name, rating)) {
            System.out.println(name + " rated successfully!");
        } else if (rating > 5 || rating < 0){
            System.out.println("invalid rating!");
        } else
            System.out.println(name + " not found!");
    }

    public static void main(String[] args) {
        Movies my_movies = new Movies();

        my_movies.showMovies();

        addMovie(my_movies, "Big", "PG-13");
        addMovie(my_movies, "Star Wars", "PG");
        addMovie(my_movies, "Cinderella", "PG");

        my_movies.showMovies();

        addMovie(my_movies, "Cinderella", "PG");
        addMovie(my_movies, "Ice Age", "PG");

        my_movies.showMovies();

        incrementViews(my_movies, "Big");
        incrementViews(my_movies, "Ice Age");
        rateMovie(my_movies, "Ice Age", 3.1f);
        rateMovie(my_movies, "Ice Age", 4.5f);
        rateMovie(my_movies, "Ice Age", 3.9f);
        rateMovie(my_movies, "XXX", 3.9f);
        rateMovie(my_movies, "Cinderella", 7.2f);

        my_movies.showMovies();

        incrementViews(my_movies, "XXX");
    }
}
