class Order implements Runnable {
    String id;
    String restaurant;
    int time;
    int priority;

    Order(String id, String restaurant, int time, int priority) {
        this.id = id;
        this.restaurant = restaurant;
        this.time = time;
        this.priority = priority;
    }

    public void run() {
        long start = System.currentTimeMillis();
        System.out.println(Thread.currentThread().getName() + " handling Order " + id + " from " + restaurant + " (Priority " + priority + ")");
        System.out.println("Order " + id + " Picked up");
        try {
            Thread.sleep(time * 1000 / 2);
        } catch (InterruptedException e) {}
        System.out.println("Order " + id + " In Transit");
        try {
            Thread.sleep(time * 1000 / 2);
        } catch (InterruptedException e) {}
        System.out.println("Order " + id + " Delivered");
        long end = System.currentTimeMillis();
        System.out.println("Order " + id + " Total Delivery Time: " + (end - start) / 1000.0 + " seconds");
    }
}

public class FoodDelivery {
    public static void main(String[] args) {
        Thread o1 = new Thread(new Order("101", "Pizza Hut", 6, 10), "Agent A");
        Thread o2 = new Thread(new Order("102", "Dominos", 8, 5), "Agent B");
        Thread o3 = new Thread(new Order("103", "KFC", 10, 3), "Agent C");
        Thread o4 = new Thread(new Order("104", "Subway", 7, 5), "Agent D");
        Thread o5 = new Thread(new Order("105", "Burger King", 5, 10), "Agent E");

        o1.setPriority(10);
        o2.setPriority(5);
        o3.setPriority(3);
        o4.setPriority(5);
        o5.setPriority(10);

        o1.start();
        o2.start();
        o3.start();
        o4.start();
        o5.start();
    }
}
