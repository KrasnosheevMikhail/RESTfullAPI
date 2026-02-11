package ru.netology.bffservice.models;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserData {
    private int id;
    private int userId;
    private double orderAmount;
    private String currency;
    private List<OrderItemBff> orderItems;

    public UserData(int id, int userId, String currency, List<OrderItemBff> orderItems) {
        this.id = id;
        this.userId = userId;
        this.currency = currency;
        this.orderItems = orderItems;
        this.setOrderAmount();
    }


    public void setOrderAmount() {
        double amount = 0;
        for (OrderItemBff oi : this.getOrderItems()) {
            amount += (oi.getPrice() * oi.getQuantity());
        }
        this.orderAmount = amount;
    }
}
