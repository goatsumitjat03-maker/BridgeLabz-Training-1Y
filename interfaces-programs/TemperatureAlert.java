import java.util.function.Predicate;

class TemperatureAlert {
    public static void main(String[] args) {
        Predicate<Double> alert = t -> t > 40.0;
        System.out.println(alert.test(42.5));
        System.out.println(alert.test(35.0));
    }
}