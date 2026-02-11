package ru.netology.bffservice.models;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderItemBff {
    private int id;
    private int orderId;
    private String product;
    private int quantity;
    private  double price;
}
