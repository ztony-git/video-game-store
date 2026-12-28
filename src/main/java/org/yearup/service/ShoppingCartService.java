package org.yearup.service;

import org.springframework.stereotype.Service;
import org.yearup.models.CartItem;
import org.yearup.models.Product;
import org.yearup.models.ShoppingCart;
import org.yearup.models.ShoppingCartItem;
import org.yearup.repository.ShoppingCartRepository;

import java.util.List;

@Service
public class ShoppingCartService
{
    // a shopping cart is built from cart rows plus a product lookup for each row
    private final ShoppingCartRepository shoppingCartRepository;
    private final ProductService productService;

    public ShoppingCartService(ShoppingCartRepository shoppingCartRepository, ProductService productService)
    {
        this.shoppingCartRepository = shoppingCartRepository;
        this.productService = productService;
    }

    public ShoppingCart getByUserId(int userId) {
        // load the user's cart rows, look up each product, and build the ShoppingCart
        ShoppingCart userCart = new ShoppingCart();

        List<CartItem> userCartItems = shoppingCartRepository.findByUserId(userId);

        for (CartItem cartItem : userCartItems) {
            Product product = productService.getById(cartItem.getProductId());
            ShoppingCartItem shoppingCartItem = new ShoppingCartItem();

            if (product == null) {
                continue;
            }

            shoppingCartItem.setProduct(product);
            shoppingCartItem.setQuantity(cartItem.getQuantity());

            userCart.add(shoppingCartItem);
        }

        return userCart;
    }

    // add additional methods here
    public ShoppingCart addToCart(int productId, int userId) {
        CartItem cartItem = shoppingCartRepository.findByUserIdAndProductId(userId, productId);

        if (cartItem != null) {
            cartItem.setQuantity(cartItem.getQuantity() + 1);
        } else {
            cartItem = new CartItem();
            cartItem.setQuantity(1);
            cartItem.setUserId(userId);
            cartItem.setProductId(productId);
        }

        shoppingCartRepository.save(cartItem);

        return getByUserId(userId);
    }

    public ShoppingCart update(CartItem cartItem, int productId, int userId) {
        CartItem existingCartItem = shoppingCartRepository.findByUserIdAndProductId(userId, productId);

        if  (existingCartItem == null) {
            return null;
        }

        existingCartItem.setQuantity(cartItem.getQuantity());
        shoppingCartRepository.save(existingCartItem);

        return getByUserId(userId);
    }

    public ShoppingCart delete(int userId) {
        List<CartItem> cartItems = shoppingCartRepository.findByUserId(userId);
        for (CartItem cartItem : cartItems) {
            shoppingCartRepository.delete(cartItem);
        }

        return getByUserId(userId);
    }
}
