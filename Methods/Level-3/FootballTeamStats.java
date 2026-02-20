import java.util.Random;

public class FootballTeamStats {

    public static int[] generateHeights(int size) {
        Random rand = new Random();
        int[] heights = new int[size];
        for (int i = 0; i < size; i++) {
            heights[i] = rand.nextInt(101) + 150; // 150 to 250 cm
        }
        return heights;
    }

    public static int findSum(int[] heights) {
        int sum = 0;
        for (int h : heights) sum += h;
        return sum;
    }

    public static double findMean(int[] heights) {
        return (double) findSum(heights) / heights.length;
    }

    public static int findShortest(int[] heights) {
        int min = heights[0];
        for (int h : heights) min = Math.min(min, h);
        return min;
    }

    public static int findTallest(int[] heights) {
        int max = heights[0];
        for (int h : heights) max = Math.max(max, h);
        return max;
    }

    public static void main(String[] args) {
        int[] heights = generateHeights(11);
        System.out.print("Player Heights: ");
        for (int h : heights) System.out.print(h + " ");
        System.out.println("\nShortest = " + findShortest(heights) + " cm");
        System.out.println("Tallest = " + findTallest(heights) + " cm");
        System.out.println("Mean Height = " + String.format("%.2f", findMean(heights)) + " cm");
    }
}
