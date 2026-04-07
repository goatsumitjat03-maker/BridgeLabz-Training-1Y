import java.util.ArrayList;

public class SensorDataLogger {

    static ArrayList<Double> data = new ArrayList<>();

    public static void addData(double value) {
        data.add(value);
    }

    public static void addData(Double value) {
        if (value != null) {
            data.add(value);
        }
    }

    public static void main(String[] args) {

        addData(25.5);
        addData(30.2);
        addData(Double.valueOf(28.7));
        addData(null);

        double sum = 0;

        for (Double d : data) {
            sum += d;
        }

        System.out.println("Total entries = " + data.size());
        System.out.println("Sum = " + sum);
    }
}