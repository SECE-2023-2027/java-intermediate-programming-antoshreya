import java.util.Scanner;

class Product {
    
    private String productId;
    private String productName;
    private double price;
    private int stock;

    
    public Product(String productId, String productName, double price, int stock) {
        this.productId = productId;
        this.productName = productName;

        if (price < 0)
            this.price = 0.0;
        else
            this.price = price;

        if (stock < 0)
            this.stock = 0;
        else
            this.stock = stock;
    }

    // Getters
    public String getProductId() {
        return productId;
    }

    public String getProductName() {
        return productName;
    }

    public double getPrice() {
        return price;
    }

    public int getStock() {
        return stock;
    }

    // Setters
    public void setProductId(String productId) {
        this.productId = productId;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public void setPrice(double price) {
        if (price < 0)
            this.price = 0.0;
        else
            this.price = price;
    }

    public void setStock(int stock) {
        if (stock < 0)
            this.stock = 0;
        else
            this.stock = stock;
    }

    
    public void applyDiscount(double percentage) {
        price = price - (price * percentage / 100);
    }
}

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Product ID: ");
        String id = sc.nextLine();

        System.out.print("Enter Product Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Price: ");
        double price = sc.nextDouble();

        System.out.print("Enter Stock Quantity: ");
        int stock = sc.nextInt();

        
        Product p = new Product(id, name, price, stock);

        System.out.print("Enter Discount Percentage: ");
        double discount = sc.nextDouble();

        
        p.applyDiscount(discount);

        
        System.out.println("\nProduct Details");
        System.out.println("Product ID: " + p.getProductId());
        System.out.println("Product Name: " + p.getProductName());
        System.out.println("Price after Discount: " + p.getPrice());
        System.out.println("Stock Quantity: " + p.getStock());

        sc.close();
    }
}