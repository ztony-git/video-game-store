package org.yearup.repository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.test.context.jdbc.Sql;
import org.yearup.models.CartItem;
import org.yearup.models.ShoppingCart;
import org.yearup.service.ShoppingCartService;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertNotNull;

@DataJpaTest
@Sql(scripts = "classpath:test-insert-data.sql", executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
public class ShoppingCartRepositoryTest {
    @Autowired
    private ShoppingCartRepository shoppingCartRepository;

    @Test
    void findByUserId_shouldReturn_userCartItems() {
        int userId = 1;

        List<CartItem> actual = shoppingCartRepository.findByUserId(userId);

        assertNotNull(actual, "Because user cart should exist in the database.");
    }

    @Test
    void findByUserIdAndProductId_shouldReturn_userCartItem() {
        int userId = 2;
        int productId = 1;

        CartItem actual = shoppingCartRepository.findByUserIdAndProductId(userId, productId);

        assertNotNull(actual, "Because user cart should exist in the database.");
    }


}
