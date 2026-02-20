import java.util.function.Function;

class StringLengthChecker {
    public static void main(String[] args) {
        Function<String, Integer> lengthChecker = s -> s.length();
        System.out.println(lengthChecker.apply("Hello World"));
        System.out.println(lengthChecker.apply("Java"));
    }
}