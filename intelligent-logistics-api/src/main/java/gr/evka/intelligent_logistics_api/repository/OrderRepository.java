package gr.evka.intelligent_logistics_api.repository;

import gr.evka.intelligent_logistics_api.entity.Order;
import gr.evka.intelligent_logistics_api.enums.OrderStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Long> {

    List<Order> findByStatus(OrderStatus status);
}
