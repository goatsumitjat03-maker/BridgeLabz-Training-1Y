abstract class FoodItem {
    private String itemName;
    private double price;
    private int quantity;

    public FoodItem(String itemName, double price, int quantity) {
        this.itemName = itemName;
        this.price = price;
        this.quantity = quantity;
    }

    public String getItemName() { return itemName; }
    public double getPrice() { return price; }
    public int getQuantity() { return quantity; }

    public abstract double calculateTotalPrice();

    public void getItemDetails() {
        System.out.println("Item: " + itemName + ", Price: " + price + ", Quantity: " + quantity);
    }
}

interface Discountable {
    double applyDiscount();
    String getDiscountDetails();
}

class VegItem extends FoodItem implements Discountable {
    public VegItem(String name, double price, int quantity) { super(name, price, quantity); }
    public double calculateTotalPrice() { return getPrice() * getQuantity(); }
    public double applyDiscount() { return calculateTotalPrice() * 0.1; }
    public String getDiscountDetails() { return "10% discount on Veg"; }
}

class NonVegItem extends FoodItem implements Discountable {
    public NonVegItem(String name, double price, int quantity) { super(name, price, quantity); }
    public double calculateTotalPrice() { return (getPrice() * getQuantity()) + 50; }
    public double applyDiscount() { return calculateTotalPrice() * 0.05; }
    public String getDiscountDetails() { return "5% discount on Non-Veg"; }
}

public class MainFoodDelivery {
    public static void processOrder(FoodItem item) {
        double total = item.calculateTotalPrice();
        double discount = (item instanceof Discountable) ? ((Discountable)item).applyDiscount() : 0;
        double finalAmount = total - discount;
        System.out.println(item.getItemName() + " Final Amount: " + finalAmount);
    }

    public static void main(String[] args) {
        FoodItem f1 = new VegItem("Paneer Curry", 200, 2);
        FoodItem f2 = new NonVegItem("Chicken Biryani", 300, 1);
        processOrder(f1);
        processOrder(f2);
    }
}