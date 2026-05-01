class Order implements Runnable {
    private int id;
    private String restaurant;
    private int time;

    public Order(int id, String restaurant, int time) {
        this.id = id;
        this.restaurant = restaurant;
        this.time = time;
    }

    public void run() {
        long start = System.currentTimeMillis();
        String agent = Thread.currentThread().getName();

        System.out.println("Order " + id + " picked up by " + agent);
        try { Thread.sleep(time * 1000); } catch (Exception e) {}

        System.out.println("Order " + id + " in transit by " + agent);
        try { Thread.sleep(time * 1000); } catch (Exception e) {}

        System.out.println("Order " + id + " delivered by " + agent);

        long end = System.currentTimeMillis();
        System.out.println("Order " + id + " total delivery time: " + (end - start) + " ms");
    }
}

public class Example3 {
    public static void main(String[] args) {
        Thread o1 = new Thread(new Order(1, "Dominos", 2), "Agent-1");
        Thread o2 = new Thread(new Order(2, "KFC", 3), "Agent-2");
        Thread o3 = new Thread(new Order(3, "PizzaHut", 1), "Agent-3");
        Thread o4 = new Thread(new Order(4, "BurgerKing", 2), "Agent-4");
        Thread o5 = new Thread(new Order(5, "Subway", 3), "Agent-5");

        o1.setPriority(10);
        o2.setPriority(5);
        o3.setPriority(3);
        o4.setPriority(5);
        o5.setPriority(3);

        o1.start();
        o2.start();
        o3.start();
        o4.start();
        o5.start();
    }
}