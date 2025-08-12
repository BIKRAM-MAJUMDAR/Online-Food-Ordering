package com.bikram.repository;

import com.bikram.model.Cart;
import com.bikram.model.CartItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CartItemRepository  extends JpaRepository<CartItem,Long> {

    public Cart findByCustomerId(Long userId);


}
