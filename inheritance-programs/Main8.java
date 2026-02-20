class Printer {
    void print(String msg) {
        System.out.println(msg);
    }
}

class ColorPrinter extends Printer {
    @Override
    void print(String msg) {
        System.out.println("Color: " + msg);
    }
}

public class Main8 {
    public static void main(String[] args) {
        Printer p = new ColorPrinter();
        p.print("Hello");
    }
}