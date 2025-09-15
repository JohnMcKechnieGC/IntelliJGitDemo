public class Main {
    public static void main(String[] args) {
        // An updated version
        // Create a test customer
        Customer john = new Customer(0.1);

        // Create some test products
        Product coffee = new Product("Coffee", "A nice cup of coffee", 2.50);
        Product sandwich = new Product("Sandwich", "A tasty sandwich", 3.00);

        // Create a new order for our test customer
        Order order = new Order(john);
        order.addItem(coffee, 1);
        order.addItem(sandwich, 2);

        // Get the price of the order
        double price = order.calculatePrice();

        // Print out the price of the order
        System.out.printf("The order price is £%.2f\n", price);
    }
}
