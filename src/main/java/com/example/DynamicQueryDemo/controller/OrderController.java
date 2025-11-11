package com.example.DynamicQueryDemo.controller;

import com.example.DynamicQueryDemo.entity.dto.request.order.OrderCreateRequest;
import com.example.DynamicQueryDemo.entity.dto.request.order.OrderFilterRequest;
import com.example.DynamicQueryDemo.entity.dto.response.order.OrderResponse;
import com.example.DynamicQueryDemo.service.OrderService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/order")
public class OrderController {

    private final OrderService orderService;
    private static final Logger logger = LoggerFactory.getLogger(OrderController.class);
    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping
    public void createOrder(@RequestBody OrderCreateRequest order){
        logger.info(order.toString());
        orderService.createOrder(order);
    }

    @GetMapping("/{totalPrice}")
    public List<OrderResponse> getSpecificOrders(@PathVariable Double totalPrice,
                                                 @RequestParam String date){
        return orderService.getOrder(totalPrice, date);
    }


    @GetMapping
    public List<OrderResponse> getFilteredOrders(@RequestBody OrderFilterRequest orderFilterRequest){
        return orderService.getFilteredOrders(orderFilterRequest);
    }

}
