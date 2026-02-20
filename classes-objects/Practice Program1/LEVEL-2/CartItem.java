class CartItem {
    String itemName;
    double price;
    int quantity;

    void addItem(int qty) {
        quantity = quantity + qty;
        System.out.println(qty + " item(s) added.");
    }

    void removeItem(int qty) {
        if (quantity >= qty) {
            quantity = quantity - qty;
            System.out.println(qty + " item(s) removed.");
        } else {
            System.out.println("Not enough items to remove.");
        }
    }

    double totalCost() {
        return price * quantity;
    }

    void display() {
        System.out.println("Item Name: " + itemName);
        System.out.println("Price: " + price);
        System.out.println("Quantity: " + quantity);
        System.out.println("Total Cost: " + totalCost());
    }

    public static void main(String[] args) {
        CartItem c = new CartItem();

        c.itemName = "Book";
        c.price = 200;
        c.quantity = 2;

        c.addItem(3);
        c.removeItem(1);
        c.display();
    }
}