abstract class Animal {
    void eat() {
        System.out.println("Animal eating");
    }
    abstract void sound();
}

class Dog extends Animal {
    void sound() {
        System.out.println("Dog barks");
    }
}

public class Main9 {
    public static void main(String[] args) {
        Animal a = new Dog();
        a.eat();
        a.sound();
    }
}