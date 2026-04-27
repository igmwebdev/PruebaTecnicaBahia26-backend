package org.example.pruebatecnicabahia26.adapter.in.rest;

import javax.validation.constraints.Min;
import javax.validation.constraints.NotBlank;

public class CreateOrderRequest {

    @NotBlank
    private String customerName;

    @NotBlank
    private String product;

    @Min(1)
    private int quantity;

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getProduct() {
        return product;
    }

    public void setProduct(String product) {
        this.product = product;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
}
