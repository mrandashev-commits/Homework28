package kg.attractor.java.task3;

public class Movie {
    private final String title;
    private final int year;
    private final double rating;

    public Movie(String title, int year, double rating) {
        this.title = title;
        this.year = year;
        this.rating = rating;
    }

    public String getTitle() {
        return title;
    }

    public int getYear() {
        return year;
    }

    public double getRating() {
        return rating;
    }

    public static int byYear(Movie m1, Movie m2) {
        return Integer.compare(m1.year, m2.year);
    }

    public static int byRatingDesc(Movie m1, Movie m2) {
        return Double.compare(m2.rating, m1.rating);
    }

    public void print() {
        System.out.printf("%s (%d) - %.1f%n", title, year, rating);
    }
}


