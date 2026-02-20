class Base {
    void process() {
        System.out.println("Base processing");
    }
}

class Derived extends Base {
    @Override
    void process() {
        System.out.println("Derived processing");
    }
}

public class Main15 {
    public static void main(String[] args) {
        Base b = new Derived();
        b.process();
    }
}