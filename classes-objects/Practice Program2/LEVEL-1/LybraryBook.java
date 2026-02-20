class LybraryBook {
    String title;
    String author;
    double price;
    boolean available;

    Book(String t, String a, double p) {
        title = t;
        author = a;
        price = p;
        available = true;
    }

    void borrowBook() {
        if (available) {
            available = false;
            System.out.println("Book Borrowed");
        } else {
            System.out.println("Not Available");
        }
    }

    void display() {
        System.out.println(title + " " + author + " " + price + " " + available);
    }

    public static void main(String[] args) {
        Book b = new Book("Java", "James", 500);

        b.display();
        b.borrowBook();
        b.display();
    }
}