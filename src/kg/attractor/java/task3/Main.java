package kg.attractor.java.task3;

import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        var movies = new ArrayList<>(List.of(
                new Movie("Inception", 2010, 8.8),
                new Movie("The Matrix", 1999, 8.7),
                new Movie("Interstellar", 2014, 8.6),
                new Movie("Tenet", 2020, 7.3),
                new Movie("The Dark Knight", 2008, 9.0)
        ));

        movies.sort(Movie::byYear);
        movies.forEach(Movie::print);
        System.out.println();

        movies.sort(Movie::byRatingDesc);
        movies.forEach(Movie::print);
        System.out.println();

        movies.removeIf(movie -> movie.getRating() < 8.0);
        movies.forEach(Movie::print);
    }
}


