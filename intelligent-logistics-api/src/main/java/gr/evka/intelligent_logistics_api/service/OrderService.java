package gr.evka.intelligent_logistics_api.service;

import gr.evka.intelligent_logistics_api.dto.CreateOrderRequest;
import gr.evka.intelligent_logistics_api.entity.Order;
import gr.evka.intelligent_logistics_api.enums.OrderStatus;
import gr.evka.intelligent_logistics_api.repository.OrderRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final OrderProcessingService orderProcessingService;

    public OrderService(OrderRepository orderRepository,
                        OrderProcessingService orderProcessingService) {
        this.orderRepository = orderRepository;
        this.orderProcessingService = orderProcessingService;
    }

    /**
     * DTO -> Entity wrapper (Clean Code)
     * Controller calls this method with a CreateOrderRequest.
     */
    public Order createOrder(CreateOrderRequest req) {
        Order order = new Order();
        order.setCustomerName(req.customerName());
        order.setWeight(req.weight());
        order.setDestination(req.destination());
        order.setShippingType(req.shippingType());

        return createOrder(order); // reuse core logic
    }

    /**
     * Core business logic:
     * Save as PENDING, return immediately, then process asynchronously.
     */
    public Order createOrder(Order order) {
        // 1. Initial state
        order.setStatus(OrderStatus.PENDING);
        order.setCost(BigDecimal.ZERO);

        // 2. Save to DB
        Order saved = orderRepository.save(order);

        // 3. Async processing (fire-and-forget)
        orderProcessingService.processOrderAsync(saved.getId());

        // 4. Return immediately (PENDING)
        return saved;
    }

    public Order getOrderById(Long id) {
        return orderRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Order not found: " + id));
    }
}
