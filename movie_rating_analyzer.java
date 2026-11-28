public class MovieRating {
    public static void main(String[] args) {
        double[] ratings = {4.5, 3.8, 5.0, 4.2, 4.7};

        double total = 0;
        double highest = ratings[0];

        for (double rating : ratings) {
            total += rating;

            if (rating > highest) {
                highest = rating;
            }
        }

        System.out.println("Average Rating: " +
                total / ratings.length);
        System.out.println("Highest Rating: " + highest);
    }
}
