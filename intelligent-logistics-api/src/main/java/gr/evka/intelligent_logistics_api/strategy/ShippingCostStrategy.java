package gr.evka.intelligent_logistics_api.strategy;

import java.math.BigDecimal;

public interface ShippingCostStrategy {
    BigDecimal calculateCost(double weight);
}
