package org.example.pruebatecnicabahia26.application.port.in;

public class CreateOrderCommand {

    private final String customerName;
    private final String product;
    private final int quantity;

    public CreateOrderCommand(String customerName, String product, int quantity) {
        this.customerName = customerName;
        this.product = product;
        this.quantity = quantity;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getProduct() {
        return product;
    }

    public int getQuantity() {
        return quantity;
    }
}
