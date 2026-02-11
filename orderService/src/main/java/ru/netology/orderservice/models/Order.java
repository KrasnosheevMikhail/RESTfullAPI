package ru.netology.orderservice.models;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class Order {
    private int id;
    private int userId;
    private double orderAmount;
    private String currency;
    private List<OrderItem> orderItems;

    public Order(int id, int userId, String currency, List<OrderItem> orderItems) {
        this.id = id;
        this.userId = userId;
        this.currency = currency;
        this.orderItems = orderItems;
        this.setOrderAmount();
    }


    public void setOrderAmount() {
        double amount = 0;
        for (OrderItem oi : this.getOrderItems()) {
            amount += (oi.getPrice() * oi.getQuantity());
        }
        this.orderAmount = amount;
    }
}



