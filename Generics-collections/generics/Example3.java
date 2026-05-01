class Fruit {
    String name;

    Fruit(String name) {
        this.name = name;
    }

    void show() {
        System.out.println(name);
    }
}

class Apple extends Fruit {
    Apple() {
        super("Apple");
    }
}

class Mango extends Fruit {
    Mango() {
        super("Mango");
    }
}

class FruitBox<T extends Fruit> {
    T fruit;

    void add(T fruit) {
        this.fruit = fruit;
    }

    void display() {
        fruit.show();
    }
}

public class Example3 {
    public static void main(String[] args) {
        FruitBox<Apple> box1 = new FruitBox<>();
        box1.add(new Apple());
        box1.display();

        FruitBox<Mango> box2 = new FruitBox<>();
        box2.add(new Mango());
        box2.display();

        // FruitBox<Car> box3 = new FruitBox<>(); ❌ ERROR (Car is not a Fruit)
    }
}