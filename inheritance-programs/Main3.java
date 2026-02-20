class Bird {
    void fly() {
        System.out.println("Bird flying");
    }
}

class Sparrow extends Bird {
    void fly() {
        System.out.println("Sparrow flying");
    }
}

public class Main3 {
    public static void main(String[] args) {
        Bird b = new Sparrow();
        b.fly();
    }
}