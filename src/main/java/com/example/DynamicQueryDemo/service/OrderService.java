package com.example.DynamicQueryDemo.service;

import com.beyt.jdq.core.model.Criteria;
import com.beyt.jdq.core.model.CriteriaList;
import com.beyt.jdq.core.model.DynamicQuery;
import com.beyt.jdq.core.model.enums.CriteriaOperator;
import com.example.DynamicQueryDemo.entity.Order;
import com.example.DynamicQueryDemo.entity.User;
import com.example.DynamicQueryDemo.entity.dto.mapper.OrderMapper;
import com.example.DynamicQueryDemo.entity.dto.mapper.UserMapper;
import com.example.DynamicQueryDemo.entity.dto.request.order.OrderCreateRequest;
import com.example.DynamicQueryDemo.entity.dto.request.order.OrderFilterRequest;
import com.example.DynamicQueryDemo.entity.dto.response.order.OrderResponse;
import com.example.DynamicQueryDemo.repository.OrderRepository;
import com.example.DynamicQueryDemo.repository.UserRepository;
import jakarta.transaction.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.util.Pair;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class OrderService {

    private final UserRepository userRepository;
    private final OrderRepository orderRepository;
    private final OrderMapper orderMapper;
    private final UserMapper userMapper;
    private static final Logger logger = LoggerFactory.getLogger(OrderService.class);


    public OrderService(UserRepository userRepository, OrderRepository orderRepository, OrderMapper orderMapper, UserMapper userMapper) {
        this.userRepository = userRepository;
        this.orderRepository = orderRepository;
        this.orderMapper = orderMapper;
        this.userMapper = userMapper;
    }

    @Transactional
    public void createOrder(OrderCreateRequest orderCreateRequest){
        User user = userRepository.getReferenceById(orderCreateRequest.getUserId());
        Order order = orderMapper.toEntity(orderCreateRequest);
        order.setUser(user);
        logger.info("mapper: {}", order.toString());
        orderRepository.save(order);
    }

    public List<OrderResponse> getOrder(Double totalPrice, String date){
        DynamicQuery dynamicQuery = new DynamicQuery();
        dynamicQuery.getSelect().add(Pair.of(Order.Fields.id, "id"));
        dynamicQuery.getSelect().add(Pair.of(Order.Fields.totalPrice, "totalPrice"));
        dynamicQuery.getSelect().add(Pair.of(Order.Fields.orderDate, "orderDate"));
        dynamicQuery.getSelect().add(Pair.of(Order.Fields.user + "." + User.Fields.id, "userId"));
        dynamicQuery.setWhere(CriteriaList.of(
                Criteria.of(Order.Fields.totalPrice, CriteriaOperator.EQUAL, totalPrice),
                Criteria.of(Order.Fields.orderDate, CriteriaOperator.GREATER_THAN, date)
        ));
        return orderRepository.findAll(dynamicQuery, OrderResponse.class);

    }

    public List<OrderResponse> getFilteredOrders(OrderFilterRequest orderFilterRequest) {
        DynamicQuery dynamicQuery = new DynamicQuery();
        dynamicQuery.getSelect().add(Pair.of(Order.Fields.id, "id"));
        dynamicQuery.getSelect().add(Pair.of(Order.Fields.totalPrice, "totalPrice"));
        dynamicQuery.getSelect().add(Pair.of(Order.Fields.orderDate, "orderDate"));
        dynamicQuery.getSelect().add(Pair.of(Order.Fields.user + "." + User.Fields.id, "userId"));
        dynamicQuery.setWhere(CriteriaList.of(orderFilterRequest.getFilters()));
        return orderRepository.findAll(dynamicQuery, OrderResponse.class);
    }
}
