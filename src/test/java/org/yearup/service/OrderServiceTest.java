package org.yearup.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.yearup.models.Order;
import org.yearup.models.ShoppingCart;
import org.yearup.repository.OrderLineItemRepository;
import org.yearup.repository.OrderRepository;
import org.yearup.repository.ProfileRepository;
import org.yearup.service.OrderService;
import org.yearup.service.ShoppingCartService;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;


@ExtendWith(MockitoExtension.class)
public class OrderServiceTest {
    @Mock
    private OrderRepository orderRepository;
    @Mock
    private OrderLineItemRepository orderLineItemRepository;
    @Mock
    private ProfileRepository profileRepository;
    @Mock
    private ShoppingCartService shoppingCartService;

    private OrderService orderService;

    @BeforeEach
    void setUp() {
        orderService = new OrderService(orderRepository, orderLineItemRepository, profileRepository, shoppingCartService);
    }

    @Test
    void postOrder_EmptyCart_ReturnsNull() {
        ShoppingCart cart = mock(ShoppingCart.class);
        when(cart.getItems()).thenReturn(Map.of());
        when(shoppingCartService.getByUserId(4)).thenReturn(cart);

        when(shoppingCartService.getByUserId(4)).thenReturn(cart);

        Order actual = orderService.postOrder(4);

        assertNull(actual);
        verify(orderRepository, never()).save(any());
        verify(shoppingCartService, never()).delete(4);
    }
}
