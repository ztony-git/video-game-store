package org.yearup.service;

import org.springframework.stereotype.Service;
import org.yearup.models.*;
import org.yearup.repository.OrderLineItemRepository;
import org.yearup.repository.OrderRepository;
import org.yearup.repository.ProfileRepository;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Map;

@Service
public class OrderService {
    private final OrderRepository orderRepository;
    private final OrderLineItemRepository orderLineItemRepository;
    private final ProfileRepository profileRepository;
    private final ShoppingCartService shoppingCartService;

    public OrderService(OrderRepository orderRepository, OrderLineItemRepository orderLineItemRepository,ProfileRepository profileRepository, ShoppingCartService shoppingCartService) {
        this.orderRepository = orderRepository;
        this.orderLineItemRepository = orderLineItemRepository;
        this.profileRepository = profileRepository;
        this.shoppingCartService = shoppingCartService;
    }

    public Order postOrder(int userId) {
        Order order = new Order();

        // transform shopping cart to order
        ShoppingCart userCart = shoppingCartService.getByUserId(userId);

        Map<Integer, ShoppingCartItem> items = userCart.getItems();

        if (items.isEmpty()) {
            return null;
        }

        order.setOrderId(0);
        order.setUserId(userId);
        order.setDate(LocalDateTime.now());
        order.setAddress(profileRepository.findById(userId).get().getAddress());
        order.setCity(profileRepository.findById(userId).get().getCity());
        order.setState(profileRepository.findById(userId).get().getState());
        order.setZip(profileRepository.findById(userId).get().getZip());

        BigDecimal totalPrice = new BigDecimal("0.00");
        for (ShoppingCartItem item : items.values()) {
            OrderLineItem orderLineItem = new OrderLineItem(
                    item.getProductId(),
                    item.getProduct().getPrice(),
                    item.getQuantity(),
                    item.getDiscountPercent()
            );

            order.add(orderLineItem);
        }
        order.setShippingAmount(totalPrice);

        Order savedOrder = orderRepository.save(order);
        shoppingCartService.delete(userId);

        return savedOrder;
    }
}
