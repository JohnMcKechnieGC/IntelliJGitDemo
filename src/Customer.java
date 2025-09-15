public class Customer {
    private double discount;

    Customer() {
        this.discount = 0;
    }

    Customer(double discount) {
        this.discount = discount;
    }


    public double getDiscount() {
        return discount;
    }

    public void setDiscount(double discount) {
        this.discount = discount;
    }
}
