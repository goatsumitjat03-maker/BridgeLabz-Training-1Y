import java.util.ArrayList;
import java.util.Objects;

public class ProductRatings {

    public static void main(String[] args) {

        int[] ratingsArray = {5, 4, 3, 5};

        ArrayList<Integer> ratingsList = new ArrayList<>();
        ratingsList.add(4);
        ratingsList.add(null);
        ratingsList.add(5);
        ratingsList.add(3);

        ArrayList<Integer> combined = new ArrayList<>();

        for (int r : ratingsArray) {
            combined.add(r);
        }

        for (Integer r : ratingsList) {
            if (Objects.nonNull(r)) {
                combined.add(r);
            }
        }

        int sum = 0;

        for (Integer r : combined) {
            sum += r;
        }

        double avg = (double) sum / combined.size();

        System.out.println("Average rating = " + avg);
    }
}