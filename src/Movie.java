public class Movie {
    final private String name;
    final private String ageRating;
    private int views;
    private float rating;
    private float cumulativeRating;
    private int ratingCount;

    public Movie(String name, String ageRating) {
        this.name = name;
        this.ageRating = ageRating;
        this.views = 0;
        this.rating = 0.0f;
        this.cumulativeRating = 0.0f;
        this.ratingCount = 0;
    }

    public String getName() { return this.name; }

    public boolean rate(float score) {
        cumulativeRating = cumulativeRating + score;
        ratingCount++;
        rating = cumulativeRating / ratingCount;
        return true;
    }

    public void increaseViews() {
        views++;
    }

    public void displayMovieInformation() {
        System.out.println("Movie name: " + name);
        System.out.println("Age rating: " + ageRating);
        System.out.println("Total Views: " + views);
        System.out.println("Rating: " + rating);
        System.out.println("Rating count:" + ratingCount + "\n");
    }
}
