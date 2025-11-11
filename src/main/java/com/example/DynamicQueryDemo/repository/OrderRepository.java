package com.example.DynamicQueryDemo.repository;

import com.beyt.jdq.jpa.repository.JpaDynamicQueryRepository;
import com.example.DynamicQueryDemo.entity.Order;

public interface OrderRepository extends JpaDynamicQueryRepository<Order, Long> {
}
