package Taskw3;
import java.util.ArrayList;


class MenuItem {

    private int itemId;
    private String itemName;
    private double price;

    MenuItem(int itemId, String itemName, double price) {
        this.itemId = itemId;
        this.itemName = itemName;
        this.price = price;
    }

    public int getItemId() {
        return itemId;
    }

    public String getItemName() {
        return itemName;
    }

    public double getPrice() {
        return price;
    }

    void displayItem() {
        System.out.println(itemId + ". " + itemName + " - Rs." + price);
    }
}

class Customer {

    private int customerId;
    private String customerName;

    Customer(int customerId, String customerName) {
        this.customerId = customerId;
        this.customerName = customerName;
    }

    public String getCustomerName() {
        return customerName;
    }
}



class Order {

    private Customer customer;
    private ArrayList<MenuItem> orderItems = new ArrayList<>();

    Order(Customer customer) {
        this.customer = customer;
    }

    void addItem(MenuItem item) {
        orderItems.add(item);
        System.out.println(item.getItemName() + " added to order.");
    }

    double calculateTotal() {

        double total = 0;

        for (MenuItem item : orderItems) {
            total += item.getPrice();
        }

        return total;
    }

    double calculateDiscount() {

        double total = calculateTotal();

        if (total >= 1000) {
            return total * 0.10;
        }

        return 0;
    }

    double calculateFinalBill() {
        return calculateTotal() - calculateDiscount();
    }

    void displayOrder() {

        System.out.println("\n----- ORDER BILL -----");
        System.out.println("Customer: " + customer.getCustomerName());

        System.out.println("\nOrdered Items:");

        for (MenuItem item : orderItems) {
            System.out.println(item.getItemName() +
                    " - Rs." + item.getPrice());
        }

        System.out.println("\nTotal Amount: Rs." + calculateTotal());
        System.out.println("Discount: Rs." + calculateDiscount());
        System.out.println("Final Bill: Rs." + calculateFinalBill());
    }
}
class Restaurant {

    private String restaurantName;
    private ArrayList<MenuItem> menu = new ArrayList<>();

    Restaurant(String restaurantName) {
        this.restaurantName = restaurantName;
    }

    void addMenuItem(MenuItem item) {
        menu.add(item);
    }

    void displayMenu() {

        System.out.println("\n----- " + restaurantName + " MENU -----");

        for (MenuItem item : menu) {
            item.displayItem();
        }
    }
}
public class RestaaurentOrderManagement {

    public static void main(String[] args) {

        Restaurant restaurant = new Restaurant("Food Paradise");

        MenuItem item1 = new MenuItem(1, "Pizza", 250);
        MenuItem item2 = new MenuItem(2, "Burger", 150);
        MenuItem item3 = new MenuItem(3, "Biryani", 300);
        MenuItem item4 = new MenuItem(4, "Ice Cream", 100);
        MenuItem item5 = new MenuItem(5, "Family Meal", 500);

        restaurant.addMenuItem(item1);
        restaurant.addMenuItem(item2);
        restaurant.addMenuItem(item3);
        restaurant.addMenuItem(item4);
        restaurant.addMenuItem(item5);

        restaurant.displayMenu();

        Customer customer = new Customer(101, "Madhan");

        Order order = new Order(customer);

        System.out.println("\n----- PLACE ORDER -----");

        order.addItem(item1);
        order.addItem(item3);
        order.addItem(item5);

        order.displayOrder();
    }
}
