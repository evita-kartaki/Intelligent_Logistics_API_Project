package gr.evka.intelligent_logistics_api.controller;

import gr.evka.intelligent_logistics_api.dto.CreateOrderRequest;
import gr.evka.intelligent_logistics_api.dto.CreateOrderResponse;
import gr.evka.intelligent_logistics_api.entity.Order;
import gr.evka.intelligent_logistics_api.service.OrderService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/orders")
@CrossOrigin(origins = "*")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping
    public ResponseEntity<CreateOrderResponse> createOrder(@RequestBody CreateOrderRequest req) {
        Order saved = orderService.createOrder(req); // θα φτιάξουμε overload στο service
        return ResponseEntity.accepted()
                .body(new CreateOrderResponse(saved.getId(), saved.getStatus()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Order> getOrder(@PathVariable Long id) {
        return ResponseEntity.ok(orderService.getOrderById(id));
    }
}
