package com.example.DynamicQueryDemo.entity.dto.response.order;

import lombok.Data;

import java.time.LocalDate;
@Data
public class OrderResponse {
    private Long id;

    private Double totalPrice;

    private LocalDate orderDate;

    private Long userId;
}
