public class Product {
    // Attributes
    private String id;
    private String name;
    private double price;
    private double discount;

    // Constructor
    public Product(String id, String name, double price, double discount) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.discount = discount;
    }

    // Getter methods
    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public double getDiscount() {
        return discount;
    }

    // Method to calculate price after discount
    public double priceAfterDiscount() {
        return price - (price * (discount / 100));
    }

    // Method to calculate final price after adding 5% VAT
    public double finalPrice() {
        double afterDiscount = priceAfterDiscount();
        return afterDiscount + (afterDiscount * 0.05);
    }

    // Main method
    public static void main(String[] args) {
        // Create two products
        Product p1 = new Product("P001", "Laptop", 1000.0, 10.0);
        Product p2 = new Product("P002", "Smartphone", 500.0, 15.0);

        // Print details for Product 1
        System.out.println("Product: " + p1.getName());
        System.out.println("Original Price: $" + p1.getPrice());
        System.out.println("Price After " + p1.getDiscount() + "% Discount: $" + p1.priceAfterDiscount());
        System.out.println("Final Price with 5% VAT: $" + p1.finalPrice());
        System.out.println("----------------------------------");

        // Print details for Product 2
        System.out.println("Product: " + p2.getName());
        System.out.println("Original Price: $" + p2.getPrice());
        System.out.println("Price After " + p2.getDiscount() + "% Discount: $" + p2.priceAfterDiscount());
        System.out.println("Final Price with 5% VAT: $" + p2.finalPrice());
}
}