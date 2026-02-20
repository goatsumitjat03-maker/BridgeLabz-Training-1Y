class MobilePhone {
    String brand;
    String model;
    double price;

    void display() {
        System.out.println("Brand: " + brand);
        System.out.println("Model: " + model);
        System.out.println("Price: " + price);
    }

    public static void main(String[] args) {
        MobilePhone m = new MobilePhone();

        m.brand = "Samsung";
        m.model = "Galaxy A15";
        m.price = 18000;

        m.display();
    }
}