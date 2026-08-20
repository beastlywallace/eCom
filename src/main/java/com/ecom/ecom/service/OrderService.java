package com.ecom.ecom.service ;

import com.ecom.ecom.dto.OrderItemDTO;
import com.ecom.ecom.dto.OrderResponse;
import com.ecom.ecom.model.*;
import com.ecom.ecom.repository.OrderRepository;
import com.ecom.ecom.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class OrderService {
    private final CartService cartService;
    private final UserRepository userRepository;
    private final OrderRepository orderRepository;

    public Optional<OrderResponse> createOrder(String userId) {
        //Validate for cart items
        List<CartItem> cartItems = cartService.getCart(userId);
        if(cartItems.isEmpty()){
            return Optional.empty();

        }

        //validate for user
        Optional<User> userOptional = userRepository.findById(Long.valueOf(userId));
    if(userOptional.isEmpty()){
        return Optional.empty();
    }
    User user = userOptional.get();

        //calcuate total price for all the cart items
        BigDecimal totalPrice = cartItems.stream()
                .map(CartItem::getPrice)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        //create order
        Order order = new Order();
        order.setUser(user);
        order.setStatus(OrderStatus.CONFIRMED);
        order.setTotalAmount(totalPrice);

        List<OrderItem> orderItems = cartItems.stream()
                .map(item -> new OrderItem(
                                        null,
                                        item.getProduct(),
                        order,
                        item.getQuantity(),
                        item.getPrice()
                                ))
                .toList();
        order.setItems(orderItems);
        Order savedOrder = orderRepository.save(order);

        //clear cart items
        cartService.clearCart(userId);
        return Optional.of(mapToOrderResponse(savedOrder));


    }

    private OrderResponse mapToOrderResponse(Order order) {
        return new OrderResponse(
                order.getId(),
                order.getTotalAmount(),
                order.getStatus(),
                order.getItems().stream()
                        .map(orderItem -> new OrderItemDTO(
                                orderItem.getId(),
                                orderItem.getProduct().getId(),
                                orderItem.getQuantity(),
                                orderItem.getPrice(),
                                orderItem.getPrice().multiply(new BigDecimal(
                                        orderItem.getQuantity())
                        ))).toList(),
                                order.getCreatedAt()
        );
    }
}
