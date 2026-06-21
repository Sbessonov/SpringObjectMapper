package com.code.objectmapper.service;

import com.code.objectmapper.entity.*;
import com.code.objectmapper.model.ItemDto;
import com.code.objectmapper.model.OrderDto;
import com.code.objectmapper.model.OrderUpdateDto;
import com.code.objectmapper.repository.CustomerRepository;
import com.code.objectmapper.repository.OrderRepository;
import com.code.objectmapper.repository.ProductRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tools.jackson.databind.ObjectMapper;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class OrderService {
    private final OrderRepository orderRepository;
    private final ProductRepository productRepository;
    private final CustomerRepository customerRepository;
    private final ObjectMapper objectMapper;

    public Order createOrder(OrderDto request) {
        Customer customer = customerRepository.findById(request.getCustomerId())
                .orElseThrow(() -> new EntityNotFoundException("Покупатель не найден"));

        Order order = new Order();
        order.setCustomer(customer);
        order.setOrderDate(LocalDateTime.now());
        order.setShippingAddress(request.getShippingAddress());
        order.setOrderStatus(OrderStatus.IN_PROGRESS);

        BigDecimal total = BigDecimal.ZERO;
        for (ItemDto itemReq : request.getItems()) {
            Product product = productRepository.findById(itemReq.getProductId())
                    .orElseThrow(() -> new EntityNotFoundException("Продукт не найден: " + itemReq.getProductId()));
            if (product.getQuantityInStock() < itemReq.getQuantity()) {
                throw new RuntimeException("Недостаточно товара на складе");
            }
            // уменьшаем остаток
            product.setQuantityInStock(product.getQuantityInStock() - itemReq.getQuantity());
            productRepository.save(product);

            Item item = new Item();
            item.setProduct(product);
            item.setQuantity(itemReq.getQuantity());
            item.setPrice(product.getPrice()); // фиксируем текущую цену
            order.addItem(item);

            total = total.add(product.getPrice().multiply(BigDecimal.valueOf(itemReq.getQuantity())));
        }
        order.setTotalPrice(total);
        return orderRepository.save(order);
    }

    public Order getOrder(Long id) {
        return orderRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Заказ не найден"));
    }

    public Order updateOrder(Long id, OrderUpdateDto request) {
        Order order = getOrder(id);
        if (request.getShipmentAddress() != null) {
            order.setShippingAddress(request.getShipmentAddress());
        }
        if (request.getStatus() != null) {
            order.setOrderStatus(request.getStatus());
        }
        return orderRepository.save(order);
    }

    public void deleteOrder(Long id) {
        if (!orderRepository.existsById(id)) {
            throw new EntityNotFoundException("Заказ не найден");
        }
        orderRepository.deleteById(id);
    }
}
