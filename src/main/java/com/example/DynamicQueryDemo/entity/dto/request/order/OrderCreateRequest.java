package com.example.DynamicQueryDemo.entity.dto.request.order;
import lombok.Data;

import java.time.LocalDate;
@Data
public class OrderCreateRequest {

    private Double totalPrice;

    private LocalDate orderDate;

    private Long userId;
}
