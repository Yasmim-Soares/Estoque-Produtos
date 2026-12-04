package entities;

public class Product {
    String name;
    Double price;
    int quantity;

    public Double totalValueinStock() {
        double valueStock = price * quantity;
        return valueStock;
    }

    public Integer addProducts(int quantity) {
        int add = this.quantity + quantity;
        return add;
    }

    public int removeProducts(int quantity) {
        int remove = this.quantity - quantity;
        return remove;
    }
}
