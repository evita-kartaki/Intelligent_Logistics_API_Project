package gr.evka.intelligent_logistics_api.service;

import gr.evka.intelligent_logistics_api.entity.Order;
import gr.evka.intelligent_logistics_api.enums.OrderStatus;
import gr.evka.intelligent_logistics_api.repository.OrderRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class OrderProcessingService {

    private static final Logger log = LoggerFactory.getLogger(OrderProcessingService.class);

    private final OrderRepository orderRepository;
    private final PricingService pricingService;

    public OrderProcessingService(OrderRepository orderRepository, PricingService pricingService) {
        this.orderRepository = orderRepository;
        this.pricingService = pricingService;
    }

    @Async
    public void processOrderAsync(Long orderId) {
        log.info("Async processing started for order {}", orderId);

        try {
            Order order = orderRepository.findById(orderId)
                    .orElseThrow(() -> new IllegalArgumentException("Order not found: " + orderId));

            order.setStatus(OrderStatus.PROCESSING);
            orderRepository.save(order);

            Thread.sleep(3000);

            BigDecimal cost = pricingService.calculateCost(order);
            order.setCost(cost);
            order.setStatus(OrderStatus.COMPLETED);
            orderRepository.save(order);

            log.info("Async processing completed for order {} with cost {}", orderId, cost);
        } catch (Exception e) {
            log.error("Error processing order " + orderId, e);
            orderRepository.findById(orderId).ifPresent(o -> {
                o.setStatus(OrderStatus.FAILED);
                orderRepository.save(o);
            });
        }
    }
}
