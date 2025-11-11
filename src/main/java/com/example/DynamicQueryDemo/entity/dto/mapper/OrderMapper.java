package com.example.DynamicQueryDemo.entity.dto.mapper;

import com.example.DynamicQueryDemo.entity.Order;
import com.example.DynamicQueryDemo.entity.dto.request.order.OrderCreateRequest;
import com.example.DynamicQueryDemo.entity.dto.response.order.OrderResponse;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface OrderMapper {
    Order toEntity(OrderCreateRequest dto);
    OrderResponse toDto(Order order);
}