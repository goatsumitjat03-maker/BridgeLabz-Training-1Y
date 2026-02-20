class Item {
    int itemCode;
    String itemName;
    double price;

    double totalCost(int quantity) {
        return price * quantity;
    }

    void display(int quantity) {
        System.out.println("Item Code: " + itemCode);
        System.out.println("Item Name: " + itemName);
        System.out.println("Price: " + price);
        System.out.println("Total Cost: " + totalCost(quantity));
    }

    public static void main(String[] args) {
        Item i = new Item();

        i.itemCode = 1;
        i.itemName = "Pen";
        i.price = 10;

        i.display(5);
    }
}