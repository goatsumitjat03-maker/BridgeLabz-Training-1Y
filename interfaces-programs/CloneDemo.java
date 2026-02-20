class Prototype implements Cloneable {
    int value = 42;
    public Object clone() throws CloneNotSupportedException {
        return super.clone();
    }
}

public class CloneDemo {
    public static void main(String[] args) throws Exception {
        Prototype p = new Prototype();
        Prototype copy = (Prototype) p.clone();
        System.out.println("Prototype cloned with value " + copy.value);
    }
}