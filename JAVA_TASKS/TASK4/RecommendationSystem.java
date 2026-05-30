import java.util.*;

public class RecommendationSystem {

    public static void main(String[] args) {

        HashMap<String, Integer> movies = new HashMap<>();

        movies.put("Avengers", 5);
        movies.put("Interstellar", 4);
        movies.put("Avatar", 5);
        movies.put("Titanic", 2);
        movies.put("Joker", 3);

        System.out.println("User Ratings");
        System.out.println("----------------");

        for (String movie : movies.keySet()) {
            System.out.println(movie + " : " + movies.get(movie));
        }

        System.out.println("\nRecommended Movies");
        System.out.println("-------------------");

        for (String movie : movies.keySet()) {

            if (movies.get(movie) >= 4) {
                System.out.println(movie);
            }
        }
    }
}