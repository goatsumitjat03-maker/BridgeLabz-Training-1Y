class CarRental {
    String customerName;
    String carModel;
    int rentalDays;
    double rentPerDay = 1000;

    CarRental(String c, String m, int d) {
        customerName = c;
        carModel = m;
        rentalDays = d;
    }

    double totalCost() {
        return rentalDays * rentPerDay;
    }

    void display() {
        System.out.println(customerName);
        System.out.println(carModel);
        System.out.println("Total Cost: " + totalCost());
    }

    public static void main(String[] args) {
        CarRental c = new CarRental("Sumit", "Swift", 3);
        c.display();
    }
}