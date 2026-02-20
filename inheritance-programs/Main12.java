class Calculator {
    int add(int a, int b) {
        return a + b;
    }
}

class AdvancedCalculator extends Calculator {
}

public class Main12 {
    public static void main(String[] args) {
        AdvancedCalculator ac = new AdvancedCalculator();
        System.out.println(ac.add(5, 3));
    }
}