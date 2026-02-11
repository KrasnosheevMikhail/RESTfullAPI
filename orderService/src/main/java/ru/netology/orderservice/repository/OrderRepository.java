package ru.netology.orderservice.repository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import ru.netology.orderservice.models.Order;
import ru.netology.orderservice.models.OrderItem;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

@Repository
public class OrderRepository {
    private final OrderItemsRepository orderItemsRepository;

    private final Map<Integer, Order> orders = new ConcurrentHashMap<>();

    @Autowired
    public OrderRepository(OrderItemsRepository orderItemsRepository) {
        this.orderItemsRepository = orderItemsRepository;
        orderInit();
    }

    public List<Order> getAllOrders() {
        return new ArrayList<>(orders.values());
    }

    public List<Order> getOrderByUserId(int userId) {
        return getAllOrders().stream()
                .filter(order -> order.getUserId() == userId)
                .collect(Collectors.toUnmodifiableList());
    }

    public Optional<Order> getOrderByOrderId(int orderId) {
        return Optional.ofNullable(orders.get(orderId));
    }

    private void orderInit() {
        List<OrderItem> itemList1 = orderItemsRepository.getOrderItemsById(1);
        List<OrderItem> itemList2 = orderItemsRepository.getOrderItemsById(2);
        List<OrderItem> itemList3 = orderItemsRepository.getOrderItemsById(3);

        Order or1 = new Order(1, 1, "RUR", itemList1);
        Order or2 = new Order(2, 1, "RUR", itemList2);
        Order or3 = new Order(3, 2, "RUR", itemList3);
        orders.put(1, or1);
        orders.put(2, or2);
        orders.put(3, or3);
    }


}
