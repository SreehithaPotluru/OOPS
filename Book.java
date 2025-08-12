public class Book {
    private String title;
    private String author;
    private double price;
    {
        System.out.println("Welcome to the Online Bookstore!");
    }

    public Book(String title, String author, double price) {
        this.title = title;
        this.author = author;
        setPrice(price);  
    }
    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }
    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public double getPrice() {
        return price;
    }

    
    public void setPrice(double price) {
        if (price > 0) {
            this.price = price;
        } else {
            System.out.println("Error: Price must be positive.");
        }
    }

    
    public void displayDetails() {
        System.out.println("Book Title : " + title);
        System.out.println("Author     : " + author);
        System.out.println("Price      : ₹" + price);
    }

    
    public static void main(String[] args) {
        Book b1 = new Book("The Alchemist", "Paulo Coelho", 399.0);
        b1.displayDetails();

        System.out.println();

        Book b2 = new Book("Unknown Book", "Anonymous", -100); // Invalid price
        b2.setPrice(250.5); // Correcting price
        b2.displayDetails();
    }
}

