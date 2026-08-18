package com.ecom.ecom.repository;

import com.ecom.ecom.model.CartItem;
import com.ecom.ecom.model.Product;
import com.ecom.ecom.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CartItemRepository extends JpaRepository<CartItem, Long> {
    CartItem findByUserAndProduct(User user, Product product);
}
