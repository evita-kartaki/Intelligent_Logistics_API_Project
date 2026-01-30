package gr.evka.intelligent_logistics_api.service;

import gr.evka.intelligent_logistics_api.entity.Order;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class PricingService {

    private final ShippingCostStrategyFactory strategyFactory;

    public PricingService(ShippingCostStrategyFactory strategyFactory) {
        this.strategyFactory = strategyFactory;
    }

    public BigDecimal calculateCost(Order order) {
        return strategyFactory
                .getStrategy(order.getShippingType())
                .calculateCost(order.getWeight());
    }
}
