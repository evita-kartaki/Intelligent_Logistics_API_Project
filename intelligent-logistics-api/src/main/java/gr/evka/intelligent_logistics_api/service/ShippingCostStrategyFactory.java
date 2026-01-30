package gr.evka.intelligent_logistics_api.service;

import gr.evka.intelligent_logistics_api.enums.ShippingType;
import gr.evka.intelligent_logistics_api.strategy.ShippingCostStrategy;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class ShippingCostStrategyFactory {

    private final Map<String, ShippingCostStrategy> strategies;

    public ShippingCostStrategyFactory(Map<String, ShippingCostStrategy> strategies) {
        this.strategies = strategies;
    }

    public ShippingCostStrategy getStrategy(ShippingType type) {
        ShippingCostStrategy strategy = strategies.get(type.name());
        if (strategy == null) {
            throw new IllegalArgumentException("No strategy found for type " + type);
        }
        return strategy;
    }
}
