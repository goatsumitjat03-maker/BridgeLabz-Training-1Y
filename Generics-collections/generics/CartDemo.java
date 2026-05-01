import java.util.*;

class Cart<T> {
    List<T> items = new ArrayList<>();

    void addItem(T item) {
        items.add(item);
    }

    void removeItem(T item) {
        items.remove(item);
    }

    void displayItems() {
        for (T item : items) {
            System.out.println(item);
        }
    }
}

// Example product classes
class Electronics {
    String name;
    Electronics(String name) { this.name = name; }
    public String toString() { return name; }
}

class Clothing {
    String name;
    Clothing(String name) { this.name = name; }
    public String toString() { return name; }
}

class CartDemo {
    public static void main(String[] args) {
        Cart<Electronics> eCart = new Cart<>();
        eCart.addItem(new Electronics("Mobile"));
        eCart.addItem(new Electronics("Laptop"));

        Cart<Clothing> cCart = new Cart<>();
        cCart.addItem(new Clothing("Shirt"));
        cCart.addItem(new Clothing("Jeans"));

        System.out.println("Electronics Cart:");
        eCart.displayItems();

        System.out.println("Clothing Cart:");
        cCart.displayItems();
    }
}