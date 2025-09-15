import java.util.ArrayList;

public class Order {
    ArrayList<OrderLine> orderLines = new ArrayList<>();
    Customer customer;

    Order(Customer customer) {
        this.customer = customer;
    }

    public double calculatePrice() {
        // Calculate the total price of all items before applying discount
        double totalPrice = 0;
        for (OrderLine orderLine : orderLines) {
            int quantity = orderLine.getQuantity();
            Product product = orderLine.getProduct();
            double price =  product.getPrice();
            double basePrice = calculateBasePrice(price, quantity);
            totalPrice += basePrice;
        }

        // Calculate the discount and subtract it from the total price
        double discount = totalPrice * customer.getDiscount();
        totalPrice = totalPrice - discount;

        return totalPrice;
    }

    private static double calculateBasePrice(double price, int quantity) {
        return price * quantity;
    }

    public void addItem(Product product, int quantity) {
        OrderLine orderLine = new OrderLine(product, quantity);
        orderLines.add(orderLine);
    }
}
