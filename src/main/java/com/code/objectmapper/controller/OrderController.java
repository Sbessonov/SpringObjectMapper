package com.code.objectmapper.controller;

import com.code.objectmapper.entity.Order;
import com.code.objectmapper.mapper.OrderMapper;
import com.code.objectmapper.model.OrderDto;
import com.code.objectmapper.model.OrderUpdateDto;
import com.code.objectmapper.service.DtoValidator;
import com.code.objectmapper.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tools.jackson.databind.ObjectMapper;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;
    private final ObjectMapper objectMapper;
    private final OrderMapper orderMapper;


    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<String> createOrder(@RequestBody String jsonBody) {
        OrderDto request = objectMapper.readValue(jsonBody, OrderDto.class);
        DtoValidator.validate(request);
        Order order = orderService.createOrder(request);
        OrderDto response = orderMapper.toModel(order);
        String json = objectMapper.writeValueAsString(response);
        return ResponseEntity.status(HttpStatus.CREATED)
                .contentType(MediaType.APPLICATION_JSON)
                .body(json);
    }

    @GetMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<String> getOrder(@PathVariable Long id) {
        Order order = orderService.getOrder(id);
        OrderDto response = orderMapper.toModel(order);
        String json = objectMapper.writeValueAsString(response);
        return ResponseEntity.ok().contentType(MediaType.APPLICATION_JSON).body(json);
    }

    @PutMapping(value = "/{id}", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<String> updateOrder(@PathVariable Long id, @RequestBody String jsonBody) {
        OrderUpdateDto request = objectMapper.readValue(jsonBody, OrderUpdateDto.class);
        DtoValidator.validate(request);
        Order order = orderService.updateOrder(id, request);
        OrderDto response = orderMapper.toModel(order);
        String json = objectMapper.writeValueAsString(response);
        return ResponseEntity.ok().contentType(MediaType.APPLICATION_JSON).body(json);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteOrder(@PathVariable Long id) {
        orderService.deleteOrder(id);
    }
}