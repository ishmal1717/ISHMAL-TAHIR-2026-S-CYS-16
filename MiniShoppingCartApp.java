import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class Customer {
    private String id;
    private String name;

    Customer(String id, String name) {
        this.id = id;
        this.name = name;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    void display() {
        System.out.println("\nCustomer: " + id + " | " + name);
    }
}

class Product {
    private String id;
    private String name;
    private double price;
    private int qty;

    Product(String id, String name, double price, int qty) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.qty = qty;
    }
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
    public int getQty() { return qty; }
    public void setQty(int qty) { this.qty = qty; }
    void display() {
        System.out.println(id + " | " + name + " | Price: " + price + " | Qty: " + qty + " | Subtotal: " + (price * qty));
    }
}

class ShoppingCart {
    private Customer customer;
    private List<Product> items = new ArrayList<>();

    ShoppingCart(Customer customer) {
        this.customer = customer;
    }
    public Customer getCustomer() { return customer; }
    public void setCustomer(Customer customer) { this.customer = customer; }
    public List<Product> getItems() { return items; }
    public void setItems(List<Product> items) { this.items = items; }
    void addProduct(Product p) {
        items.add(p);
    }
    void displayCart() {
        customer.display();
        for (Product p : items) {
            p.display();
        }
    }
}
public class MiniShoppingCartApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Customer ID: ");
        String cid = sc.nextLine().trim();

        System.out.print("Enter Customer Name: ");
        String cname = sc.nextLine().trim();
        ShoppingCart cart = new ShoppingCart(new Customer(cid, cname));
        System.out.print("How many products to add (at least 2)? ");
        int count = Integer.parseInt(sc.nextLine().trim());
        for (int i = 1; i <= count; i++) {
            System.out.println("\n Product " + i + " ");
            System.out.print("Product ID: ");
            String pid = sc.nextLine().trim();
            System.out.print("Product Name: ");
            String pname = sc.nextLine().trim();
            System.out.print("Price: ");
            double price = Double.parseDouble(sc.nextLine().trim());

            System.out.print("Quantity: ");
            int qty = Integer.parseInt(sc.nextLine().trim());

            cart.addProduct(new Product(pid, pname, price, qty));
        }

        cart.displayCart();
        sc.close();
    }
}