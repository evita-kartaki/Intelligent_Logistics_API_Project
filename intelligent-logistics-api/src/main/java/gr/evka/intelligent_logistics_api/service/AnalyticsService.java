package gr.evka.intelligent_logistics_api.service;

import gr.evka.intelligent_logistics_api.entity.Order;
import gr.evka.intelligent_logistics_api.enums.OrderStatus;
import gr.evka.intelligent_logistics_api.repository.OrderRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class AnalyticsService {

    private final OrderRepository orderRepository;

    public AnalyticsService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    public BigDecimal getTotalRevenue() {
        return orderRepository.findAll().stream()
                .map(Order::getCost)
                .filter(Objects::nonNull)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public Map<String, List<Order>> getOrdersGroupedByDestination() {
        return orderRepository.findAll().stream()
                .collect(Collectors.groupingBy(Order::getDestination));
    }

    public Optional<Order> getMostExpensiveOrder() {
        return orderRepository.findAll().stream()
                .filter(o -> o.getCost() != null)
                .max(Comparator.comparing(Order::getCost));
    }

    public List<Long> getDelayedOrderIds() {
        return orderRepository.findByStatus(OrderStatus.DELAYED).stream()
                .map(Order::getId)
                .toList();
    }
}
