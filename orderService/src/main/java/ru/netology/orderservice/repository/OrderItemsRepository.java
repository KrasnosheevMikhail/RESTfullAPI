package ru.netology.orderservice.repository;

import ru.netology.orderservice.models.OrderItem;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

public class OrderItemsRepository {
    private final Map<Integer, OrderItem> orderItems = new ConcurrentHashMap<>();

    public OrderItemsRepository() {
        itemsRepositoryInit();
    }


    public List<OrderItem> getAllOrderItems() {
        return new ArrayList<>(orderItems.values());
    }

    public List<OrderItem> getOrderItemsById(int orderId) {
        return getAllOrderItems().stream()
                .filter(item -> item.getOrderId() == orderId)
                .collect(Collectors.toList());
    }

    private void itemsRepositoryInit() {
        OrderItem oi1 = new OrderItem(1, 1, "сахар", 2, 54);
        OrderItem oi2 = new OrderItem(2, 1, "батон", 1, 29);
        OrderItem oi3 = new OrderItem(3, 2, "молоко", 6, 89);
        OrderItem oi4 = new OrderItem(4, 3, "сыр", 1, 790);
        OrderItem oi5 = new OrderItem(5, 2, "снежок", 2, 56);
        orderItems.put(1, oi1);
        orderItems.put(2, oi2);
        orderItems.put(3, oi3);
        orderItems.put(4, oi4);
        orderItems.put(5, oi5);

    }


}
